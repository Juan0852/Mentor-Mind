package com.mentormindapp.mentormind.ui.screens.auth.login

data class LoginFormState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val isEmailTouched: Boolean = false,
    val isPasswordTouched: Boolean = false,
    val hasSubmitted: Boolean = false
) {
    val isFormValid: Boolean
        get() = email.isNotBlank() &&
            password.isNotBlank() &&
            emailError == null &&
            passwordError == null
}
