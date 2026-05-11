package com.mentormindapp.mentormind.data.repository

import com.mentormindapp.mentormind.data.mapper.notification.toDomain
import com.mentormindapp.mentormind.data.remote.api.NotificationApi
import com.mentormindapp.mentormind.data.remote.safeNetworkCall
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Notification
import com.mentormindapp.mentormind.domain.model.map
import com.mentormindapp.mentormind.domain.repository.NotificationRepository

class RemoteNotificationRepository(
    private val notificationApi: NotificationApi
) : NotificationRepository {

    override suspend fun getNotifications(page: Int?, size: Int?): AppResult<List<Notification>> {
        return safeNetworkCall { notificationApi.getNotifications(page = page, size = size) }
            .map { pageDto -> pageDto.content.map { it.toDomain() } }
    }

    override suspend fun getUnreadCount(): AppResult<Int> {
        return safeNetworkCall { notificationApi.getUnreadCount() }
            .map { count -> count.toInt() }
    }

    override suspend fun markNotificationRead(notificationId: Long): AppResult<Unit> {
        return safeNetworkCall { notificationApi.markNotificationRead(notificationId) }.map { }
    }

    override suspend fun markAllNotificationsRead(): AppResult<Unit> {
        return safeNetworkCall { notificationApi.markAllNotificationsRead() }.map { }
    }
}
