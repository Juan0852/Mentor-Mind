package com.mentormindapp.mentormind.ui.screens.auth.login

sealed interface LoginUiEvent {
    data class ShowSnackbar(val message: String) : LoginUiEvent
    data object NavigateHome : LoginUiEvent
}
