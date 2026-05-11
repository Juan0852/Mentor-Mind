package com.mentormindapp.mentormind.data.remote.dto.message

import com.mentormindapp.mentormind.data.remote.dto.common.UserSummaryResponseDto
import kotlinx.serialization.Serializable

@Serializable
data class CourseRoomResponseDto(
    val courseId: Long,
    val title: String,
    val participantsCount: Int,
    val teacher: UserSummaryResponseDto,
    val messages: List<MessageResponseDto> = emptyList(),
    val pinnedMessages: List<MessageResponseDto> = emptyList()
)

@Serializable
data class MessageResponseDto(
    val id: Long,
    val author: UserSummaryResponseDto,
    val body: String,
    val createdAt: String,
    val isMine: Boolean = false,
    val isPinned: Boolean = false,
    val deletedForMe: Boolean = false,
    val deletedForEveryone: Boolean = false
)

@Serializable
data class SendMessageRequestDto(
    val body: String
)

@Serializable
data class PinMessageRequestDto(
    val isPinned: Boolean
)

@Serializable
data class DeleteMessageRequestDto(
    val scope: String
)
