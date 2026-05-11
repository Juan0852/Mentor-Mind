package com.mentormindapp.mentormind.ui.screens.splash

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.domain.repository.AuthRepository

@Composable
fun SplashRoute(
    authRepository: AuthRepository,
    onNavigate: (SplashDestination) -> Unit
) {
    val viewModel: SplashViewModel = viewModel(
        factory = SplashViewModel.factory(authRepository)
    )
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.destination) {
        uiState.destination?.let(onNavigate)
    }

    SplashScreen(uiState = uiState)
}
