package com.kvadroks.impuls.tele_tv.channels_tv

import android.app.Application
import com.kvadroks.base_module.di.baseModule
import com.kvadroks.base_module.di.repoModule
import com.kvadroks.base_module.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class TeleApp: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@TeleApp)
            modules(
                baseModule, viewModelModule, repoModule
            )
        }
    }
}