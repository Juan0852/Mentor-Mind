package com.mentormindapp.mentormind.data.di

import android.content.Context
import com.mentormindapp.mentormind.data.local.session.SessionLocalDataSource
import com.mentormindapp.mentormind.data.remote.MentorMindNetworkModule
import com.mentormindapp.mentormind.data.remote.api.AuthApi
import com.mentormindapp.mentormind.data.remote.interceptor.DataStoreAuthTokenProvider
import com.mentormindapp.mentormind.data.repository.RemoteAuthRepository
import com.mentormindapp.mentormind.domain.repository.AuthRepository

class MentorMindAppContainer private constructor(
    val sessionLocalDataSource: SessionLocalDataSource,
    val authRepository: AuthRepository
) {
    companion object {
        fun create(context: Context): MentorMindAppContainer {
            val sessionLocalDataSource = SessionLocalDataSource(context)
            val tokenProvider = DataStoreAuthTokenProvider(sessionLocalDataSource)
            val retrofit = MentorMindNetworkModule.createRetrofit(
                okHttpClient = MentorMindNetworkModule.createOkHttpClient(
                    tokenProvider = tokenProvider
                )
            )
            val authApi = retrofit.create(AuthApi::class.java)

            return MentorMindAppContainer(
                sessionLocalDataSource = sessionLocalDataSource,
                authRepository = RemoteAuthRepository(
                    authApi = authApi,
                    sessionLocalDataSource = sessionLocalDataSource
                )
            )
        }
    }
}
