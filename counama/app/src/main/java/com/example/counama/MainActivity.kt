package com.counama

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Cek status login
        val sharedPrefHelper = SharedPreferencesHelper(this)

        Handler(Looper.getMainLooper()).postDelayed({
            if (sharedPrefHelper.isLoggedIn()) {
                // Jika sudah login, langsung ke Home
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
            } else {
                // Jika belum login, ke Login
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
            }
            finish()
        }, 1000) // Delay 1 detik untuk splash effect
    }
}