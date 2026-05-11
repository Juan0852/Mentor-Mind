package com.mentormindapp.mentormind.data.mapper.message

import com.mentormindapp.mentormind.data.mapper.common.toDomain
import com.mentormindapp.mentormind.data.remote.dto.message.CourseRoomResponseDto
import com.mentormindapp.mentormind.data.remote.dto.message.MessageResponseDto
import com.mentormindapp.mentormind.domain.model.CourseRoom
import com.mentormindapp.mentormind.domain.model.Message

fun CourseRoomResponseDto.toDomain(): CourseRoom {
    return CourseRoom(
        courseId = courseId,
        title = title,
        participantsCount = participantsCount,
        teacher = teacher.toDomain(),
        messages = messages.map { it.toDomain() },
        pinnedMessages = pinnedMessages.map { it.toDomain() }
    )
}

fun MessageResponseDto.toDomain(): Message {
    return Message(
        id = id,
        author = author.toDomain(),
        body = body,
        createdAt = createdAt,
        isMine = isMine,
        isPinned = isPinned,
        deletedForMe = deletedForMe,
        deletedForEveryone = deletedForEveryone
    )
}
