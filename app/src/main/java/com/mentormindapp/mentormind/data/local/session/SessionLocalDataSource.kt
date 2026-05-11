package com.mentormindapp.mentormind.data.local.session

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.mentormindapp.mentormind.domain.model.AuthSession
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

private val Context.authSessionDataStore by preferencesDataStore(name = "auth_session")

class SessionLocalDataSource(
    context: Context
) {
    private val dataStore = context.applicationContext.authSessionDataStore

    val session: Flow<AuthSession?> = dataStore.data.map { preferences ->
        val accessToken = preferences[ACCESS_TOKEN].orEmpty()
        if (accessToken.isBlank()) {
            null
        } else {
            AuthSession(
                accessToken = accessToken,
                refreshToken = preferences[REFRESH_TOKEN],
                userId = preferences[USER_ID]
            )
        }
    }

    suspend fun saveSession(session: AuthSession) {
        dataStore.edit { preferences ->
            preferences[ACCESS_TOKEN] = session.accessToken
            session.refreshToken?.let { preferences[REFRESH_TOKEN] = it }
            session.userId?.let { preferences[USER_ID] = it }
        }
    }

    suspend fun clearSession() {
        dataStore.edit { preferences ->
            preferences.remove(ACCESS_TOKEN)
            preferences.remove(REFRESH_TOKEN)
            preferences.remove(USER_ID)
        }
    }

    fun currentAccessTokenBlocking(): String? {
        return runBlocking { session.first()?.accessToken }
    }

    private companion object {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
        val USER_ID = longPreferencesKey("user_id")
    }
}
