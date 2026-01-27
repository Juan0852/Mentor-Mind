package com.mentormindapp.mentormind.ui.screens.onboarding

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class OnboardingViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState = _uiState.asStateFlow()

    fun nextPage(maxPages: Int) {
        val state = _uiState.value

        if (state.currentPage < maxPages - 1) {
            _uiState.value = state.copy(
                currentPage = state.currentPage + 1
            )
        }
    }

    fun previousPage() {
        val state = _uiState.value

        if (state.currentPage > 0) {
            _uiState.value = state.copy(
                currentPage = state.currentPage - 1
            )
        }
    }

    fun reset() {
        _uiState.value = OnboardingUiState()
    }
}
