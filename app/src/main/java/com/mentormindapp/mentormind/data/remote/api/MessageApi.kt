package com.mentormindapp.mentormind.data.remote.api

import com.mentormindapp.mentormind.data.remote.dto.message.CourseRoomResponseDto
import com.mentormindapp.mentormind.data.remote.dto.message.DeleteMessageRequestDto
import com.mentormindapp.mentormind.data.remote.dto.message.MessageResponseDto
import com.mentormindapp.mentormind.data.remote.dto.message.PinMessageRequestDto
import com.mentormindapp.mentormind.data.remote.dto.message.SendMessageRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface MessageApi {

    @GET("courses/{courseId}/room")
    suspend fun getCourseRoom(
        @Path("courseId") courseId: Long
    ): Response<CourseRoomResponseDto>

    @POST("courses/{courseId}/messages")
    suspend fun sendMessage(
        @Path("courseId") courseId: Long,
        @Body request: SendMessageRequestDto
    ): Response<MessageResponseDto>

    @PATCH("courses/{courseId}/messages/{messageId}/pin")
    suspend fun pinMessage(
        @Path("courseId") courseId: Long,
        @Path("messageId") messageId: Long,
        @Body request: PinMessageRequestDto
    ): Response<MessageResponseDto>

    @DELETE("courses/{courseId}/messages/{messageId}")
    suspend fun deleteMessage(
        @Path("courseId") courseId: Long,
        @Path("messageId") messageId: Long,
        @Body request: DeleteMessageRequestDto
    ): Response<Unit>
}
