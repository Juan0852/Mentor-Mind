package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register

sealed interface RegisterUiEvent {
    data class ShowSnackbar(val message: String) : RegisterUiEvent
    data object NavigateNextStep : RegisterUiEvent
}
