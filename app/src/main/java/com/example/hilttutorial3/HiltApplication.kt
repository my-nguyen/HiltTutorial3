package com.example.hilttutorial3

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

const val TAG = "HiltTag"

@HiltAndroidApp
class HiltApplication : Application() {
}