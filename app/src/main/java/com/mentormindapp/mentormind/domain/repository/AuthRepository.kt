package com.mentormindapp.mentormind.domain.repository

import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.AuthSession
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val session: Flow<AuthSession?>

    suspend fun login(email: String, password: String): AppResult<AuthSession>
    suspend fun register(
        username: String,
        email: String,
        password: String,
        rol: String? = null,
        programmingLanguages: List<String>? = null
    ): AppResult<AuthSession>
    suspend fun logout()
}
