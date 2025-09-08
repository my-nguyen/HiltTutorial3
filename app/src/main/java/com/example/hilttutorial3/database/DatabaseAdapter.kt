package com.example.hilttutorial3.database

import android.content.Context
import android.util.Log
import com.example.hilttutorial3.TAG
import dagger.hilt.android.qualifiers.ActivityContext
import javax.inject.Inject

class DatabaseAdapter @Inject constructor(@ActivityContext private val context: Context, val service: DatabaseService) {
    fun log(message: String) {
        Log.d(TAG, "DatabaseAdapter: $message")
        service.log(message)
        Log.d(TAG, "Context available: $context")
    }
}