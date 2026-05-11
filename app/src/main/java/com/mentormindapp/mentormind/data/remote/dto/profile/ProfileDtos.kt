package com.mentormindapp.mentormind.data.remote.dto.profile

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProfileResponseDto(
    val id: Long,
    val username: String,
    val email: String? = null,
    @SerialName("profileImageUrl")
    val imageUrl: String? = null,
    val description: String? = null,
    @SerialName("puntuation")
    val points: Int = 0,
    @SerialName("rol")
    val role: String,
    val medal: String,
    @SerialName("nextRankPoints")
    val nextRankPoints: Int? = null,
    @SerialName("progressToNextRank")
    val progressToNextRank: Double? = null,
    val programmingLanguages: List<String> = emptyList(),
    @SerialName("postsCount")
    val postsCount: Int = 0,
    val starsReceived: Int = 0,
    val coursesPublished: Int = 0,
    val questionsCount: Int = 0,
    val projectsCount: Int = 0,
    val friendsCount: Int = 0,
    val mutualFriendsCount: Int? = null
)

@Serializable
data class UpdateProfileRequestDto(
    val username: String? = null,
    @SerialName("profileImageUrl")
    val imageUrl: String? = null,
    val description: String? = null,
    val programmingLanguages: List<String>? = null
)

@Serializable
data class ProfilePostSummaryResponseDto(
    val id: Long,
    val title: String,
    val postType: String,
    val category: String? = null,
    val starsCount: Int = 0
)

@Serializable
data class FriendResponseDto(
    val id: Long,
    val username: String,
    @SerialName("profileImageUrl")
    val imageUrl: String? = null,
    val medal: String? = null,
    @SerialName("rol")
    val role: String
)

@Serializable
data class FriendshipRequestDto(
    val targetUserId: Long
)

@Serializable
data class UserPostsResponseDto(
    val posts: List<ProfilePostSummaryResponseDto>
)
