package com.mentormindapp.mentormind.domain.repository

import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Notification

interface NotificationRepository {
    suspend fun getNotifications(): AppResult<List<Notification>>
    suspend fun getUnreadCount(): AppResult<Int>
    suspend fun markNotificationRead(notificationId: Long, isRead: Boolean = true): AppResult<Notification>
    suspend fun markAllNotificationsRead(): AppResult<List<Notification>>
}
