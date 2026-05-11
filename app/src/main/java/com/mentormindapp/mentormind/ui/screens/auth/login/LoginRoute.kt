package com.mentormindapp.mentormind.ui.screens.auth.login

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.domain.repository.AuthRepository

@Composable
fun LoginRoute(
    authRepository: AuthRepository,
    onLoginClick: () -> Unit = {},
    onForgotPasswordClick: () -> Unit = {},
    onGoogleClick: () -> Unit = {},
    onFacebookClick: () -> Unit = {},
    onRegisterClick: () -> Unit = {}
) {
    val viewModel: LoginViewModel = viewModel(
        factory = LoginViewModel.factory(authRepository)
    )
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is LoginUiEvent.ShowSnackbar -> snackbarHostState.showSnackbar(event.message)
                LoginUiEvent.NavigateHome -> {
                    onLoginClick()
                    viewModel.onLoginNavigationHandled()
                }
            }
        }
    }

    LoginScreen(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onEmailChanged = viewModel::onEmailChanged,
        onPasswordChanged = viewModel::onPasswordChanged,
        onPasswordRulesExpandedChange = viewModel::onPasswordRulesExpandedChange,
        onLoginAction = viewModel::onLoginClicked,
        onForgotPasswordClick = onForgotPasswordClick,
        onGoogleClick = onGoogleClick,
        onFacebookClick = onFacebookClick,
        onRegisterClick = onRegisterClick
    )
}
