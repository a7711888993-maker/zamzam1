package com.zamzam.launcher

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate

/**
 * Applies the stored dark/light preference to AppCompatDelegate.
 * Must run before setContentView() in every Activity (and at process
 * start in the Application) so the first inflate already uses the
 * right night-mode resources instead of flashing the wrong theme and
 * triggering an Activity recreate.
 */
object ThemeHelper {

    private const val PREFS = "zamzam_prefs"
    private const val KEY_DARK_MODE = "dark_mode"

    fun isDarkMode(context: Context): Boolean =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getBoolean(KEY_DARK_MODE, true)

    fun setDarkMode(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }

    fun applyNightMode(context: Context) {
        val mode = if (isDarkMode(context)) AppCompatDelegate.MODE_NIGHT_YES
                   else AppCompatDelegate.MODE_NIGHT_NO
        if (AppCompatDelegate.getDefaultNightMode() != mode) {
            AppCompatDelegate.setDefaultNightMode(mode)
        }
    }
}
