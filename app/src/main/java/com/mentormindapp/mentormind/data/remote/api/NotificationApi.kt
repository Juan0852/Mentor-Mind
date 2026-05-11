package com.mentormindapp.mentormind.data.remote.api

import com.mentormindapp.mentormind.data.remote.dto.notification.MarkNotificationReadRequestDto
import com.mentormindapp.mentormind.data.remote.dto.notification.NotificationResponseDto
import com.mentormindapp.mentormind.data.remote.dto.notification.UnreadNotificationsCountResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.Path

interface NotificationApi {

    @GET("notifications")
    suspend fun getNotifications(): Response<List<NotificationResponseDto>>

    @GET("notifications/unread-count")
    suspend fun getUnreadCount(): Response<UnreadNotificationsCountResponseDto>

    @PATCH("notifications/{notificationId}")
    suspend fun markNotificationRead(
        @Path("notificationId") notificationId: Long,
        @Body request: MarkNotificationReadRequestDto
    ): Response<NotificationResponseDto>

    @PATCH("notifications/read-all")
    suspend fun markAllNotificationsRead(): Response<List<NotificationResponseDto>>
}
