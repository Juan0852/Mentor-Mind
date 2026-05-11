package com.mentormindapp.mentormind.data.remote.interceptor

import com.mentormindapp.mentormind.data.local.session.SessionLocalDataSource

class DataStoreAuthTokenProvider(
    private val sessionLocalDataSource: SessionLocalDataSource
) : AuthTokenProvider {

    override fun token(): String? {
        return sessionLocalDataSource.currentAccessTokenBlocking()
    }
}
