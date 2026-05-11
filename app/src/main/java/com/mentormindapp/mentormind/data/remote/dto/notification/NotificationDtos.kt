package com.mentormindapp.mentormind.data.remote.dto.notification

import kotlinx.serialization.Serializable

@Serializable
data class NotificationResponseDto(
    val id: Long,
    val title: String,
    val body: String,
    val type: String,
    val relatedResource: RelatedResourceResponseDto? = null,
    val isRead: Boolean = false,
    val createdAt: String
)

@Serializable
data class RelatedResourceResponseDto(
    val id: String,
    val type: String
)

@Serializable
data class UnreadNotificationsCountResponseDto(
    val count: Int
)

@Serializable
data class MarkNotificationReadRequestDto(
    val isRead: Boolean = true
)
