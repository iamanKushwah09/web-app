package com.example.domainwebview

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DomainEntryActivity : AppCompatActivity() {

    private val PREFS_NAME = "AppPrefs"
    private val KEY_DOMAIN = "saved_domain"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val savedDomain = prefs.getString(KEY_DOMAIN, null)

        // If domain is already saved or fixed in BuildConfig, skip this screen
        if (savedDomain != null || (BuildConfig.SITE_URL.isNotEmpty() && BuildConfig.SITE_URL != "\"\"")) {
            startMainActivity()
            return
        }

        setContentView(R.layout.activity_domain_entry)

        val etDomain = findViewById<EditText>(R.id.etDomain)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val url = etDomain.text.toString().trim()
            if (url.isNotEmpty() && (url.startsWith("http://") || url.startsWith("https://"))) {
                prefs.edit().putString(KEY_DOMAIN, url).apply()
                startMainActivity()
            } else {
                Toast.makeText(this, "Please enter a valid URL (http/https)", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun startMainActivity() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
