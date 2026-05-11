package com.mentormindapp.mentormind.domain.model

data class Profile(
    val user: User,
    val points: Int,
    val medal: ProfileMedal,
    val nextMedal: ProfileMedal?,
    val pointsToNextMedal: Int,
    val progressPercentage: Int,
    val programmingLanguages: List<String>,
    val posts: List<ProfilePostSummary>,
    val friends: List<User>,
    val friendsCount: Int,
    val mutualFriendsCount: Int? = null,
    val starsReceived: Int,
    val coursesPublished: Int,
    val questionsCount: Int,
    val projectsCount: Int,
    val isOwnProfile: Boolean
)

data class ProfilePostSummary(
    val id: Long,
    val title: String,
    val type: PostType,
    val category: PostCategory?,
    val starsCount: Int
)
