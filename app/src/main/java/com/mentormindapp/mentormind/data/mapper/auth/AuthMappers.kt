package com.mentormindapp.mentormind.data.mapper.auth

import com.mentormindapp.mentormind.data.remote.dto.auth.AuthSessionResponseDto
import com.mentormindapp.mentormind.domain.model.AuthSession

fun AuthSessionResponseDto.toDomain(): AuthSession? {
    val resolvedAccessToken = accessToken ?: token
    return resolvedAccessToken
        ?.takeIf { it.isNotBlank() }
        ?.let {
            AuthSession(
                accessToken = it,
                refreshToken = refreshToken,
                userId = userId
            )
        }
}
