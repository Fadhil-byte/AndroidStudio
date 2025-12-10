package com.counama

import android.content.Context
import android.content.SharedPreferences

class SharedPreferencesHelper(context: Context) {
    private val sharedPref: SharedPreferences = context.getSharedPreferences(
        "UserPrefs", Context.MODE_PRIVATE
    )

    companion object {
        const val PREF_IS_LOGGED_IN = "is_logged_in"
        const val PREF_USERNAME = "username"
        const val PREF_EMAIL = "email"
    }

    fun saveLoginData(username: String, email: String) {
        with(sharedPref.edit()) {
            putBoolean(PREF_IS_LOGGED_IN, true)
            putString(PREF_USERNAME, username)
            putString(PREF_EMAIL, email)
            apply()
        }
    }

    fun isLoggedIn(): Boolean {
        return sharedPref.getBoolean(PREF_IS_LOGGED_IN, false)
    }

    fun getUsername(): String {
        return sharedPref.getString(PREF_USERNAME, "") ?: ""
    }

    fun getEmail(): String {
        return sharedPref.getString(PREF_EMAIL, "") ?: ""
    }

    fun clearLoginData() {
        with(sharedPref.edit()) {
            clear()
            apply()
        }
    }
}