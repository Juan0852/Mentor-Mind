package com.mentormindapp.mentormind.data.remote.interceptor

fun interface AuthTokenProvider {
    fun token(): String?
}
