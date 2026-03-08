package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register

data class RegisterUiState(
    val form: RegisterFormState = RegisterFormState(),
    val isLoading: Boolean = false,
    val isPasswordRulesExpanded: Boolean = false
)
