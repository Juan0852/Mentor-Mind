package com.mentormindapp.mentormind.data.remote.api

import com.mentormindapp.mentormind.data.remote.dto.common.ApiMessageResponseDto
import com.mentormindapp.mentormind.data.remote.dto.common.PageDto
import com.mentormindapp.mentormind.data.remote.dto.message.MessageResponseDto
import com.mentormindapp.mentormind.data.remote.dto.message.SendMessageRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface MessageApi {

    @GET("courses/{courseId}/messages")
    suspend fun getCourseMessages(
        @Path("courseId") courseId: Long,
        @Query("page") page: Int? = null,
        @Query("size") size: Int? = null
    ): Response<PageDto<MessageResponseDto>>

    @GET("courses/{courseId}/messages/pinned")
    suspend fun getPinnedMessages(
        @Path("courseId") courseId: Long
    ): Response<List<MessageResponseDto>>

    @POST("courses/{courseId}/messages")
    suspend fun sendMessage(
        @Path("courseId") courseId: Long,
        @Body request: SendMessageRequestDto
    ): Response<MessageResponseDto>

    @PATCH("courses/{courseId}/messages/{messageId}/pin")
    suspend fun pinMessage(
        @Path("courseId") courseId: Long,
        @Path("messageId") messageId: Long
    ): Response<MessageResponseDto>

    @DELETE("courses/{courseId}/messages/{messageId}")
    suspend fun deleteMessage(
        @Path("courseId") courseId: Long,
        @Path("messageId") messageId: Long
    ): Response<ApiMessageResponseDto>
}
