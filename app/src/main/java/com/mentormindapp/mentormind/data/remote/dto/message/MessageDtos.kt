package com.mentormindapp.mentormind.data.remote.dto.message

import com.mentormindapp.mentormind.data.remote.dto.common.UserSummaryResponseDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MessageResponseDto(
    val id: Long,
    @SerialName("courseId")
    val courseId: Long? = null,
    val author: UserSummaryResponseDto? = null,
    val content: String,
    val isPinned: Boolean = false,
    @SerialName("createdAt")
    val createdAt: String
)

@Serializable
data class SendMessageRequestDto(
    val content: String
)
