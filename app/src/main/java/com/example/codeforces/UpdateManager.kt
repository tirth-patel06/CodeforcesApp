// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0
// See LICENSE and NOTICE in the repository root.

package com.example.codeforces

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Checks the GitHub Releases of this repo and shows an "Update available" popup
 * when a newer build exists. The workflow publishes one release per build.
 */
class UpdateManager(private val activity: AppCompatActivity) {

    private class Release(val number: Int, val notes: String, val url: String)

    private val prefs = activity.getSharedPreferences("cf_update", Context.MODE_PRIVATE)
    private var dialogShowing = false
    private var downloading = false

    fun checkIfDue() {
        if (BuildConfig.GITHUB_REPO.isEmpty() || dialogShowing || downloading) return
        val now = System.currentTimeMillis()
        if (now - prefs.getLong("last_check", 0L) < CHECK_EVERY_MS) return
        prefs.edit().putLong("last_check", now).apply()

        // clean up an APK downloaded earlier
        File(activity.cacheDir, "updates").listFiles()?.forEach { it.delete() }

        Thread {
            try {
                val latest = fetchLatest()
                if (latest != null && latest.number > BuildConfig.BUILD_NUMBER) {
                    activity.runOnUiThread {
                        if (!activity.isFinishing && !dialogShowing) showPrompt(latest)
                    }
                }
            } catch (e: Exception) {
                // no internet / rate limited / no release yet: stay silent
            }
        }.start()
    }

    private fun fetchLatest(): Release? {
        val url = "https://api.github.com/repos/${BuildConfig.GITHUB_REPO}/releases/latest"
        val conn = URL(url).openConnection() as HttpURLConnection
        conn.connectTimeout = 8000
        conn.readTimeout = 8000
        conn.setRequestProperty("Accept", "application/vnd.github+json")
        conn.setRequestProperty("User-Agent", "CodeforcesApp-Updater")
        try {
            if (conn.responseCode != 200) return null
            val json = JSONObject(conn.inputStream.bufferedReader().use { it.readText() })
            val number = json.optString("tag_name").substringAfterLast('-').toIntOrNull()
                ?: return null
            val assets = json.optJSONArray("assets") ?: return null
            var apk: String? = null
            for (i in 0 until assets.length()) {
                val a = assets.getJSONObject(i)
                if (a.optString("name").endsWith(".apk")) {
                    apk = a.optString("browser_download_url")
                    break
                }
            }
            if (apk == null) return null
            return Release(number, json.optString("body", "").trim(), apk)
        } finally {
            conn.disconnect()
        }
    }

    private fun showPrompt(r: Release) {
        dialogShowing = true
        val msg = StringBuilder()
        msg.append("A new version of the app is ready (build ${r.number}).")
        if (r.notes.isNotEmpty()) {
            msg.append("\n\nWhat's new:\n").append(r.notes.take(600))
        }
        msg.append("\n\nYou are on build ${BuildConfig.BUILD_NUMBER}.")

        AlertDialog.Builder(activity)
            .setTitle("Update available")
            .setMessage(msg.toString())
            .setPositiveButton("Update") { _, _ -> startUpdate(r) }
            .setNegativeButton("Later", null)
            .setOnDismissListener { dialogShowing = false }
            .show()
    }

    private fun startUpdate(r: Release) {
        // Android asks the user once to allow installs from this app.
        if (Build.VERSION.SDK_INT >= 26 && !activity.packageManager.canRequestPackageInstalls()) {
            Toast.makeText(
                activity,
                "Allow \"Install unknown apps\" for this app, then tap Update again.",
                Toast.LENGTH_LONG
            ).show()
            activity.startActivity(
                Intent(
                    Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:${activity.packageName}")
                )
            )
            return
        }
        download(r)
    }

    private fun download(r: Release) {
        downloading = true
        val dir = File(activity.cacheDir, "updates")
        dir.mkdirs()
        val file = File(dir, "update.apk")
        val cancelled = AtomicBoolean(false)

        val bar = ProgressBar(activity, null, android.R.attr.progressBarStyleHorizontal)
        bar.max = 100
        bar.isIndeterminate = false
        val box = LinearLayout(activity)
        box.setPadding(64, 32, 64, 0)
        box.addView(
            bar,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )
        val dlg = AlertDialog.Builder(activity)
            .setTitle("Downloading update…")
            .setView(box)
            .setCancelable(false)
            .setNegativeButton("Cancel") { _, _ -> cancelled.set(true) }
            .show()

        Thread {
            var ok = false
            try {
                val conn = URL(r.url).openConnection() as HttpURLConnection
                conn.connectTimeout = 15000
                conn.readTimeout = 30000
                conn.setRequestProperty("User-Agent", "CodeforcesApp-Updater")
                val total = conn.contentLengthLong
                conn.inputStream.use { input ->
                    FileOutputStream(file).use { out ->
                        val buf = ByteArray(32 * 1024)
                        var done = 0L
                        var lastPct = -1
                        while (true) {
                            if (cancelled.get()) throw InterruptedException()
                            val n = input.read(buf)
                            if (n < 0) break
                            out.write(buf, 0, n)
                            done += n
                            if (total > 0) {
                                val pct = (done * 100 / total).toInt()
                                if (pct != lastPct) {
                                    lastPct = pct
                                    activity.runOnUiThread { bar.progress = pct }
                                }
                            }
                        }
                    }
                }
                conn.disconnect()
                ok = file.length() > 0
            } catch (e: Exception) {
                ok = false
            }
            activity.runOnUiThread {
                downloading = false
                dlg.dismiss()
                if (ok) {
                    install(file)
                } else {
                    file.delete()
                    if (!cancelled.get()) {
                        Toast.makeText(activity, "Download failed. Try again later.", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }.start()
    }

    private fun install(file: File) {
        val uri = FileProvider.getUriForFile(activity, "${activity.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_VIEW)
            .setDataAndType(uri, "application/vnd.android.package-archive")
            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
        activity.startActivity(intent)
    }

    companion object {
        private const val CHECK_EVERY_MS = 15 * 60 * 1000L
    }
}
