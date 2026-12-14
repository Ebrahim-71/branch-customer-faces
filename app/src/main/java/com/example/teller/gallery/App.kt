package com.example.teller.gallery

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("branch-customer-faces", "engine ready=$ok ($message)") }
    }
}
