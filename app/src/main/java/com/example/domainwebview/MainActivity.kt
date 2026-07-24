package com.example.domainwebview

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private lateinit var progressBar: ProgressBar
    private lateinit var domainEntryLayout: LinearLayout
    private lateinit var domainEditText: EditText
    private lateinit var loadButton: Button

    private var currentSiteTitle: String? = null
    private var currentSiteIcon: Bitmap? = null

    companion object {
        private const val PREFS_NAME = "domain_prefs"
        private const val KEY_DOMAIN = "saved_domain"
    }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Keep the title empty until the site is loaded
        supportActionBar?.title = ""

        webView = findViewById(R.id.webView)
        progressBar = findViewById(R.id.progressBar)
        domainEntryLayout = findViewById(R.id.domainEntryLayout)
        domainEditText = findViewById(R.id.domainEditText)
        loadButton = findViewById(R.id.loadButton)

        setupWebView()

        loadButton.setOnClickListener {
            val input = domainEditText.text.toString().trim()
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter a domain first", Toast.LENGTH_SHORT).show()
            } else {
                val fullUrl = normalizeUrl(input)
                saveDomain(fullUrl)
                loadUrlInWebView(fullUrl)
            }
        }

        handleIntent(intent)
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        intent?.let { handleIntent(it) }
    }

    private fun handleIntent(intent: Intent) {
        val shortcutUrl = intent.getStringExtra("shortcut_url")
        if (shortcutUrl != null) {
            loadUrlInWebView(shortcutUrl)
            return
        }

        // Check if a domain is already saved when the app opens
        val savedDomain = getSavedDomain()
        if (savedDomain != null) {
            loadUrlInWebView(savedDomain)
        } else {
            showDomainEntryScreen()
        }
    }

    private fun setupWebView() {
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.loadWithOverviewMode = true
        webView.settings.useWideViewPort = true

        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                progressBar.visibility = ProgressBar.GONE
            }
        }

        webView.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                super.onProgressChanged(view, newProgress)
                progressBar.progress = newProgress
                if (newProgress in 1..99) {
                    progressBar.visibility = ProgressBar.VISIBLE
                }
            }

            override fun onReceivedTitle(view: WebView?, title: String?) {
                super.onReceivedTitle(view, title)
                if (webView.visibility == WebView.VISIBLE) {
                    currentSiteTitle = title
                    supportActionBar?.title = title ?: ""
                }
            }

            override fun onReceivedIcon(view: WebView?, icon: Bitmap?) {
                super.onReceivedIcon(view, icon)
                currentSiteIcon = icon
            }
        }
    }

    // Normalizes URLs like "example.com" to "https://example.com"
    private fun normalizeUrl(input: String): String {
        return if (input.startsWith("http://") || input.startsWith("https://")) {
            input
        } else {
            "https://$input"
        }
    }

    private fun loadUrlInWebView(url: String) {
        domainEntryLayout.visibility = LinearLayout.GONE
        webView.visibility = WebView.VISIBLE
        webView.loadUrl(url)
    }

    private fun showDomainEntryScreen() {
        webView.visibility = WebView.GONE
        domainEntryLayout.visibility = LinearLayout.VISIBLE
        // If a domain was previously saved, show it in the edit box
        getSavedDomain()?.let { domainEditText.setText(it) }
    }

    private fun saveDomain(url: String) {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_DOMAIN, url).apply()
    }

    private fun getSavedDomain(): String? {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_DOMAIN, null)
    }

    // Menu: "Change Domain" and "Reload"
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_change_domain -> {
                showDomainEntryScreen()
                true
            }
            R.id.action_reload -> {
                webView.reload()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onBackPressed() {
        if (webView.visibility == WebView.VISIBLE && webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
