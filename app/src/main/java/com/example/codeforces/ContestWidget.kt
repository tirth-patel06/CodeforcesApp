// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0
// See LICENSE and NOTICE in the repository root.

package com.example.codeforces

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ContestWidget : AppWidgetProvider() {

    override fun onUpdate(context: Context, mgr: AppWidgetManager, ids: IntArray) {
        refresh(context, mgr, ids, goAsync())
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_REFRESH) {
            val mgr = AppWidgetManager.getInstance(context)
            val ids = mgr.getAppWidgetIds(ComponentName(context, ContestWidget::class.java))
            refresh(context, mgr, ids, goAsync())
        }
    }

    private fun refresh(
        context: Context,
        mgr: AppWidgetManager,
        ids: IntArray,
        pending: PendingResult
    ) {
        // Show cached data immediately, then try to fetch fresh data.
        render(context, mgr, ids, offline = false)
        Thread {
            var offline = false
            try {
                fetchNextContest(context)
            } catch (e: Exception) {
                offline = true
            }
            render(context, mgr, ids, offline)
            pending.finish()
        }.start()
    }

    private fun fetchNextContest(context: Context) {
        val conn = URL("https://codeforces.com/api/contest.list?gym=false")
            .openConnection() as HttpURLConnection
        conn.connectTimeout = 5000
        conn.readTimeout = 8000
        conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Android) CodeforcesWidget")
        try {
            val body = conn.inputStream.bufferedReader().use { it.readText() }
            val result = JSONObject(body).getJSONArray("result")
            var bestName: String? = null
            var bestStart = Long.MAX_VALUE
            for (i in 0 until result.length()) {
                val c = result.getJSONObject(i)
                if (c.optString("phase") == "BEFORE") {
                    val start = c.optLong("startTimeSeconds", Long.MAX_VALUE)
                    if (start < bestStart) {
                        bestStart = start
                        bestName = c.optString("name")
                    }
                }
            }
            val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            if (bestName != null) {
                prefs.putString("name", bestName).putLong("start", bestStart)
            } else {
                prefs.remove("name").remove("start")
            }
            prefs.apply()
        } finally {
            conn.disconnect()
        }
    }

    private fun render(context: Context, mgr: AppWidgetManager, ids: IntArray, offline: Boolean) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val name = prefs.getString("name", null)
        val start = prefs.getLong("start", 0L)

        val v = RemoteViews(context.packageName, R.layout.widget_contest)
        v.setTextViewText(R.id.tv_header, if (offline) "Next contest (offline)" else "Next contest")

        if (name == null) {
            v.setTextViewText(R.id.tv_name, "No upcoming contest found")
            v.setTextViewText(R.id.tv_time, "Tap Refresh to check again")
            v.setTextViewText(R.id.tv_countdown, "")
        } else {
            v.setTextViewText(R.id.tv_name, name)
            val fmt = SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.getDefault())
            v.setTextViewText(R.id.tv_time, fmt.format(Date(start * 1000)))
            v.setTextViewText(R.id.tv_countdown, countdown(start * 1000 - System.currentTimeMillis()))
        }

        v.setOnClickPendingIntent(R.id.info, openUrl(context, "$BASE/contests", 1))
        v.setOnClickPendingIntent(R.id.btn_contests, openUrl(context, "$BASE/contests", 2))
        v.setOnClickPendingIntent(R.id.btn_problems, openUrl(context, "$BASE/problemset", 3))
        v.setOnClickPendingIntent(R.id.btn_status, openUrl(context, "$BASE/problemset/status", 4))

        val refreshIntent = Intent(context, ContestWidget::class.java).setAction(ACTION_REFRESH)
        v.setOnClickPendingIntent(
            R.id.tv_refresh,
            PendingIntent.getBroadcast(
                context, 5, refreshIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        )

        mgr.updateAppWidget(ids, v)
    }

    private fun countdown(diffMs: Long): String {
        if (diffMs <= 0) return "Started / starting now"
        val mins = diffMs / 60000
        val d = mins / (60 * 24)
        val h = (mins / 60) % 24
        val m = mins % 60
        return when {
            d > 0 -> "Starts in ${d}d ${h}h"
            h > 0 -> "Starts in ${h}h ${m}m"
            else -> "Starts in ${m}m"
        }
    }

    private fun openUrl(context: Context, url: String, code: Int): PendingIntent {
        val i = Intent(context, MainActivity::class.java).apply {
            putExtra(MainActivity.EXTRA_URL, url)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        return PendingIntent.getActivity(
            context, code, i,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    companion object {
        const val ACTION_REFRESH = "com.example.codeforces.ACTION_REFRESH"
        private const val PREFS = "cf_widget"
        private const val BASE = "https://codeforces.com"
    }
}
