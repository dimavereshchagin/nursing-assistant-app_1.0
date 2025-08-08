package com.nursingassistant.util

import android.content.Context
import android.content.res.Configuration
import java.util.*

object LocaleManager {
    fun applyLanguage(context: Context, lang: String): Context {
        val config = context.resources.configuration
        val locale = Locale(lang)
        Locale.setDefault(locale)
        config.setLocale(locale)
        return context.createConfigurationContext(config)
    }

    fun getCurrentLanguage(context: Context): String {
        val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        return prefs.getString("language", "ru") ?: "ru"
    }

    fun setLanguage(context: Context, lang: String) {
        val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        prefs.edit().putString("language", lang).apply()
    }
}