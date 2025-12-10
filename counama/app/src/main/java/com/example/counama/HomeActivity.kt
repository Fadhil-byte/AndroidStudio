package com.counama

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.counama.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    private lateinit var sharedPrefHelper: SharedPreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sharedPrefHelper = SharedPreferencesHelper(this)

        // Cek jika belum login
        if (!sharedPrefHelper.isLoggedIn()) {
            navigateToLogin()
            return
        }

        setupViews()
    }

    private fun setupViews() {
        // Tampilkan data user
        val username = sharedPrefHelper.getUsername()
        val email = sharedPrefHelper.getEmail()

        binding.tvWelcome.text = "Halo, $username!"
        binding.tvEmail.text = email

        binding.btnLogout.setOnClickListener {
            performLogout()
        }

        binding.btnProfile.setOnClickListener {
            Toast.makeText(this, "Fitur profile belum tersedia", Toast.LENGTH_SHORT).show()
        }
    }

    private fun performLogout() {
        sharedPrefHelper.clearLoginData()
        Toast.makeText(this, "Logout berhasil", Toast.LENGTH_SHORT).show()
        navigateToLogin()
    }

    private fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}