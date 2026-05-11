package com.mentormindapp.mentormind.data.mapper.message

import com.mentormindapp.mentormind.data.mapper.common.toDomain
import com.mentormindapp.mentormind.data.remote.dto.message.MessageResponseDto
import com.mentormindapp.mentormind.domain.model.Message
import com.mentormindapp.mentormind.domain.model.User
import com.mentormindapp.mentormind.domain.model.UserRole

fun MessageResponseDto.toDomain(): Message {
    val resolvedAuthor = author?.toDomain()
    return Message(
        id = id,
        author = resolvedAuthor ?: User(id = 0, username = "", role = UserRole.STUDENT),
        body = content,
        createdAt = createdAt,
        isMine = false,
        isPinned = isPinned,
        deletedForMe = false,
        deletedForEveryone = false
    )
}
