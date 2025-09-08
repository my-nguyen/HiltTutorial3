package com.example.hilttutorial3.hilt

import com.example.hilttutorial3.network.CallInterceptor
import com.example.hilttutorial3.network.NetworkService
import com.example.hilttutorial3.network.ResponseInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import dagger.hilt.android.components.ViewComponent
import dagger.hilt.android.scopes.ActivityScoped

@Module
// @InstallIn(ActivityComponent::class, ViewComponent::class)
@InstallIn(ActivityComponent::class)
class NetworkModule {
    /*@Binds
    abstract fun bindNetworkAdapter(impl: MyNetworkAdapter): NetworkAdapter*/

    /*@Provides
    fun provideNetworkService(): NetworkService {
        return NetworkService.Builder()
            .host("google.com")
            .protocol("HTTPS")
            .build()
    }*/

    @ActivityScoped
    @ResponseInterceptorAnnotation
    @Provides
    fun provideResponseNetwork() : NetworkService {
        return NetworkService.Builder()
            .host("google.com")
            .protocol("HTTPS")
            .interceptor(ResponseInterceptor())
            .build()
    }

    @ActivityScoped
    @CallInterceptorAnnotation
    @Provides
    fun provideCallNetwork() : NetworkService {
        return NetworkService.Builder()
            .host("google.com")
            .protocol("HTTPS")
            .interceptor(CallInterceptor())
            .build()
    }
}