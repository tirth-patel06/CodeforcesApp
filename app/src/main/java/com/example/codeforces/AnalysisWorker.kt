// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0
// See LICENSE and NOTICE in the repository root.

package com.example.codeforces

import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.util.TimeZone
import java.util.concurrent.TimeUnit

/** Downloads the user's data from the Codeforces API and computes the analysis. */
class AnalysisWorker(ctx: Context, params: WorkerParameters) : Worker(ctx, params) {

    override fun doWork(): Result {
        val app = applicationContext
        val handle = app.getSharedPreferences(ProfileWidget.PREFS, Context.MODE_PRIVATE)
            .getString("handle", null)
        val store = app.getSharedPreferences(AnalysisCards.PREFS, Context.MODE_PRIVATE)

        if (handle == null) {
            AnalysisCards.renderAll(app)
            return Result.success()
        }
        return try {
            val json = analyze(handle)
            store.edit()
                .putString("json", json.toString())
                .putString("json_handle", handle)
                .putBoolean("error", false)
                .apply()
            AnalysisCards.renderAll(app)
            Result.success()
        } catch (e: Exception) {
            store.edit().putBoolean("error", true).apply()
            AnalysisCards.renderAll(app)
            if (runAttemptCount < 3) Result.retry() else Result.failure()
        }
    }

    private fun analyze(handle: String): JSONObject {
        val base = "https://codeforces.com/api"
        // The API allows ~1 request per 2 seconds, so the calls are spaced out.
        val info = api("$base/user.info?handles=$handle").getJSONObject(0)
        Thread.sleep(2200)
        val ratingArr = api("$base/user.rating?handle=$handle")
        Thread.sleep(2200)
        val subs = api("$base/user.status?handle=$handle")

        val out = JSONObject()
        out.put("handle", info.optString("handle", handle))
        out.put("rank", info.optString("rank", ""))
        out.put("rating", if (info.has("rating")) info.getInt("rating") else -1)
        out.put("maxRating", if (info.has("maxRating")) info.getInt("maxRating") else -1)

        // ----- rating history -----
        val n = ratingArr.length()
        out.put("contests", n)
        var lastDelta = 0
        val hist = ArrayList<Int>()
        for (i in 0 until n) {
            val r = ratingArr.getJSONObject(i)
            hist.add(r.getInt("newRating"))
            if (i == n - 1) lastDelta = r.getInt("newRating") - r.getInt("oldRating")
        }
        out.put("lastDelta", lastDelta)
        out.put("ratings", JSONArray(hist.takeLast(40)))

        // ----- submissions -----
        val tz = TimeZone.getDefault()
        val nowMs = System.currentTimeMillis()
        val today = dayOf(nowMs, tz)

        val firstAc = HashMap<String, Long>()
        val ratingOf = HashMap<String, Int>()
        val tagTried = HashMap<String, HashSet<String>>()
        val tagSolved = HashMap<String, HashSet<String>>()
        val acDays = HashSet<Long>()
        val heat = IntArray(84)
        var total = 0
        var ac = 0

        for (i in 0 until subs.length()) {
            val s = subs.getJSONObject(i)
            total++
            val p = s.getJSONObject("problem")
            val key = "${p.optInt("contestId", 0)}${p.optString("index", "")}${p.optString("name", "")}"
            if (p.has("rating")) ratingOf[key] = p.getInt("rating")
            val ok = s.optString("verdict") == "OK"
            val tags = p.optJSONArray("tags")
            if (tags != null) {
                for (j in 0 until tags.length()) {
                    val tag = tags.getString(j)
                    tagTried.getOrPut(tag) { HashSet() }.add(key)
                    if (ok) tagSolved.getOrPut(tag) { HashSet() }.add(key)
                }
            }
            if (ok) {
                ac++
                val t = s.getLong("creationTimeSeconds")
                val prev = firstAc[key]
                if (prev == null || t < prev) firstAc[key] = t
                val day = dayOf(t * 1000, tz)
                acDays.add(day)
                val ago = (today - day).toInt()
                if (ago in 0..83) heat[ago]++
            }
        }

        out.put("solved", firstAc.size)
        out.put("acc", if (total > 0) ac * 100 / total else 0)

        val cutoff = nowMs / 1000 - 30L * 86400
        out.put("last30", firstAc.values.count { it >= cutoff })

        var streak = 0
        var day = if (acDays.contains(today)) today else today - 1
        while (acDays.contains(day)) {
            streak++
            day--
        }
        out.put("streak", streak)

        val buckets = IntArray(6)
        for (key in firstAc.keys) {
            val r = ratingOf[key] ?: continue
            val idx = when {
                r <= 1000 -> 0
                r <= 1300 -> 1
                r <= 1600 -> 2
                r <= 1900 -> 3
                r <= 2300 -> 4
                else -> 5
            }
            buckets[idx]++
        }
        out.put("buckets", JSONArray(buckets.toList()))
        out.put("heat", JSONArray(heat.toList()))
        out.put("heatBase", today)

        // top tags by solved problems
        val top = tagSolved.entries
            .sortedByDescending { it.value.size }
            .take(5)
        val topArr = JSONArray()
        for (e in top) {
            topArr.put(JSONArray().put(e.key).put(e.value.size).put(tagTried[e.key]?.size ?: 0))
        }
        out.put("tags", topArr)

        // weakest tags: lowest solved/attempted ratio (min 6 attempted problems)
        val weakList = tagTried.entries
            .filter { it.value.size >= 6 }
            .map { e ->
                val att = e.value.size
                val sol = tagSolved[e.key]?.size ?: 0
                Triple(e.key, sol, att)
            }
            .sortedWith(compareBy<Triple<String, Int, Int>> { it.second.toDouble() / it.third }
                .thenByDescending { it.third })
            .take(5)
        val weakArr = JSONArray()
        for (t in weakList) weakArr.put(JSONArray().put(t.first).put(t.second).put(t.third))
        out.put("weak", weakArr)

        return out
    }

