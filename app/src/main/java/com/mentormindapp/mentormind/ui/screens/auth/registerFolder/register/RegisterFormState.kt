package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register

data class RegisterFormState(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val usernameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
    val isUsernameTouched: Boolean = false,
    val isEmailTouched: Boolean = false,
    val isPasswordTouched: Boolean = false,
    val isConfirmPasswordTouched: Boolean = false,
    val hasSubmitted: Boolean = false
) {
    val isFormValid: Boolean
        get() = username.isNotBlank() &&
            email.isNotBlank() &&
            password.isNotBlank() &&
            confirmPassword.isNotBlank() &&
            usernameError == null &&
            emailError == null &&
            passwordError == null &&
            confirmPasswordError == null
}
