package com.mentormindapp.mentormind.data.remote.dto.post

import com.mentormindapp.mentormind.data.remote.dto.common.UserSummaryResponseDto
import com.mentormindapp.mentormind.data.remote.dto.course.CourseResponseDto
import com.mentormindapp.mentormind.data.remote.dto.course.CourseSummaryResponseDto

@Serializable
data class PostResponseDto(
    val id: Long,
    val author: UserSummaryResponseDto,
    @SerialName("postType")
    val postType: String,
    val category: String? = null,
    val title: String? = null,
    val description: String,
    @SerialName("imageUrl")
    val imageUrl: String? = null,
    val price: Double? = null,
    val course: CourseResponseDto? = null,
    @SerialName("commentCount")
    val commentsCount: Int = 0,
    @SerialName("starCount")
    val starsCount: Int = 0,
    @SerialName("createdAt")
    val createdAt: String
)

@Serializable
data class PostSummaryResponseDto(
    val id: Long,
    val author: UserSummaryResponseDto,
    @SerialName("postType")
    val postType: String,
    val category: String? = null,
    val title: String? = null,
    val description: String,
    @SerialName("imageUrl")
    val imageUrl: String? = null,
    val price: Double? = null,
    val course: CourseSummaryResponseDto? = null,
    @SerialName("commentCount")
    val commentsCount: Int = 0,
    @SerialName("starCount")
    val starsCount: Int = 0,
    @SerialName("createdAt")
    val createdAt: String
)

@Serializable
data class UpdatePostRequestDto(
    val title: String? = null,
    val description: String? = null,
    @SerialName("imageUrl")
    val imageUrl: String? = null,
    val category: String? = null
)

@Serializable
data class PostResponseDto(
    val id: Long,
    val author: UserSummaryResponseDto,
    @SerialName("postType")
    val postType: String,
    val category: String? = null,
    val title: String? = null,
    val description: String,
    @SerialName("imageUrl")
    val imageUrl: String? = null,
    val price: Double? = null,
    val course: CourseSummaryDto? = null,
    @SerialName("commentCount")
    val commentsCount: Int = 0,
    @SerialName("starCount")
    val starsCount: Int = 0,
    @SerialName("createdAt")
    val createdAt: String
)

@Serializable
data class PostSummaryResponseDto(
    val id: Long,
    val author: UserSummaryResponseDto,
    @SerialName("postType")
    val postType: String,
    val category: String? = null,
    val title: String? = null,
    val description: String,
    @SerialName("imageUrl")
    val imageUrl: String? = null,
    val price: Double? = null,
    val course: CourseSummaryDto? = null,
    @SerialName("commentCount")
    val commentsCount: Int = 0,
    @SerialName("starCount")
    val starsCount: Int = 0,
    @SerialName("createdAt")
    val createdAt: String
)

@Serializable
data class CourseSummaryDto(
    val id: Long,
    val title: String,
    @SerialName("imageUrl")
    val imageUrl: String? = null,
    val price: Double? = null
)

@Serializable
data class PostCommentRequestDto(
    val content: String
)

@Serializable
data class PostCommentResponseDto(
    val id: Long,
    val postId: Long? = null,
    val author: UserSummaryResponseDto,
    val content: String,
    @SerialName("createdAt")
    val createdAt: String
)

@Serializable
data class CreatePostReportRequestDto(
    val reason: String,
    val details: String? = null
)

@Serializable
data class PostReportResponseDto(
    val id: Long,
    val postId: Long? = null,
    val reason: String,
    val details: String? = null,
    val reporter: UserSummaryResponseDto? = null,
    @SerialName("createdAt")
    val createdAt: String? = null
)

private const val COMMUNITY_POST = "COMMUNITY_POST"
