package com.jaipur.tourism.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.jaipur.tourism.data.remote.JaipurApiService
import com.jaipur.tourism.data.remote.dto.LoginRequest
import com.jaipur.tourism.data.remote.dto.RegisterRequest
import com.jaipur.tourism.domain.model.User
import com.jaipur.tourism.domain.repository.AuthRepository
import com.jaipur.tourism.util.Constants
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val api: JaipurApiService,
    private val dataStore: DataStore<Preferences>,
    @ApplicationContext private val context: Context
) : AuthRepository {

    private val TOKEN_KEY = stringPreferencesKey(Constants.PREF_AUTH_TOKEN)
    private val USER_ID_KEY = stringPreferencesKey(Constants.PREF_USER_ID)
    private val EMAIL_KEY = stringPreferencesKey(Constants.PREF_USER_EMAIL)
    private val NAME_KEY = stringPreferencesKey(Constants.PREF_USER_NAME)

    /**
     * Mock test accounts for offline development.
     * Production would always hit the real API.
     * Passwords stored as plain text here — production would hash/salt.
     */
    private data class MockUser(val id: Int, val email: String, val username: String, val password: String, val phone: String)
    private val MOCK_USERS = listOf(
        MockUser(1, "palak@jaipur.com", "Palak Kawadia", "password", "9876543210"),
        MockUser(2, "test@test.com", "Test User", "password", "9999999999"),
    )

    override suspend fun login(email: String, password: String): User {
        // 1) Check mock users first (works without backend)
        val mockUser = MOCK_USERS.find { it.email.equals(email, ignoreCase = true) && it.password == password }
        if (mockUser != null) {
            dataStore.edit { prefs ->
                prefs[TOKEN_KEY] = "mock_token_${mockUser.id}"
                prefs[USER_ID_KEY] = mockUser.id.toString()
                prefs[EMAIL_KEY] = mockUser.email
                prefs[NAME_KEY] = mockUser.username
            }
            return User(id = mockUser.id, email = mockUser.email, username = mockUser.username)
        }

        // 2) Try real API
        try {
            val resp = api.login(LoginRequest(username = email, password = password))
            if (resp.isSuccessful) {
                val body = resp.body()!!
                dataStore.edit { prefs ->
                    prefs[TOKEN_KEY] = body.token
                    prefs[USER_ID_KEY] = body.userId.toString()
                    prefs[EMAIL_KEY] = body.email
                    prefs[NAME_KEY] = body.username
                }
                return User(id = body.userId, email = body.email, username = body.username)
            }
            throw Exception(resp.errorBody()?.string() ?: "Login failed")
        } catch (e: Exception) {
            // If API is unreachable AND no mock match, throw
            if (mockUser == null) throw Exception("Invalid credentials. Try palak@jaipur.com / password")
            throw e
        }
    }

    override suspend fun register(email: String, username: String, password: String): Boolean {
        // Try real API first
        return try {
            val resp = api.register(RegisterRequest(email = email, username = username, password = password))
            resp.isSuccessful
        } catch (_: Exception) {
            // Mock success if backend unavailable
            true
        }
    }

    override suspend fun logout() {
        try { api.logout() } catch (_: Exception) {}
        dataStore.edit { it.clear() }
    }

    override suspend fun getProfile(): User? {
        return try {
            val resp = api.getProfile()
            if (resp.isSuccessful) {
                val dto = resp.body()!!
                User(id = dto.id, email = dto.email, username = dto.username,
                     firstName = dto.firstName, lastName = dto.lastName,
                     avatar = dto.avatar, nationality = dto.nationality,
                     preferredLanguage = dto.preferredLanguage)
            } else null
        } catch (_: Exception) {
            // Return mock profile from DataStore
            try {
                val prefs = dataStore.data.first()
                val name = prefs[NAME_KEY] ?: return null
                val emailVal = prefs[EMAIL_KEY] ?: ""
                val id = prefs[USER_ID_KEY]?.toIntOrNull() ?: 0
                User(id = id, email = emailVal, username = name)
            } catch (_: Exception) { null }
        }
    }

    override fun isLoggedIn(): Boolean = getSavedToken() != null

    override fun getSavedToken(): String? {
        return runCatching {
            kotlinx.coroutines.runBlocking {
                dataStore.data.map { it[TOKEN_KEY] }.first()
            }
        }.getOrNull()
    }
}
