// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0
// See LICENSE and NOTICE in the repository root.

package com.example.codeforces

import android.content.Context
import android.graphics.Color
import android.os.Build

/**
 * Colours used when drawing the card bitmaps.
 * On Android 12+ the surface colours come from the wallpaper (Material You),
 * matching the widget background defined in the colors.xml files under res.
 */
class Palette(
    val tile: Int,
    val text: Int,
    val muted: Int,
    val track: Int,
    val green: Int,
    val red: Int,
    val yellow: Int,
    val blue: Int,
    val orange: Int,
    val purple: Int,
    val heat: IntArray,
    val bars: IntArray
) {
    companion object {
        private fun c(hex: String) = Color.parseColor(hex)

        private fun dyn(ctx: Context, id: Int, fallback: String): Int =
            if (Build.VERSION.SDK_INT >= 31) ctx.getColor(id) else Color.parseColor(fallback)

        fun of(ctx: Context, night: Boolean): Palette {
            return if (night) {
                val track = dyn(ctx, android.R.color.system_accent2_700, "#383A42")
                Palette(
                    tile = dyn(ctx, android.R.color.system_accent2_800, "#2C2D33"),
                    text = dyn(ctx, android.R.color.system_neutral1_50, "#FFFFFF"),
                    muted = dyn(ctx, android.R.color.system_neutral2_300, "#A8ADB8"),
                    track = track,
                    green = c("#4ADE80"), red = c("#F87171"), yellow = c("#F2C230"),
                    blue = c("#60A5FA"), orange = c("#FB923C"), purple = c("#E879F9"),
                    heat = intArrayOf(track, c("#166534"), c("#16A34A"), c("#4ADE80"), c("#BBF7D0")),
                    bars = intArrayOf(
                        c("#A3A3A3"), c("#4ADE80"), c("#2DD4BF"),
                        c("#60A5FA"), c("#E879F9"), c("#FB923C")
                    )
                )
            } else {
                val track = dyn(ctx, android.R.color.system_accent2_200, "#CBD5E1")
                Palette(
                    tile = dyn(ctx, android.R.color.system_accent2_100, "#E3E8F2"),
                    text = dyn(ctx, android.R.color.system_neutral1_900, "#1B1F2A"),
                    muted = dyn(ctx, android.R.color.system_neutral2_600, "#5B6475"),
                    track = track,
                    green = c("#15803D"), red = c("#DC2626"), yellow = c("#B45309"),
                    blue = c("#2563EB"), orange = c("#EA580C"), purple = c("#A21CAF"),
                    heat = intArrayOf(track, c("#86EFAC"), c("#4ADE80"), c("#22C55E"), c("#15803D")),
                    bars = intArrayOf(
                        c("#6B7280"), c("#16A34A"), c("#0D9488"),
                        c("#2563EB"), c("#C026D3"), c("#EA580C")
                    )
                )
            }
        }
    }
}
