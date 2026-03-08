package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class RegisterViewModel : ViewModel() {

    private val passwordGenericError =
        "Contraseña inválida. Toca el ícono (i) para ver los requisitos."

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState = _uiState.asStateFlow()

    fun onFullNameChanged(fullName: String) {
        _uiState.update { state ->
            val touched = state.form.isFullNameTouched || fullName.isNotEmpty()
            val shouldShowError = touched || state.form.hasSubmitted
            state.copy(
                form = state.form.copy(
                    fullName = fullName,
                    isFullNameTouched = touched,
                    fullNameError = if (shouldShowError) validateFullName(fullName) else null
                )
            )
        }
    }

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
            val shouldShowConfirmError =
                state.form.isConfirmPasswordTouched || state.form.hasSubmitted

            state.copy(
                form = state.form.copy(
                    password = password,
                    isPasswordTouched = touched,
                    passwordError = if (shouldShowError) validatePassword(password) else null,
                    confirmPasswordError = if (shouldShowConfirmError) {
                        validateConfirmPassword(state.form.confirmPassword, password)
                    } else {
                        null
                    }
                )
            )
        }
    }

    fun onConfirmPasswordChanged(confirmPassword: String) {
        _uiState.update { state ->
            val touched = state.form.isConfirmPasswordTouched || confirmPassword.isNotEmpty()
            val shouldShowError = touched || state.form.hasSubmitted
            state.copy(
                form = state.form.copy(
                    confirmPassword = confirmPassword,
                    isConfirmPasswordTouched = touched,
                    confirmPasswordError = if (shouldShowError) {
                        validateConfirmPassword(confirmPassword, state.form.password)
                    } else {
                        null
                    }
                )
            )
        }
    }

    fun onRegisterClicked(): Boolean {
        val form = _uiState.value.form
        val fullNameError = validateFullName(form.fullName)
        val emailError = validateEmail(form.email)
        val passwordError = validatePassword(form.password)
        val confirmPasswordError = validateConfirmPassword(form.confirmPassword, form.password)
        val isValid = fullNameError == null &&
            emailError == null &&
            passwordError == null &&
            confirmPasswordError == null

        _uiState.update { state ->
            state.copy(
                isLoading = isValid,
                form = state.form.copy(
                    hasSubmitted = true,
                    isFullNameTouched = true,
                    isEmailTouched = true,
                    isPasswordTouched = true,
                    isConfirmPasswordTouched = true,
                    fullNameError = fullNameError,
                    emailError = emailError,
                    passwordError = passwordError,
                    confirmPasswordError = confirmPasswordError
                )
            )
        }

        return isValid
    }

    fun onRegisterNavigationHandled() {
        _uiState.update { state ->
            state.copy(isLoading = false)
        }
    }

    fun onPasswordRulesExpandedChange(expanded: Boolean) {
        _uiState.update { state ->
            state.copy(isPasswordRulesExpanded = expanded)
        }
    }

    private fun validateFullName(fullName: String): String? {
        if (fullName.isBlank()) return "El nombre es obligatorio"
        if (fullName.length < 3) return "El nombre debe tener al menos 3 caracteres"
        return null
    }

    private fun validateEmail(email: String): String? {
        if (email.isBlank()) return "El correo es obligatorio"
        if (!email.contains("@")) return "El correo debe contener @"
        if (!email.contains(".")) return "El correo debe contener un dominio válido"
        return null
    }

    private fun validatePassword(password: String): String? {
        if (password.isBlank()) return "La contraseña es obligatoria"
        if (password.length < 8) return passwordGenericError
        if (!password.any { it.isUpperCase() }) return passwordGenericError
        if (!password.any { it.isDigit() }) return passwordGenericError
        if (!password.any { !it.isLetterOrDigit() }) return passwordGenericError
        return null
    }

    private fun validateConfirmPassword(confirmPassword: String, password: String): String? {
        if (confirmPassword.isBlank()) return "Confirma tu contraseña"
        if (confirmPassword != password) return "Las contraseñas no coinciden"
        return null
    }
}
