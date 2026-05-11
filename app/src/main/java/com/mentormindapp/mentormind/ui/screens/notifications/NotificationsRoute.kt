package com.mentormindapp.mentormind.ui.screens.notifications

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun NotificationsRoute(
    onBackClick: () -> Unit = {},
    onNotificationClick: (Long) -> Unit = {}
) {
    val viewModel: NotificationsViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    NotificationsScreen(
        uiState = uiState,
        onBackClick = onBackClick,
        onNotificationClick = onNotificationClick
    )
}