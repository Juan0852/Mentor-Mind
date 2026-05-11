package com.mentormindapp.mentormind.data.repository

import com.mentormindapp.mentormind.data.mapper.message.toDomain
import com.mentormindapp.mentormind.data.remote.api.MessageApi
import com.mentormindapp.mentormind.data.remote.dto.message.DeleteMessageRequestDto
import com.mentormindapp.mentormind.data.remote.dto.message.PinMessageRequestDto
import com.mentormindapp.mentormind.data.remote.dto.message.SendMessageRequestDto
import com.mentormindapp.mentormind.data.remote.safeEmptyNetworkCall
import com.mentormindapp.mentormind.data.remote.safeNetworkCall
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.CourseRoom
import com.mentormindapp.mentormind.domain.model.Message
import com.mentormindapp.mentormind.domain.model.map
import com.mentormindapp.mentormind.domain.repository.MessageDeleteScope
import com.mentormindapp.mentormind.domain.repository.MessageRepository

class RemoteMessageRepository(
    private val messageApi: MessageApi
) : MessageRepository {

    override suspend fun getCourseRoom(courseId: Long): AppResult<CourseRoom> {
        return safeNetworkCall { messageApi.getCourseRoom(courseId) }.map { it.toDomain() }
    }

    override suspend fun sendMessage(courseId: Long, body: String): AppResult<Message> {
        return safeNetworkCall {
            messageApi.sendMessage(courseId, SendMessageRequestDto(body = body))
        }.map { it.toDomain() }
    }

    override suspend fun pinMessage(courseId: Long, messageId: Long, isPinned: Boolean): AppResult<Message> {
        return safeNetworkCall {
            messageApi.pinMessage(
                courseId = courseId,
                messageId = messageId,
                request = PinMessageRequestDto(isPinned = isPinned)
            )
        }.map { it.toDomain() }
    }

    override suspend fun deleteMessage(
        courseId: Long,
        messageId: Long,
        scope: MessageDeleteScope
    ): AppResult<Unit> {
        return safeEmptyNetworkCall {
            messageApi.deleteMessage(
                courseId = courseId,
                messageId = messageId,
                request = DeleteMessageRequestDto(scope = scope.remoteValue)
            )
        }
    }
}
