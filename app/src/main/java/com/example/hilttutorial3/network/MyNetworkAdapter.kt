package com.example.hilttutorial3.network

import android.util.Log
import com.example.hilttutorial3.TAG
import javax.inject.Inject

class MyNetworkAdapter @Inject constructor() : NetworkAdapter {
    override fun log(message: String) {
        Log.d(TAG, "MyNetworkAdapter: $message")
    }
}