package com.zamzam.launcher

import android.app.Application
import android.content.Context

class ZamzamApplication : Application() {

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(LocaleHelper.wrap(base))
    }

    override fun onCreate() {
        super.onCreate()
        ThemeHelper.applyNightMode(this)
    }
}
