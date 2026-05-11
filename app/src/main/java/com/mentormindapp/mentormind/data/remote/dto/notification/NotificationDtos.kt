package com.mentormindapp.mentormind.data.remote.dto.notification

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NotificationResponseDto(
    val id: Long,
    val title: String,
    @SerialName("message")
    val body: String,
    val type: String,
    @SerialName("referenceId")
    val referenceId: Long? = null,
    val isRead: Boolean = false,
    @SerialName("createdAt")
    val createdAt: String
)
