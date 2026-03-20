package com.jaipur.tourism.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jaipur.tourism.domain.model.User
import com.jaipur.tourism.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AuthUiState {
    object Idle    : AuthUiState()
    object Loading : AuthUiState()
    data class Success(val user: User? = null) : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _loginState    = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val loginState: StateFlow<AuthUiState> = _loginState

    private val _registerState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val registerState: StateFlow<AuthUiState> = _registerState

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginState.value = AuthUiState.Loading
            _loginState.value = try {
                val user = authRepository.login(email.trim(), password)
                AuthUiState.Success(user)
            } catch (e: Exception) {
                AuthUiState.Error(e.message ?: "Login failed. Check your credentials.")
            }
        }
    }

    fun register(email: String, username: String, password: String) {
        viewModelScope.launch {
            _registerState.value = AuthUiState.Loading
            _registerState.value = try {
                val success = authRepository.register(email.trim(), username.trim(), password)
                if (success) AuthUiState.Success() else AuthUiState.Error("Registration failed")
            } catch (e: Exception) {
                AuthUiState.Error(e.message ?: "Registration failed.")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            try { authRepository.logout() } catch (_: Exception) {}
        }
    }
}
