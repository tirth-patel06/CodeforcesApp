// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0
// See LICENSE and NOTICE in the repository root.

package com.example.codeforces

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.view.View
import android.widget.RemoteViews
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

class ProfileWidget : AppWidgetProvider() {

    override fun onUpdate(context: Context, mgr: AppWidgetManager, ids: IntArray) {
        refresh(context, mgr, ids, goAsync())
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_REFRESH) {
            val mgr = AppWidgetManager.getInstance(context)
            val ids = mgr.getAppWidgetIds(ComponentName(context, ProfileWidget::class.java))
            refresh(context, mgr, ids, goAsync())
        }
    }

    private fun refresh(
        context: Context,
        mgr: AppWidgetManager,
        ids: IntArray,
        pending: PendingResult
    ) {
        render(context, mgr, ids, offline = false)
        val handle = prefs(context).getString("handle", null)
        if (handle == null) {
            pending.finish()
            return
        }
        Thread {
            var offline = false
            try {
                fetchProfile(context, handle)
            } catch (e: Exception) {
                offline = true
            }
            render(context, mgr, ids, offline)
            pending.finish()
        }.start()
    }

    private fun fetchProfile(context: Context, handle: String) {
        val body = httpGet("https://codeforces.com/api/user.info?handles=$handle")
        val json = JSONObject(body)
        if (json.optString("status") != "OK") throw IllegalStateException("api error")
        val u = json.getJSONArray("result").getJSONObject(0)

        val e = prefs(context).edit()
        e.putString("p_handle", u.optString("handle", handle))
        e.putString("p_rank", u.optString("rank", ""))
        e.putString("p_maxrank", u.optString("maxRank", ""))
        e.putInt("p_rating", if (u.has("rating")) u.getInt("rating") else -1)
        e.putInt("p_maxrating", if (u.has("maxRating")) u.getInt("maxRating") else -1)
        e.putInt("p_contrib", u.optInt("contribution", 0))
        e.putInt("p_friendof", u.optInt("friendOfCount", 0))
        e.apply()

        // Avatar is optional: ignore failures.
        try {
            var photo = u.optString("titlePhoto", "")
            if (photo.startsWith("//")) photo = "https:$photo"
            if (photo.isNotEmpty()) {
                val conn = URL(photo).openConnection() as HttpURLConnection
                conn.connectTimeout = 4000
                conn.readTimeout = 5000
                conn.setRequestProperty("User-Agent", UA)
                val bmp = conn.inputStream.use { BitmapFactory.decodeStream(it) }
                conn.disconnect()
                if (bmp != null) {
                    val rounded = round(Bitmap.createScaledBitmap(bmp, 96, 96, true))
                    FileOutputStream(File(context.cacheDir, "avatar.png")).use {
                        rounded.compress(Bitmap.CompressFormat.PNG, 100, it)
                    }
                }
            }
        } catch (ignored: Exception) {
        }
    }

    private fun httpGet(url: String): String {
        val conn = URL(url).openConnection() as HttpURLConnection
        conn.connectTimeout = 5000
        conn.readTimeout = 8000
        conn.setRequestProperty("User-Agent", UA)
        try {
            return conn.inputStream.bufferedReader().use { it.readText() }
        } finally {
            conn.disconnect()
        }
    }

    private fun round(src: Bitmap): Bitmap {
        val out = Bitmap.createBitmap(src.width, src.height, Bitmap.Config.ARGB_8888)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        paint.shader = BitmapShader(src, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
        Canvas(out).drawRoundRect(
            RectF(0f, 0f, src.width.toFloat(), src.height.toFloat()),
            src.width * 0.22f, src.height * 0.22f, paint
        )
        return out
    }

    private fun render(context: Context, mgr: AppWidgetManager, ids: IntArray, offline: Boolean) {
        val p = prefs(context)
        val handle = p.getString("handle", null)
        val v = RemoteViews(context.packageName, R.layout.widget_profile)

        v.setOnClickPendingIntent(
            R.id.tv_p_refresh,
            PendingIntent.getBroadcast(
                context, 10,
                Intent(context, ProfileWidget::class.java).setAction(ACTION_REFRESH),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        )

        if (handle == null) {
            // Not logged in
            v.setViewVisibility(R.id.iv_avatar, View.GONE)
            v.setTextViewText(R.id.tv_p_handle, "Login first")
            v.setTextViewText(R.id.tv_p_rank, "Open the app and log in to Codeforces")
            v.setTextViewText(R.id.tv_p_rating, "")
            v.setTextViewText(R.id.tv_p_extra, "Your rating and rank will show up here")
            v.setTextViewText(R.id.btn_p1, "Log in")
            v.setViewVisibility(R.id.btn_p2, View.GONE)
            v.setViewVisibility(R.id.btn_p3, View.GONE)
            val enter = open(context, "$BASE/enter", 11)
            v.setOnClickPendingIntent(R.id.p_header, enter)
            v.setOnClickPendingIntent(R.id.btn_p1, enter)
        } else {
            val hasData = handle.equals(p.getString("p_handle", null), ignoreCase = true)
            val shown = if (hasData) p.getString("p_handle", handle)!! else handle
            val rank = p.getString("p_rank", "") ?: ""

            v.setViewVisibility(R.id.iv_avatar, View.VISIBLE)
            val avatar = File(context.cacheDir, "avatar.png")
            if (hasData && avatar.exists()) {
                BitmapFactory.decodeFile(avatar.path)?.let { v.setImageViewBitmap(R.id.iv_avatar, it) }
            } else {
                v.setImageViewResource(R.id.iv_avatar, R.drawable.ic_launcher)
            }

            v.setTextViewText(R.id.tv_p_handle, shown)
            if (hasData) v.setTextColor(R.id.tv_p_handle, CfUtil.rankColor(rank))

            if (!hasData) {
                v.setTextViewText(R.id.tv_p_rank, "Loading stats…")
                v.setTextViewText(R.id.tv_p_rating, "")
                v.setTextViewText(
                    R.id.tv_p_extra,
                    if (offline) "Couldn't load stats. Tap Refresh to retry." else ""
                )
            } else {
                v.setTextViewText(R.id.tv_p_rank, if (rank.isEmpty()) "Unrated" else titleCase(rank))
                val rating = p.getInt("p_rating", -1)
                val maxRating = p.getInt("p_maxrating", -1)
                v.setTextViewText(
                    R.id.tv_p_rating,
                    if (rating < 0) "Rating: unrated"
                    else "Rating $rating  ·  Max $maxRating"
                )
                val c = p.getInt("p_contrib", 0)
                val contrib = if (c > 0) "+$c" else "$c"
                var extra = "Contribution $contrib  ·  Friend of ${p.getInt("p_friendof", 0)}"
                if (offline) extra += "  (offline)"
                v.setTextViewText(R.id.tv_p_extra, extra)
            }

            v.setTextViewText(R.id.btn_p1, "Submissions")
            v.setViewVisibility(R.id.btn_p2, View.VISIBLE)
            v.setViewVisibility(R.id.btn_p3, View.VISIBLE)
            v.setOnClickPendingIntent(R.id.p_header, open(context, "$BASE/profile/$shown", 12))
            v.setOnClickPendingIntent(R.id.btn_p1, open(context, "$BASE/submissions/$shown", 13))
            v.setOnClickPendingIntent(R.id.btn_p2, open(context, "$BASE/contests/with/$shown", 14))
            v.setOnClickPendingIntent(R.id.btn_p3, open(context, "$BASE/friends", 15))
        }

        mgr.updateAppWidget(ids, v)
    }

    private fun rankColor(rank: String): Int = when (rank.lowercase()) {
        "newbie" -> Color.parseColor("#A3A3A3")
        "pupil" -> Color.parseColor("#4ADE80")
        "specialist" -> Color.parseColor("#2DD4BF")
        "expert" -> Color.parseColor("#60A5FA")
        "candidate master" -> Color.parseColor("#E879F9")
        "master", "international master" -> Color.parseColor("#FB923C")
        "grandmaster", "international grandmaster", "legendary grandmaster" ->
            Color.parseColor("#F87171")
        else -> Color.WHITE
    }

    private fun titleCase(s: String): String =
        s.split(" ").joinToString(" ") { w -> w.replaceFirstChar { it.uppercase() } }

    private fun open(context: Context, url: String, code: Int): PendingIntent {
        val i = Intent(context, MainActivity::class.java).apply {
            putExtra(MainActivity.EXTRA_URL, url)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        return PendingIntent.getActivity(
            context, code, i,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    companion object {
        const val ACTION_REFRESH = "com.example.codeforces.ACTION_REFRESH_PROFILE"
        const val PREFS = "cf_profile"
        private const val BASE = "https://codeforces.com"
        private const val UA = "Mozilla/5.0 (Android) CodeforcesWidget"
    }
}
