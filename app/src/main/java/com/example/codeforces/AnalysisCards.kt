// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0
// See LICENSE and NOTICE in the repository root.

package com.example.codeforces

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.RemoteViews
import org.json.JSONObject
import java.net.URLEncoder

/** Base class of all small analysis widgets. Subclasses only choose which card to show. */
abstract class AnalysisCardWidget : AppWidgetProvider() {

    override fun onEnabled(context: Context) {
        AnalysisWorker.schedulePeriodic(context)
    }

    override fun onDisabled(context: Context) {
        if (!AnalysisCards.anyActive(context)) AnalysisWorker.cancelPeriodic(context)
    }

    override fun onUpdate(context: Context, mgr: AppWidgetManager, ids: IntArray) {
        AnalysisCards.renderAll(context)
        AnalysisWorker.enqueueNow(context, replace = false)
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == AnalysisCards.ACTION_REFRESH && AnalysisCards.anyActive(context)) {
            AnalysisCards.renderAll(context)
            AnalysisWorker.enqueueNow(context, replace = true)
        }
    }
}

class RatingCardWidget : AnalysisCardWidget()
class StatsCardWidget : AnalysisCardWidget()
class StreakCardWidget : AnalysisCardWidget()
class DifficultyCardWidget : AnalysisCardWidget()
class ActivityCardWidget : AnalysisCardWidget()
class TopTagsCardWidget : AnalysisCardWidget()
class WeakTagsCardWidget : AnalysisCardWidget()

object AnalysisCards {
    const val ACTION_REFRESH = "com.example.codeforces.ACTION_REFRESH_CARDS"
    const val PREFS = "cf_analysis"
    private const val BASE = "https://codeforces.com"

    private val PROVIDERS: List<Pair<Class<out AnalysisCardWidget>, AnalysisRenderer.Kind>> = listOf(
        Pair(RatingCardWidget::class.java, AnalysisRenderer.Kind.RATING),
        Pair(StatsCardWidget::class.java, AnalysisRenderer.Kind.STATS),
        Pair(StreakCardWidget::class.java, AnalysisRenderer.Kind.STREAK),
        Pair(DifficultyCardWidget::class.java, AnalysisRenderer.Kind.DIFFICULTY),
        Pair(ActivityCardWidget::class.java, AnalysisRenderer.Kind.ACTIVITY),
        Pair(TopTagsCardWidget::class.java, AnalysisRenderer.Kind.TOP_TAGS),
        Pair(WeakTagsCardWidget::class.java, AnalysisRenderer.Kind.WEAK_TAGS)
    )

    fun anyActive(context: Context): Boolean {
        val mgr = AppWidgetManager.getInstance(context)
        for (p in PROVIDERS) {
            if (mgr.getAppWidgetIds(ComponentName(context, p.first)).isNotEmpty()) return true
        }
        return false
    }

    fun renderAll(context: Context) {
        val mgr = AppWidgetManager.getInstance(context)
        val handle = context.getSharedPreferences(ProfileWidget.PREFS, Context.MODE_PRIVATE)
            .getString("handle", null)
        val store = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

        var json: JSONObject? = null
        if (handle != null &&
            handle.equals(store.getString("json_handle", null), ignoreCase = true)
        ) {
            try {
                val raw = store.getString("json", null)
                if (raw != null) json = JSONObject(raw)
            } catch (e: Exception) {
                json = null
            }
        }
        val failed = store.getBoolean("error", false)

        for (p in PROVIDERS) {
            val ids = mgr.getAppWidgetIds(ComponentName(context, p.first))
            if (ids.isEmpty()) continue
            mgr.updateAppWidget(ids, build(context, p.first, p.second, handle, json, failed))
        }
    }

    private fun build(
        context: Context,
        cls: Class<out AnalysisCardWidget>,
        kind: AnalysisRenderer.Kind,
        handle: String?,
        json: JSONObject?,
        failed: Boolean
    ): RemoteViews {
        val v = RemoteViews(context.packageName, R.layout.widget_card)
        val code = 100 + kind.ordinal

        v.setOnClickPendingIntent(
            R.id.card_refresh,
            PendingIntent.getBroadcast(
                context, code,
                Intent(context, cls).setAction(ACTION_REFRESH),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        )

        if (handle == null) {
            showMessage(v, "Login first\nOpen the app and log in")
            v.setOnClickPendingIntent(R.id.card_msg, open(context, "$BASE/enter", code))
            return v
        }

        var drawn = false
        if (json != null) {
            try {
                // Two bitmaps: the layout (or layout-night) shows whichever matches the phone theme.
                v.setImageViewBitmap(
                    R.id.card_image_light,
                    AnalysisRenderer(json, Palette.of(context, false)).render(kind)
                )
                v.setImageViewBitmap(
                    R.id.card_image_dark,
                    AnalysisRenderer(json, Palette.of(context, true)).render(kind)
                )
                drawn = true
            } catch (e: Exception) {
                drawn = false
            }
        }

        if (drawn) {
            v.setViewVisibility(R.id.card_images, View.VISIBLE)
            v.setViewVisibility(R.id.card_msg, View.GONE)
            v.setOnClickPendingIntent(R.id.card_images, open(context, target(kind, handle, json), code))
        } else {
            showMessage(
                v,
                if (failed) "Couldn't load data\nTap the refresh icon" else "Loading your stats…"
            )
            v.setOnClickPendingIntent(R.id.card_msg, open(context, "$BASE/profile/$handle", code))
        }
        return v
    }

    private fun showMessage(v: RemoteViews, msg: String) {
        v.setViewVisibility(R.id.card_images, View.GONE)
        v.setViewVisibility(R.id.card_msg, View.VISIBLE)
        v.setTextViewText(R.id.card_msg, msg)
    }

    private fun target(kind: AnalysisRenderer.Kind, handle: String, json: JSONObject?): String =
        when (kind) {
            AnalysisRenderer.Kind.RATING, AnalysisRenderer.Kind.STATS -> "$BASE/profile/$handle"
            AnalysisRenderer.Kind.STREAK, AnalysisRenderer.Kind.ACTIVITY -> "$BASE/submissions/$handle"
            AnalysisRenderer.Kind.WEAK_TAGS -> {
                // open the problemset filtered on your weakest tag
                val tag = json?.optJSONArray("weak")?.optJSONArray(0)?.optString(0) ?: ""
                if (tag.isEmpty()) "$BASE/problemset"
                else "$BASE/problemset?tags=" + URLEncoder.encode(tag, "UTF-8")
            }
            else -> "$BASE/problemset"
        }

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
}
