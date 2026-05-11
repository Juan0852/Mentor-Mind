package com.mentormindapp.mentormind.data.remote

import com.mentormindapp.mentormind.BuildConfig
import com.mentormindapp.mentormind.data.remote.interceptor.AuthTokenProvider
import com.mentormindapp.mentormind.data.remote.interceptor.BearerAuthInterceptor
import java.util.concurrent.TimeUnit
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object MentorMindNetworkModule {

    val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        explicitNulls = false
        encodeDefaults = true
    }

    fun createOkHttpClient(
        isDebug: Boolean = BuildConfig.DEBUG,
        tokenProvider: AuthTokenProvider? = null
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(NETWORK_TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .readTimeout(NETWORK_TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .writeTimeout(NETWORK_TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .apply {
                tokenProvider?.let { addInterceptor(BearerAuthInterceptor(it)) }

                if (isDebug) {
                    addInterceptor(
                        HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
                    )
                }
            }
            .build()
    }

    fun createRetrofit(
        baseUrl: String = BuildConfig.MENTOR_MIND_BASE_URL,
        okHttpClient: OkHttpClient = createOkHttpClient()
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl.withTrailingSlash())
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory(JSON_MEDIA_TYPE.toMediaType()))
            .build()
    }

    inline fun <reified T> createApi(retrofit: Retrofit = createRetrofit()): T {
        return retrofit.create(T::class.java)
    }

    private fun String.withTrailingSlash(): String {
        return if (endsWith("/")) this else "$this/"
    }

    private const val NETWORK_TIMEOUT_SECONDS = 30L
    private const val JSON_MEDIA_TYPE = "application/json"
}
