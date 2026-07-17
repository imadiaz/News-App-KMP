package com.bookapp

import android.app.Application
import com.bookapp.di.KoinInitializer
import org.koin.android.ext.koin.androidContext

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        KoinInitializer.init({
            androidContext(this@MainApplication)
        })
    }
}