package com.mentormindapp.mentormind.data.remote.dto.auth

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(
    val email: String,
    val password: String
)

@Serializable
data class RegisterRequestDto(
    val username: String,
    val email: String,
    val password: String,
    val profileImageUrl: String? = null,
    val rol: String? = null,
    val programmingLanguages: List<String>? = null
)

@Serializable
data class AuthSessionResponseDto(
    @SerialName("accessToken")
    val accessToken: String? = null,
    @SerialName("token")
    val token: String? = null,
    @SerialName("refreshToken")
    val refreshToken: String? = null,
    @SerialName("id")
    val userId: Long? = null
)
