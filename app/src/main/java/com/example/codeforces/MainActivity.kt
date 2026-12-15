// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0
// See LICENSE and NOTICE in the repository root.

package com.example.codeforces

import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout

class MainActivity : AppCompatActivity() {
    private lateinit var web: WebView
    private lateinit var swipe: SwipeRefreshLayout
    private lateinit var updater: UpdateManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        web = findViewById(R.id.webview)
        swipe = findViewById(R.id.swipe)
        updater = UpdateManager(this)

        web.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            builtInZoomControls = true
            displayZoomControls = false
            useWideViewPort = true
            loadWithOverviewMode = true
        }

        web.webViewClient = object : WebViewClient() {
            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                swipe.isRefreshing = true
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                swipe.isRefreshing = false
                if (url != null && url.contains("codeforces.com")) {
                    view?.evaluateJavascript(LOGIN_JS) { raw -> handleLoginState(raw) }
                }
            }
        }

        swipe.setOnRefreshListener { web.reload() }

        if (savedInstanceState == null) {
            web.loadUrl(urlFrom(intent) ?: HOME)
        } else {
            web.restoreState(savedInstanceState)
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (web.canGoBack()) web.goBack() else finish()
            }
        })
    }

    override fun onResume() {
        super.onResume()
        updater.checkIfDue()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        urlFrom(intent)?.let { web.loadUrl(it) }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        web.saveState(outState)
    }

    private fun urlFrom(i: Intent?): String? {
        val u = i?.getStringExtra(EXTRA_URL)
        return if (u != null && u.startsWith(HOME)) u else null
    }

    // Reads the Codeforces page header to find out who (if anyone) is logged in,
    // and tells the profile widget when that changes.
    private fun handleLoginState(raw: String?) {
        val s = raw?.trim('"') ?: return
        val newHandle: String? = when {
            s.startsWith("IN:") -> s.substring(3).ifEmpty { return }
            s == "OUT" -> null
            else -> return
        }
        val prefs = getSharedPreferences(ProfileWidget.PREFS, MODE_PRIVATE)
        val old = prefs.getString("handle", null)
        if (newHandle != old) {
            val e = prefs.edit()
            if (newHandle == null) e.remove("handle") else e.putString("handle", newHandle)
            e.apply()
            sendBroadcast(
                Intent(this, ProfileWidget::class.java).setAction(ProfileWidget.ACTION_REFRESH)
            )
            sendBroadcast(
                Intent(this, RatingCardWidget::class.java).setAction(AnalysisCards.ACTION_REFRESH)
            )
        }
    }

    companion object {
        const val EXTRA_URL = "url"
        const val HOME = "https://codeforces.com"

        private val LOGIN_JS = """
            (function(){
              var lc = document.querySelector('.lang-chooser');
              if (!lc) return '';
              var a = lc.querySelector('a[href*="/profile/"]');
              return a ? 'IN:' + a.textContent.trim() : 'OUT';
            })()
        """.trimIndent()
    }
}
