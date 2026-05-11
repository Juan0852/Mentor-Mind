package com.mentormindapp.mentormind.data.remote.api

import com.mentormindapp.mentormind.data.remote.dto.auth.AuthSessionResponseDto
import com.mentormindapp.mentormind.data.remote.dto.auth.LoginRequestDto
import com.mentormindapp.mentormind.data.remote.dto.auth.RegisterRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDto): Response<AuthSessionResponseDto>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequestDto): Response<AuthSessionResponseDto>
}
