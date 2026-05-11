package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.domain.repository.AuthRepository

@Composable
fun RegisterRoute(
    authRepository: AuthRepository,
    onNextStepClick: () -> Unit = {},
    onBackToLoginClick: () -> Unit = {}
) {
    val viewModel: RegisterViewModel = viewModel(
        factory = RegisterViewModel.factory(authRepository)
    )
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                RegisterUiEvent.NavigateNextStep -> {
                    onNextStepClick()
                    viewModel.onRegisterNavigationHandled()
                }
                is RegisterUiEvent.ShowSnackbar -> snackbarHostState.showSnackbar(event.message)
            }
        }
    }

    RegisterScreen(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onFullNameChanged = viewModel::onFullNameChanged,
        onEmailChanged = viewModel::onEmailChanged,
        onPasswordChanged = viewModel::onPasswordChanged,
        onConfirmPasswordChanged = viewModel::onConfirmPasswordChanged,
        onPasswordRulesExpandedChange = viewModel::onPasswordRulesExpandedChange,
        onRegisterAction = viewModel::onRegisterClicked,
        onBackToLoginClick = onBackToLoginClick
    )
}
