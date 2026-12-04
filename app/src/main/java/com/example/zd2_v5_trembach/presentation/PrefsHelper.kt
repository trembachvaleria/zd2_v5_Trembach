package com.example.zd2_v5_trembach.presentation

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class PrefsHelper(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveUser(login: String, password: String) {
        val userMap = mapOf("login" to login, "password" to password)
        val json = gson.toJson(userMap)
        prefs.edit().putString("user_data", json).apply()
    }

    fun getLogin(): String {
        val json = prefs.getString("user_data", "") ?: ""
        if (json.isEmpty()) return ""
        val type = object : TypeToken<Map<String, String>>() {}.type
        val map: Map<String, String> = gson.fromJson(json, type)
        return map["login"] ?: ""
    }

    fun getPassword(): String {
        val json = prefs.getString("user_data", "") ?: ""
        if (json.isEmpty()) return ""
        val type = object : TypeToken<Map<String, String>>() {}.type
        val map: Map<String, String> = gson.fromJson(json, type)
        return map["password"] ?: ""
    }

    fun isLoggedIn(): Boolean = getLogin().isNotEmpty()

    fun logout() {
        prefs.edit().remove("user_data").apply()
    }
}