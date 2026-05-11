package com.mentormindapp.mentormind.ui.screens.notifications

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.domain.repository.NotificationRepository

@Composable
fun NotificationsRoute(
    notificationRepository: NotificationRepository,
    onBackClick: () -> Unit = {},
    onNotificationClick: (Long) -> Unit = {}
) {
    val viewModel: NotificationsViewModel = viewModel(
        factory = NotificationsViewModel.factory(notificationRepository)
    )
    val uiState by viewModel.uiState.collectAsState()

    NotificationsScreen(
        uiState = uiState,
        onBackClick = onBackClick,
        onNotificationClick = { notificationId ->
            viewModel.onNotificationClicked(notificationId)
            onNotificationClick(notificationId)
        },
        onMarkAllAsRead = viewModel::onMarkAllAsRead
    )
}
