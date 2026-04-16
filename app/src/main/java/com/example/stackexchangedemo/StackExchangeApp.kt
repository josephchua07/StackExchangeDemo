package com.example.stackexchangedemo

import android.app.Application
import com.example.stackexchangedemo.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class StackExchangeApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@StackExchangeApp)
            modules(appModule)
        }
    }
}