package com.example.hilttutorial3.network

import android.util.Log
import com.example.hilttutorial3.TAG

// Builder pattern
class NetworkService private constructor(builder: Builder) {
    private val protocol: String?
    private val host: String?
    private val path: String?
    private val interceptor: Interceptor?

    init {
        protocol = builder.protocol
        host = builder.host
        path = builder.path
        interceptor = builder.interceptor
    }

    fun performNetwork() {
        interceptor?.log("performNetwork")
        Log.d(TAG, "performNetwork: $this")
    }

    class Builder {
        var protocol: String? = null
            private set
        var host: String? = null
            private set
        var path: String? = null
            private set
        var interceptor: Interceptor? = null
            private set

        // the following methods returns Builder, to create a Builder pattern
        fun protocol(protocol: String) = apply { this.protocol = protocol }
        fun host(host: String) = apply { this.host = host }
        fun path(path: String) = apply { this.path = path }
        fun interceptor(interceptor: Interceptor) = apply { this.interceptor = interceptor }

        fun build() = NetworkService(this)
    }
}