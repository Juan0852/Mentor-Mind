package com.mentormindapp.mentormind.data.remote.dto.post

import com.mentormindapp.mentormind.data.remote.dto.common.UserSummaryResponseDto
import com.mentormindapp.mentormind.data.remote.dto.course.CourseResponseDto
import kotlinx.serialization.Serializable

@Serializable
data class CreatePostRequestDto(
    val title: String? = null,
    val body: String,
    val imageUrl: String? = null,
    val postType: String = COMMUNITY_POST,
    val category: String? = null
)

@Serializable
data class UpdatePostRequestDto(
    val title: String? = null,
    val body: String? = null,
    val imageUrl: String? = null,
    val category: String? = null
)

@Serializable
data class PostResponseDto(
    val id: Long,
    val author: UserSummaryResponseDto,
    val postType: String,
    val category: String? = null,
    val title: String? = null,
    val body: String,
    val imageUrl: String? = null,
    val course: CourseResponseDto? = null,
    val commentsCount: Int = 0,
    val starsCount: Int = 0,
    val isStarredByMe: Boolean = false,
    val createdAt: String,
    val comments: List<PostCommentResponseDto> = emptyList()
)

@Serializable
data class PostSummaryResponseDto(
    val id: Long,
    val author: UserSummaryResponseDto,
    val postType: String,
    val category: String? = null,
    val title: String? = null,
    val body: String,
    val imageUrl: String? = null,
    val commentsCount: Int = 0,
    val starsCount: Int = 0,
    val isStarredByMe: Boolean = false,
    val createdAt: String
)

@Serializable
data class PostCommentRequestDto(
    val body: String
)

@Serializable
data class PostCommentResponseDto(
    val id: Long,
    val author: UserSummaryResponseDto,
    val body: String,
    val createdAt: String
)

private const val COMMUNITY_POST = "COMMUNITY_POST"
