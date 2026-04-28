package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun RegisterRoute(
    onNextStepClick: () -> Unit = {},
    onBackToLoginClick: () -> Unit = {}
) {
    val viewModel: RegisterViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    RegisterScreen(
        uiState = uiState,
        onFullNameChanged = viewModel::onFullNameChanged,
        onEmailChanged = viewModel::onEmailChanged,
        onPasswordChanged = viewModel::onPasswordChanged,
        onConfirmPasswordChanged = viewModel::onConfirmPasswordChanged,
        onPasswordRulesExpandedChange = viewModel::onPasswordRulesExpandedChange,
        onRegisterAction = {
            if (viewModel.onRegisterClicked()) {
                onNextStepClick()
                viewModel.onRegisterNavigationHandled()
            }
        },
        onBackToLoginClick = onBackToLoginClick
    )
}
