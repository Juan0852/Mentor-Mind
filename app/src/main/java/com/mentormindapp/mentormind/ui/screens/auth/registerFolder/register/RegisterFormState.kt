package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register

data class RegisterFormState(
    val fullName: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val fullNameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
    val isFullNameTouched: Boolean = false,
    val isEmailTouched: Boolean = false,
    val isPasswordTouched: Boolean = false,
    val isConfirmPasswordTouched: Boolean = false,
    val hasSubmitted: Boolean = false
) {
    val isFormValid: Boolean
        get() = fullName.isNotBlank() &&
            email.isNotBlank() &&
            password.isNotBlank() &&
            confirmPassword.isNotBlank() &&
            fullNameError == null &&
            emailError == null &&
            passwordError == null &&
            confirmPasswordError == null
}
