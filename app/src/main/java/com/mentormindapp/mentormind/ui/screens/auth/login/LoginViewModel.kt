package com.mentormindapp.mentormind.ui.screens.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val passwordGenericError =
        "Contraseña inválida. Toca el ícono (i) para ver los requisitos."

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()
    private val _events = MutableSharedFlow<LoginUiEvent>()
    val events = _events.asSharedFlow()

    fun onEmailChanged(email: String) {
        _uiState.update { state ->
            val touched = state.form.isEmailTouched || email.isNotEmpty()
            val shouldShowError = touched || state.form.hasSubmitted
            state.copy(
                form = state.form.copy(
                    email = email,
                    isEmailTouched = touched,
                    emailError = if (shouldShowError) validateEmail(email) else null
                )
            )
        }
    }

    fun onPasswordChanged(password: String) {
        _uiState.update { state ->
            val touched = state.form.isPasswordTouched || password.isNotEmpty()
            val shouldShowError = touched || state.form.hasSubmitted
            state.copy(
                form = state.form.copy(
                    password = password,
                    isPasswordTouched = touched,
                    passwordError = if (shouldShowError) validatePassword(password) else null
                )
            )
        }
    }

    fun onLoginClicked(): Boolean {
        val form = _uiState.value.form
        val emailError = validateEmail(form.email)
        val passwordError = validatePassword(form.password)
        val isValid = emailError == null && passwordError == null

        _uiState.update { state ->
            state.copy(
                isLoading = isValid,
                form = state.form.copy(
                    hasSubmitted = true,
                    isEmailTouched = true,
                    isPasswordTouched = true,
                    emailError = emailError,
                    passwordError = passwordError
                )
            )
        }

        if (!isValid) {
            viewModelScope.launch {
                _events.emit(LoginUiEvent.ShowSnackbar("Correo electrónico ya en uso."))
            }
        }

        return isValid
    }

    fun onLoginNavigationHandled() {
        _uiState.update { state ->
            state.copy(isLoading = false)
        }
    }

    fun onPasswordRulesExpandedChange(expanded: Boolean) {
        _uiState.update { state ->
            state.copy(isPasswordRulesExpanded = expanded)
        }
    }

    private fun validateEmail(email: String): String? {
        if (email.isBlank()) return null
        if (!email.contains("@")) return "El correo debe contener @"
        if (!email.contains(".")) return "El correo debe contener un dominio válido"
        return null
    }

    private fun validatePassword(password: String): String? {
        if (password.isBlank()) return null
        if (password.length < 8) return passwordGenericError
        if (!password.any { it.isUpperCase() }) return passwordGenericError
        if (!password.any { it.isDigit() }) return passwordGenericError
        if (!password.any { !it.isLetterOrDigit() }) return passwordGenericError
        return null
    }
}
