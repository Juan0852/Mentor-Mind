package com.mentormindapp.mentormind.domain.repository

import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Notification

interface NotificationRepository {
    suspend fun getNotifications(page: Int? = null, size: Int? = null): AppResult<List<Notification>>
    suspend fun getUnreadCount(): AppResult<Int>
    suspend fun markNotificationRead(notificationId: Long): AppResult<Unit>
    suspend fun markAllNotificationsRead(): AppResult<Unit>
}
