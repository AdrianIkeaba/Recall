package com.ghostdev.recall

import android.app.Application
import com.ghostdev.recall.di.initKoin
import com.ghostdev.recall.logging.initLogging
import org.koin.android.ext.koin.androidContext

class AppClass : Application() {
    override fun onCreate() {
        super.onCreate()
        initLogging()
        initKoin {
            androidContext(this@AppClass)
        }
    }
}