package com.mentormindapp.mentormind.data.repository

import com.mentormindapp.mentormind.data.mapper.message.toDomain
import com.mentormindapp.mentormind.data.remote.api.MessageApi
import com.mentormindapp.mentormind.data.remote.dto.message.SendMessageRequestDto
import com.mentormindapp.mentormind.data.remote.safeNetworkCall
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Message
import com.mentormindapp.mentormind.domain.model.map
import com.mentormindapp.mentormind.domain.repository.MessageRepository

class RemoteMessageRepository(
    private val messageApi: MessageApi
) : MessageRepository {

    override suspend fun getCourseMessages(courseId: Long, page: Int?, size: Int?): AppResult<List<Message>> {
        return safeNetworkCall { messageApi.getCourseMessages(courseId, page, size) }
            .map { pageDto -> pageDto.content.map { it.toDomain() } }
    }

    override suspend fun getPinnedMessages(courseId: Long): AppResult<List<Message>> {
        return safeNetworkCall { messageApi.getPinnedMessages(courseId) }
            .map { messages -> messages.map { it.toDomain() } }
    }

    override suspend fun sendMessage(courseId: Long, content: String): AppResult<Message> {
        return safeNetworkCall {
            messageApi.sendMessage(courseId, SendMessageRequestDto(content = content))
        }.map { it.toDomain() }
    }

    override suspend fun pinMessage(courseId: Long, messageId: Long): AppResult<Message> {
        return safeNetworkCall {
            messageApi.pinMessage(courseId = courseId, messageId = messageId)
        }.map { it.toDomain() }
    }

    override suspend fun deleteMessage(courseId: Long, messageId: Long): AppResult<Unit> {
        return safeNetworkCall {
            messageApi.deleteMessage(courseId = courseId, messageId = messageId)
        }.map { }
    }
}
