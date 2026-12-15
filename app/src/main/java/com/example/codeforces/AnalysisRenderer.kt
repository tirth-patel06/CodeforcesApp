// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0
// See LICENSE and NOTICE in the repository root.

package com.example.codeforces

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import org.json.JSONObject
import java.util.Calendar
import java.util.TimeZone

/** Draws one small card (one per widget type) from the cached analysis JSON. */
class AnalysisRenderer(private val d: JSONObject, private val p: Palette) {

    enum class Kind(val w: Float, val h: Float) {
        RATING(900f, 400f),
        STATS(900f, 170f),
        STREAK(440f, 170f),
        DIFFICULTY(900f, 400f),
        ACTIVITY(900f, 400f),
        TOP_TAGS(440f, 440f),
        WEAK_TAGS(440f, 440f)
    }

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG)
    private val line = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val tp = Paint(Paint.ANTI_ALIAS_FLAG)

    fun render(kind: Kind): Bitmap {
        val s = if (kind.w >= 900f) 0.8f else 1f
        val bmp = Bitmap.createBitmap((kind.w * s).toInt(), (kind.h * s).toInt(), Bitmap.Config.ARGB_8888)
        val c = Canvas(bmp)
        c.scale(s, s)
        when (kind) {
            Kind.RATING -> drawRating(c)
            Kind.STATS -> drawStats(c)
            Kind.STREAK -> drawStreak(c)
            Kind.DIFFICULTY -> drawDifficulty(c)
            Kind.ACTIVITY -> drawActivity(c)
            Kind.TOP_TAGS -> drawTopTags(c)
            Kind.WEAK_TAGS -> drawWeakTags(c)
        }
        return bmp
    }

    // ---------- helpers ----------
    private fun box(c: Canvas, l: Float, t: Float, r: Float, b: Float, color: Int, rad: Float = 24f) {
        fill.color = color
        c.drawRoundRect(RectF(l, t, r, b), rad, rad, fill)
    }

    private fun text(
        c: Canvas, s: String, x: Float, y: Float, size: Float, color: Int,
        bold: Boolean = false, align: Paint.Align = Paint.Align.LEFT
    ) {
        tp.textSize = size
        tp.color = color
        tp.typeface = if (bold) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
        tp.textAlign = align
        c.drawText(s, x, y, tp)
    }

    private fun width(s: String, size: Float, bold: Boolean): Float {
        tp.textSize = size
        tp.typeface = if (bold) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
        return tp.measureText(s)
    }

    private fun cut(s: String, n: Int): String = if (s.length > n) s.take(n - 1) + "…" else s

    private fun tile(
        c: Canvas, l: Float, t: Float, w: Float, h: Float,
        value: String, label: String, color: Int, vSize: Float
    ) {
        box(c, l, t, l + w, t + h, p.tile)
        text(c, value, l + w / 2, t + h * 0.6f, vSize, color, true, Paint.Align.CENTER)
        text(c, label, l + w / 2, t + h * 0.6f + 38f, 22f, p.muted, false, Paint.Align.CENTER)
    }

    // ---------- RATING (900 x 400) ----------
    private fun drawRating(c: Canvas) {
        val rank = d.optString("rank", "")
        val rating = d.optInt("rating", -1)
        val maxR = d.optInt("maxRating", -1)
        val rc = CfUtil.rankColor(rank)

        text(c, "RATING", 6f, 30f, 24f, p.muted, true)
        val rs = if (rating >= 0) "$rating" else "Unrated"
        text(c, rs, 6f, 118f, 84f, rc, true)
        if (d.optInt("contests", 0) > 0 && rating >= 0) {
            val x2 = 6f + width(rs, 84f, true) + 26f
            val delta = d.optInt("lastDelta", 0)
            text(c, if (delta > 0) "+$delta" else "$delta", x2, 96f, 44f,
                if (delta >= 0) p.green else p.red, true)
            text(c, "last contest", x2, 122f, 21f, p.muted)
        }
        val sub = (if (rank.isEmpty()) "Unrated" else CfUtil.titleCase(rank)) +
                (if (maxR >= 0) "  ·  Max $maxR" else "")
        text(c, sub, 6f, 160f, 28f, p.muted)

        val arr = d.optJSONArray("ratings")
        val n = arr?.length() ?: 0
        if (arr == null || n < 2) {
            text(c, "Take part in 2+ rated contests to see your graph", 6f, 290f, 26f, p.muted)
            return
        }
        val vals = IntArray(n) { arr.getInt(it) }
        val lo = vals.minOrNull() ?: 0
        val hi = vals.maxOrNull() ?: 0
        val span = (hi - lo).coerceAtLeast(100)
        val min = lo - span / 8
        val max = hi + span / 8
        val total = (max - min).toFloat()
        val left = 10f
        val right = 890f
        val top = 196f
        val bottom = 385f
        fun px(i: Int) = left + (right - left) * i / (n - 1)
        fun py(v: Int) = bottom - (v - min) / total * (bottom - top)

        val path = Path()
        path.moveTo(px(0), py(vals[0]))
        for (i in 1 until n) path.lineTo(px(i), py(vals[i]))

        val area = Path(path)
        area.lineTo(right, bottom)
        area.lineTo(left, bottom)
        area.close()
        fill.color = (p.blue and 0x00FFFFFF) or (50 shl 24)
        c.drawPath(area, fill)

        line.color = p.blue
        line.strokeWidth = 5f
        c.drawPath(path, line)

        val peak = vals.indexOf(hi)
        fill.color = p.yellow
        c.drawCircle(px(peak), py(hi), 8f, fill)
        text(c, "$hi", px(peak).coerceIn(50f, 850f), (py(hi) - 14f).coerceAtLeast(184f),
            22f, p.yellow, true, Paint.Align.CENTER)

        fill.color = rc
        c.drawCircle(px(n - 1), py(vals[n - 1]), 9f, fill)
    }

    // ---------- STATS ROW (900 x 170) ----------
    private fun drawStats(c: Canvas) {
        val items = listOf(
            Pair("${d.optInt("solved", 0)}", "Solved"),
            Pair("${d.optInt("contests", 0)}", "Contests"),
            Pair("${d.optInt("acc", 0)}%", "Accepted"),
            Pair("${d.optInt("streak", 0)}d", "Streak"),
            Pair("${d.optInt("last30", 0)}", "Last 30d")
        )
        val colors = intArrayOf(p.green, p.blue, p.yellow, p.orange, p.purple)
        val gap = 12f
        val w = (900f - gap * 4) / 5f
        for (i in items.indices) {
            tile(c, i * (w + gap), 10f, w, 150f, items[i].first, items[i].second, colors[i], 48f)
        }
    }

    // ---------- STREAK (440 x 170) ----------
    private fun drawStreak(c: Canvas) {
        val w = (440f - 12f) / 2f
        tile(c, 0f, 10f, w, 150f, "${d.optInt("streak", 0)}d", "Day streak", p.orange, 56f)
        tile(c, w + 12f, 10f, w, 150f, "${d.optInt("last30", 0)}", "Last 30 days", p.purple, 56f)
    }

    // ---------- DIFFICULTY (900 x 400) ----------
    private fun drawDifficulty(c: Canvas) {
        text(c, "SOLVED BY DIFFICULTY", 6f, 30f, 24f, p.muted, true)
        val labels = arrayOf("≤1000", "1100–1300", "1400–1600", "1700–1900", "2000–2300", "2400+")
        val colors = p.bars
        val b = d.optJSONArray("buckets")
        val counts = IntArray(6) { b?.optInt(it, 0) ?: 0 }
        val mx = (counts.maxOrNull() ?: 0).coerceAtLeast(1)
        val colW = 860f / 6f
        val base = 340f
        for (i in 0 until 6) {
            val cx = 20f + colW * i + colW / 2
            val h = (230f * counts[i] / mx).coerceAtLeast(6f)
            box(c, cx - 42f, base - h, cx + 42f, base, colors[i], 12f)
            text(c, "${counts[i]}", cx, base - h - 12f, 26f, p.text, true, Paint.Align.CENTER)
            text(c, labels[i], cx, 376f, 22f, p.muted, false, Paint.Align.CENTER)
        }
    }

    // ---------- ACTIVITY (900 x 400) ----------
    private fun today(): Long {
        val tz = TimeZone.getDefault()
        val now = System.currentTimeMillis()
        return Math.floorDiv(now + tz.getOffset(now), 86400000L)
    }

    private fun heatCount(daysAgo: Int): Int {
        val heat = d.optJSONArray("heat") ?: return 0
        val shift = (today() - d.optLong("heatBase", today())).toInt()
        val idx = daysAgo - shift
        return if (idx in 0 until 84) heat.optInt(idx, 0) else 0
    }

    private fun drawActivity(c: Canvas) {
        text(c, "ACTIVITY · LAST 12 WEEKS", 6f, 30f, 24f, p.muted, true)
        val dow = Calendar.getInstance().get(Calendar.DAY_OF_WEEK) // Sun=1
        val w = (dow + 5) % 7                                     // Mon=0 .. Sun=6
        val cell = 40f
        val gap = 8f
        for (col in 0 until 12) {
            for (row in 0 until 7) {
                val p = (11 - col) * 7 + (6 - row)
                val daysAgo = p - (6 - w)
                if (daysAgo < 0) continue
                val l = 6f + col * (cell + gap)
                val t = 56f + row * (cell + gap)
                box(c, l, t, l + cell, t + cell, heatColor(heatCount(daysAgo)), 8f)
            }
        }

        var active = 0
        var best = 0
        var week = 0
        for (ago in 0 until 84) {
            val n = heatCount(ago)
            if (n > 0) active++
            if (n > best) best = n
            if (ago < 7) week += n
        }
        text(c, "ACTIVE DAYS", 630f, 90f, 20f, p.muted, true)
        text(c, "$active", 630f, 148f, 56f, p.green, true)
        text(c, "BEST DAY (AC)", 630f, 210f, 20f, p.muted, true)
        text(c, "$best", 630f, 268f, 56f, p.yellow, true)
        text(c, "AC · LAST 7 DAYS", 630f, 330f, 20f, p.muted, true)
        text(c, "$week", 630f, 388f, 56f, p.blue, true)
    }

    private fun heatColor(n: Int): Int = when {
        n <= 0 -> p.heat[0]
        n == 1 -> p.heat[1]
        n == 2 -> p.heat[2]
        n <= 4 -> p.heat[3]
        else -> p.heat[4]
    }

    // ---------- TOP TAGS (440 x 440) ----------
    private fun drawTopTags(c: Canvas) {
        text(c, "TOP TAGS", 6f, 32f, 24f, p.muted, true)
        val tags = d.optJSONArray("tags")
        val tn = tags?.length() ?: 0
        if (tags == null || tn == 0) {
            text(c, "Not enough data yet", 6f, 120f, 24f, p.muted)
            return
        }
        var mx = 1
        for (i in 0 until tn) mx = Math.max(mx, tags.getJSONArray(i).getInt(1))
        for (i in 0 until tn) {
            val t = tags.getJSONArray(i)
            val y = 64f + i * 74f
            text(c, cut(t.getString(0), 17), 6f, y + 28f, 26f, p.text)
            text(c, "${t.getInt(1)}", 434f, y + 28f, 24f, p.muted, true, Paint.Align.RIGHT)
            val bw = (428f * t.getInt(1) / mx).coerceAtLeast(6f)
            box(c, 6f, y + 40f, 6f + bw, y + 58f, p.blue, 9f)
        }
    }

    // ---------- WEAK TAGS (440 x 440) ----------
    private fun drawWeakTags(c: Canvas) {
        text(c, "NEEDS WORK", 6f, 32f, 24f, p.muted, true)
        val weak = d.optJSONArray("weak")
        val wn = weak?.length() ?: 0
        if (weak == null || wn == 0) {
            text(c, "Not enough data yet", 6f, 120f, 24f, p.muted)
            return
        }
        for (i in 0 until wn) {
            val t = weak.getJSONArray(i)
            val solved = t.getInt(1)
            val att = t.getInt(2)
            val pct = if (att > 0) solved * 100 / att else 0
            val col = when {
                pct < 40 -> p.red
                pct < 60 -> p.orange
                else -> p.yellow
            }
            val y = 64f + i * 74f
            text(c, cut(t.getString(0), 14), 6f, y + 28f, 26f, p.text)
            text(c, "$pct%  ($solved/$att)", 434f, y + 28f, 24f, col, true, Paint.Align.RIGHT)
            box(c, 6f, y + 40f, 434f, y + 54f, p.track, 7f)
            box(c, 6f, y + 40f, 6f + (428f * pct / 100f).coerceAtLeast(6f), y + 54f, col, 7f)
        }
    }
}
