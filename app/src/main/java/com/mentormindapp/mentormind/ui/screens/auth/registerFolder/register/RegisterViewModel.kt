package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mentormindapp.mentormind.domain.model.AppError
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val passwordGenericError =
        "Contraseña inválida. Toca el ícono (i) para ver los requisitos."

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState = _uiState.asStateFlow()
    private val _events = MutableSharedFlow<RegisterUiEvent>()
    val events = _events.asSharedFlow()

    fun onUsernameChanged(username: String) {
        _uiState.update { state ->
            val touched = state.form.isUsernameTouched || username.isNotEmpty()
            val shouldShowError = touched || state.form.hasSubmitted
            state.copy(
                form = state.form.copy(
                    username = username,
                    isUsernameTouched = touched,
                    usernameError = if (shouldShowError) validateUsername(username) else null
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

    fun onRegisterClicked() {
        val form = _uiState.value.form
        val usernameError = validateUsername(form.username)
        val emailError = validateEmail(form.email)
        val passwordError = validatePassword(form.password)
        val confirmPasswordError = validateConfirmPassword(form.confirmPassword, form.password)
        val isValid = usernameError == null &&
            emailError == null &&
            passwordError == null &&
            confirmPasswordError == null

        _uiState.update { state ->
            state.copy(
                isLoading = isValid,
                form = state.form.copy(
                    hasSubmitted = true,
                    isUsernameTouched = true,
                    isEmailTouched = true,
                    isPasswordTouched = true,
                    isConfirmPasswordTouched = true,
                    usernameError = usernameError,
                    emailError = emailError,
                    passwordError = passwordError,
                    confirmPasswordError = confirmPasswordError
                )
            )
        }

        if (!isValid) {
            viewModelScope.launch {
                _events.emit(RegisterUiEvent.ShowSnackbar("Revisa los datos del registro."))
            }
            return
        }

        viewModelScope.launch {
            when (val result = authRepository.register(form.username, form.email, form.password)) {
                is AppResult.Success -> _events.emit(RegisterUiEvent.NavigateNextStep)
                is AppResult.Error -> {
                    _uiState.update { state -> state.copy(isLoading = false) }
                    _events.emit(RegisterUiEvent.ShowSnackbar(result.error.toRegisterMessage()))
                }
            }
        }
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

    private fun validateUsername(username: String): String? {
        if (username.isBlank()) return "El nombre de usuario es obligatorio"
        if (username.length < 3) return "El nombre de usuario debe tener al menos 3 caracteres"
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

    private fun AppError.toRegisterMessage(): String {
        return when (this) {
            AppError.Network -> "No se pudo conectar con el servidor."
            AppError.Unauthorized -> "No se pudo autorizar el registro."
            AppError.EmptyBody -> "El servidor no devolvió sesión."
            is AppError.Validation -> message ?: "Revisa los datos ingresados."
            is AppError.Server -> message ?: "Error del servidor. Intenta de nuevo."
            is AppError.Unknown -> message ?: "No se pudo crear la cuenta."
        }
    }

    companion object {
        fun factory(authRepository: AuthRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return RegisterViewModel(authRepository) as T
                }
            }
        }
    }
}
