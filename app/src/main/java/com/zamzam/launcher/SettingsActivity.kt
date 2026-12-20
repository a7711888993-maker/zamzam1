package com.zamzam.launcher

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.zamzam.launcher.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(LocaleHelper.wrap(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        // Defensive: keep this screen correct even if it's ever created
        // without MainActivity having run first in this process.
        ThemeHelper.applyNightMode(this)
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Language
        val isArabic = LocaleHelper.getLanguage(this) == LocaleHelper.LANG_AR
        binding.radioArabic.isChecked = isArabic
        binding.radioEnglish.isChecked = !isArabic

        binding.radioArabic.setOnClickListener { switchLanguage(LocaleHelper.LANG_AR) }
        binding.radioEnglish.setOnClickListener { switchLanguage(LocaleHelper.LANG_EN) }

        // Theme
        binding.switchDarkMode.isChecked = ThemeHelper.isDarkMode(this)
        binding.switchDarkMode.setOnCheckedChangeListener { _, checked ->
            ThemeHelper.setDarkMode(this, checked)
            restartApp()
        }

        binding.backButton.setOnClickListener { finish() }
    }

    private fun switchLanguage(lang: String) {
        if (LocaleHelper.getLanguage(this) == lang) return
        LocaleHelper.setLanguage(this, lang)
        restartApp()
    }

    /** Restart from MainActivity so the new locale/theme applies everywhere. */
    private fun restartApp() {
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        finish()
    }
}
