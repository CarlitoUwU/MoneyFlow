package com.moneyflow.app

import android.app.Application
import com.moneyflow.data.initializer.DataInitializer
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class MoneyFlowApp : Application() {

    @Inject
    lateinit var dataInitializer: DataInitializer

    override fun onCreate() {
        super.onCreate()
        dataInitializer.initialize()
    }
}