package com.kinyua_carson.vap_technologies_test

import android.app.Application
import com.kinyua_carson.vap_technologies_test.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            modules(appModule)
            androidLogger(level = Level.ERROR)
            androidContext(this@App)
        }
    }
}
