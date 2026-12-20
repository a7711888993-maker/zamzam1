package com.zamzam.launcher

import android.content.Context
import android.content.SharedPreferences
import android.os.Build
import android.os.LocaleList
import java.util.Locale

/**
 * Persists and applies the user's chosen app language (ar / en),
 * independent of the system/vehicle language.
 */
object LocaleHelper {

    private const val PREFS = "zamzam_prefs"
    private const val KEY_LANG = "app_language"
    const val LANG_AR = "ar"
    const val LANG_EN = "en"

    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun getLanguage(context: Context): String =
        prefs(context).getString(KEY_LANG, LANG_AR) ?: LANG_AR

    fun setLanguage(context: Context, lang: String) {
        prefs(context).edit().putString(KEY_LANG, lang).apply()
    }

    fun isRtl(context: Context): Boolean = getLanguage(context) == LANG_AR

    /** Wrap a Context so its resources/strings use the stored language. */
    fun wrap(context: Context): Context {
        val lang = getLanguage(context)
        val locale = Locale(lang)
        Locale.setDefault(locale)

        val config = context.resources.configuration
        config.setLocale(locale)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            config.setLocales(LocaleList(locale))
        }
        return context.createConfigurationContext(config)
    }
}
