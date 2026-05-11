package com.mentormindapp.mentormind.data.repository

import com.mentormindapp.mentormind.data.mapper.notification.toDomain
import com.mentormindapp.mentormind.data.remote.api.NotificationApi
import com.mentormindapp.mentormind.data.remote.dto.notification.MarkNotificationReadRequestDto
import com.mentormindapp.mentormind.data.remote.safeNetworkCall
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Notification
import com.mentormindapp.mentormind.domain.model.map
import com.mentormindapp.mentormind.domain.repository.NotificationRepository

class RemoteNotificationRepository(
    private val notificationApi: NotificationApi
) : NotificationRepository {

    override suspend fun getNotifications(): AppResult<List<Notification>> {
        return safeNetworkCall { notificationApi.getNotifications() }
            .map { notifications -> notifications.map { it.toDomain() } }
    }

    override suspend fun getUnreadCount(): AppResult<Int> {
        return safeNetworkCall { notificationApi.getUnreadCount() }.map { it.count }
    }

    override suspend fun markNotificationRead(
        notificationId: Long,
        isRead: Boolean
    ): AppResult<Notification> {
        return safeNetworkCall {
            notificationApi.markNotificationRead(
                notificationId = notificationId,
                request = MarkNotificationReadRequestDto(isRead = isRead)
            )
        }.map { it.toDomain() }
    }

    override suspend fun markAllNotificationsRead(): AppResult<List<Notification>> {
        return safeNetworkCall { notificationApi.markAllNotificationsRead() }
            .map { notifications -> notifications.map { it.toDomain() } }
    }
}
