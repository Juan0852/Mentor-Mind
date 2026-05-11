package com.mentormindapp.mentormind.data.remote.dto.profile

import com.mentormindapp.mentormind.data.remote.dto.common.UserSummaryResponseDto
import kotlinx.serialization.Serializable

@Serializable
data class ProfileResponseDto(
    val user: UserSummaryResponseDto,
    val points: Int = 0,
    val medal: String,
    val nextMedal: String? = null,
    val pointsToNextMedal: Int = 0,
    val progressPercentage: Int = 0,
    val programmingLanguages: List<String> = emptyList(),
    val posts: List<ProfilePostSummaryResponseDto> = emptyList(),
    val friends: List<UserSummaryResponseDto> = emptyList(),
    val friendsCount: Int = 0,
    val mutualFriendsCount: Int? = null,
    val starsReceived: Int = 0,
    val coursesPublished: Int = 0,
    val questionsCount: Int = 0,
    val projectsCount: Int = 0,
    val isOwnProfile: Boolean = false
)

@Serializable
data class PublicProfileResponseDto(
    val profile: ProfileResponseDto
)

@Serializable
data class UpdateProfileRequestDto(
    val username: String? = null,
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
    val user: UserSummaryResponseDto,
    val mutualFriendsCount: Int? = null
)

@Serializable
data class FriendshipRequestDto(
    val targetUserId: Long
)

@Serializable
data class UserPostsResponseDto(
    val posts: List<ProfilePostSummaryResponseDto>
)
