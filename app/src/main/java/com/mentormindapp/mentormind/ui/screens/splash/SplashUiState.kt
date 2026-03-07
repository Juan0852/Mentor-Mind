package com.mentormindapp.mentormind.ui.screens.splash

sealed class SplashDestination {
    object Onboarding : SplashDestination()
    object Login : SplashDestination()
    object Home : SplashDestination()
}

data class SplashUiState(
    val destination: SplashDestination? = null
)
