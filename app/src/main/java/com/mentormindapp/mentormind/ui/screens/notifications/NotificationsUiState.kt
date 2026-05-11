package com.mentormindapp.mentormind.ui.screens.notifications

data class NotificationsUiState(
    val notifications: List<NotificationUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
) {
    val unreadCount: Int
        get() = notifications.count { !it.isRead }
}