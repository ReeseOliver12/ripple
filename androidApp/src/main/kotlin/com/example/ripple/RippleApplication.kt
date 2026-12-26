package com.example.ripple

import android.app.Application
import com.example.ripple.di.appModule
import com.example.ripple.di.dataModule
import com.example.ripple.di.domainModule
import com.example.ripple.di.serviceModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class RippleApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@RippleApplication)
            modules(appModule, dataModule, domainModule, serviceModule)
        }
    }
}
