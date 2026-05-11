package com.mentormindapp.mentormind.ui.screens.notifications

import androidx.lifecycle.ViewModel
import com.mentormindapp.mentormind.ui.screens.notifications.seeders.NotificationsSeeders
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class NotificationsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        NotificationsUiState(
            notifications = NotificationsSeeders.loaded
        )
    )
    val uiState = _uiState.asStateFlow()

    fun onMarkAsRead(notificationId: Long) {
        _uiState.update { state ->
            state.copy(
                notifications = state.notifications.map { notification ->
                    if (notification.id == notificationId) {
                        notification.copy(isRead = true)
                    } else {
                        notification
                    }
                }
            )
        }
    }

    fun onMarkAllAsRead() {
        _uiState.update { state ->
            state.copy(
                notifications = state.notifications.map { it.copy(isRead = true) }
            )
        }
    }
}