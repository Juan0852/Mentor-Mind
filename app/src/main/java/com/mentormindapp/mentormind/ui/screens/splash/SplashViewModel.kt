package com.mentormindapp.mentormind.ui.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SplashViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(SplashUiState())
    val uiState = _uiState.asStateFlow()

    init {
        decideDestinationSimulated()
    }

    private fun decideDestinationSimulated() {
        viewModelScope.launch {
            delay(1500) // Simula duración del splash

            // 🔧 SIMULACIÓN (luego vendrá DataStore)
            val isLoggedIn = false
            val hasSeenOnboarding = false

            _uiState.value = SplashUiState(
                destination = when {
                    isLoggedIn -> SplashDestination.Home
                    hasSeenOnboarding -> SplashDestination.Login
                    else -> SplashDestination.Onboarding
                }
            )
        }
    }
}
