package com.mentormindapp.mentormind.ui.screens.auth.login

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LoginViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    fun onEmailChanged(email: String) {
        _uiState.update { state ->
            state.copy(
                form = state.form.copy(
                    email = email,
                    emailError = validateEmail(email)
                )
            )
        }
    }

    fun onPasswordChanged(password: String) {
        _uiState.update { state ->
            state.copy(
                form = state.form.copy(
                    password = password,
                    passwordError = validatePassword(password)
                )
            )
        }
    }

    fun onLoginClicked(): Boolean {
        val form = _uiState.value.form
        val emailError = validateEmail(form.email)
        val passwordError = validatePassword(form.password)

        _uiState.update { state ->
            state.copy(
                form = state.form.copy(
                    emailError = emailError,
                    passwordError = passwordError
                )
            )
        }

        return emailError == null && passwordError == null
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
        if (password.length < 8) return "La contraseña debe tener al menos 8 caracteres"
        if (!password.any { it.isUpperCase() }) return "La contraseña debe tener al menos una mayúscula"
        if (!password.any { it.isDigit() }) return "La contraseña debe tener al menos un número"
        if (!password.any { !it.isLetterOrDigit() }) {
            return "La contraseña debe tener al menos un carácter especial"
        }
        return null
    }
}
