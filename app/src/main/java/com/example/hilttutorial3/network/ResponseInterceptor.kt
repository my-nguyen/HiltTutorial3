package com.example.hilttutorial3.network

import android.util.Log
import com.example.hilttutorial3.TAG
import javax.inject.Inject

class ResponseInterceptor @Inject constructor() : Interceptor {
    override fun log(message: String) {
        Log.d(TAG, "ResponseInterceptor: $message")
    }
}