    private fun dayOf(ms: Long, tz: TimeZone): Long =
        Math.floorDiv(ms + tz.getOffset(ms), 86400000L)

    private fun api(url: String): JSONArray {
        var last: Exception? = null
        for (attempt in 0 until 3) {
            try {
                val body = httpGet(url)
                val j = JSONObject(body)
                if (j.optString("status") == "OK") return j.getJSONArray("result")
                last = IllegalStateException(j.optString("comment", "api error"))
            } catch (e: Exception) {
                last = e
            }
            Thread.sleep(2200)
        }
        throw last ?: IllegalStateException("request failed")
    }

    private fun httpGet(url: String): String {
        val conn = URL(url).openConnection() as HttpURLConnection
        conn.connectTimeout = 15000
        conn.readTimeout = 60000
        conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Android) CodeforcesWidget")
        try {
            return conn.inputStream.bufferedReader().use { it.readText() }
        } finally {
            conn.disconnect()
        }
    }

    companion object {
        private val NET = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        fun enqueueNow(context: Context, replace: Boolean) {
            val req = OneTimeWorkRequestBuilder<AnalysisWorker>()
                .setConstraints(NET)
                .build()
            WorkManager.getInstance(context).enqueueUniqueWork(
                "cf_analysis_now",
                if (replace) ExistingWorkPolicy.REPLACE else ExistingWorkPolicy.KEEP,
                req
            )
        }

        fun schedulePeriodic(context: Context) {
            val req = PeriodicWorkRequestBuilder<AnalysisWorker>(6, TimeUnit.HOURS)
                .setConstraints(NET)
                .build()
            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                "cf_analysis_periodic", ExistingPeriodicWorkPolicy.KEEP, req
            )
        }

        fun cancelPeriodic(context: Context) {
            WorkManager.getInstance(context).cancelUniqueWork("cf_analysis_periodic")
        }
    }
}
