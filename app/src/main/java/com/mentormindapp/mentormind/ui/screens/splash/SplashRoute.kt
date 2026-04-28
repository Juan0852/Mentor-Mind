package com.mentormindapp.mentormind.ui.screens.splash

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SplashRoute(
    onNavigate: (SplashDestination) -> Unit
) {
    val viewModel: SplashViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.destination) {
        uiState.destination?.let(onNavigate)
    }

    SplashScreen(uiState = uiState)
}
