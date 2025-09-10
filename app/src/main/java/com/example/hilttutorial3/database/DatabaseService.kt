package com.example.hilttutorial3.database

import android.util.Log
import com.example.hilttutorial3.TAG
import javax.inject.Inject

open class DatabaseService @Inject constructor() {
    fun log(message: String) {
        Log.d(TAG, "DatabaseService: $message")
    }
}