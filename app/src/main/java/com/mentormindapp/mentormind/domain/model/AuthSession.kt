package com.mentormindapp.mentormind.domain.model

data class AuthSession(
    val accessToken: String,
    val refreshToken: String? = null,
    val userId: Long? = null
) {
    val isValid: Boolean
        get() = accessToken.isNotBlank()
}
