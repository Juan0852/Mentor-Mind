package com.mentormindapp.mentormind.domain.repository

import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.CourseRoom
import com.mentormindapp.mentormind.domain.model.Message

interface MessageRepository {
    suspend fun getCourseRoom(courseId: Long): AppResult<CourseRoom>
    suspend fun sendMessage(courseId: Long, body: String): AppResult<Message>
    suspend fun pinMessage(courseId: Long, messageId: Long, isPinned: Boolean): AppResult<Message>
    suspend fun deleteMessage(courseId: Long, messageId: Long, scope: MessageDeleteScope): AppResult<Unit>
}

enum class MessageDeleteScope(val remoteValue: String) {
    FOR_ME("FOR_ME"),
    FOR_EVERYONE("FOR_EVERYONE")
}
