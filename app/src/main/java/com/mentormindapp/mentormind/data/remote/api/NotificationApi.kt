package com.mentormindapp.mentormind.data.remote.api

import com.mentormindapp.mentormind.data.remote.dto.common.ApiMessageResponseDto
import com.mentormindapp.mentormind.data.remote.dto.common.PageDto
import com.mentormindapp.mentormind.data.remote.dto.notification.NotificationResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.Path
import retrofit2.http.Query

interface NotificationApi {

    @GET("notifications")
    suspend fun getNotifications(
        @Query("page") page: Int? = null,
        @Query("size") size: Int? = null
    ): Response<PageDto<NotificationResponseDto>>

    @GET("notifications/unread-count")
    suspend fun getUnreadCount(): Response<Long>

    @PATCH("notifications/{notificationId}/read")
    suspend fun markNotificationRead(
        @Path("notificationId") notificationId: Long
    ): Response<ApiMessageResponseDto>

    @PATCH("notifications/read-all")
    suspend fun markAllNotificationsRead(): Response<ApiMessageResponseDto>
}
