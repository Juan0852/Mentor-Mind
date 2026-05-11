package com.mentormindapp.mentormind.domain.repository

import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Message

interface MessageRepository {
    suspend fun getCourseMessages(courseId: Long, page: Int? = null, size: Int? = null): AppResult<List<Message>>
    suspend fun getPinnedMessages(courseId: Long): AppResult<List<Message>>
    suspend fun sendMessage(courseId: Long, content: String): AppResult<Message>
    suspend fun pinMessage(courseId: Long, messageId: Long): AppResult<Message>
    suspend fun deleteMessage(courseId: Long, messageId: Long): AppResult<Unit>
}
