package com.example.hilttutorial3.hilt

import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class CallInterceptorAnnotation

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ResponseInterceptorAnnotation