package com.mentormindapp.mentormind.ui.screens.auth.login

data class LoginUiState(
    val form: LoginFormState = LoginFormState(),
    val isLoading: Boolean = false,
    val isPasswordRulesExpanded: Boolean = false
)
