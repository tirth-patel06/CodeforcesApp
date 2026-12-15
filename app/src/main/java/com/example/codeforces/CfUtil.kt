// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0
// See LICENSE and NOTICE in the repository root.

package com.example.codeforces

import android.graphics.Color

object CfUtil {
    // Mid-tone colours so they stay readable on both light and dark widget backgrounds.
    fun rankColor(rank: String): Int = when (rank.lowercase()) {
        "newbie" -> Color.parseColor("#8A8F98")
        "pupil" -> Color.parseColor("#22A559")
        "specialist" -> Color.parseColor("#0FA597")
        "expert" -> Color.parseColor("#3B82F6")
        "candidate master" -> Color.parseColor("#C026D3")
        "master", "international master" -> Color.parseColor("#F97316")
        "grandmaster", "international grandmaster", "legendary grandmaster" ->
            Color.parseColor("#EF4444")
        else -> Color.parseColor("#8A8F98")
    }

    fun titleCase(s: String): String =
        s.split(" ").joinToString(" ") { w -> w.replaceFirstChar { it.uppercase() } }
}
