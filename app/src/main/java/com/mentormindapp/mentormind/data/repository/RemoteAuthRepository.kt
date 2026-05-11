package com.mentormindapp.mentormind.data.repository

import com.mentormindapp.mentormind.data.local.session.SessionLocalDataSource
import com.mentormindapp.mentormind.data.mapper.auth.toDomain
import com.mentormindapp.mentormind.data.remote.api.AuthApi
import com.mentormindapp.mentormind.data.remote.dto.auth.LoginRequestDto
import com.mentormindapp.mentormind.data.remote.dto.auth.RegisterRequestDto
import com.mentormindapp.mentormind.data.remote.safeNetworkCall
import com.mentormindapp.mentormind.domain.model.AppError
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.AuthSession
import com.mentormindapp.mentormind.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class RemoteAuthRepository(
    private val authApi: AuthApi,
    private val sessionLocalDataSource: SessionLocalDataSource
) : AuthRepository {

    override val session: Flow<AuthSession?> = sessionLocalDataSource.session

    override suspend fun login(email: String, password: String): AppResult<AuthSession> {
        val response = safeNetworkCall {
            authApi.login(LoginRequestDto(email = email, password = password))
        }

        return response.toSessionResult()
    }

    override suspend fun register(
        username: String,
        email: String,
        password: String,
        rol: String?,
        programmingLanguages: List<String>?
    ): AppResult<AuthSession> {
        val response = safeNetworkCall {
            authApi.register(
                RegisterRequestDto(
                    username = username,
                    email = email,
                    password = password,
                    rol = rol,
                    programmingLanguages = programmingLanguages
                )
            )
        }

        return response.toSessionResult()
    }

    override suspend fun logout() {
        sessionLocalDataSource.clearSession()
    }

    private suspend fun AppResult<com.mentormindapp.mentormind.data.remote.dto.auth.AuthSessionResponseDto>.toSessionResult():
        AppResult<AuthSession> {
        return when (this) {
            is AppResult.Error -> this
            is AppResult.Success -> {
                val session = data.toDomain()
                if (session == null) {
                    AppResult.Error(AppError.EmptyBody)
                } else {
                    sessionLocalDataSource.saveSession(session)
                    AppResult.Success(session)
                }
            }
        }
    }
}
