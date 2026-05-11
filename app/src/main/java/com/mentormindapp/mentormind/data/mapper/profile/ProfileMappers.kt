package com.mentormindapp.mentormind.data.mapper.profile

import com.mentormindapp.mentormind.data.mapper.common.toUserRole
import com.mentormindapp.mentormind.data.mapper.post.toPostCategory
import com.mentormindapp.mentormind.data.mapper.post.toPostType
import com.mentormindapp.mentormind.data.remote.dto.profile.FriendResponseDto
import com.mentormindapp.mentormind.data.remote.dto.profile.ProfilePostSummaryResponseDto
import com.mentormindapp.mentormind.data.remote.dto.profile.ProfileResponseDto
import com.mentormindapp.mentormind.domain.model.Profile
import com.mentormindapp.mentormind.domain.model.ProfileMedal
import com.mentormindapp.mentormind.domain.model.ProfilePostSummary
import com.mentormindapp.mentormind.domain.model.User
import com.mentormindapp.mentormind.domain.model.UserRole

fun ProfileResponseDto.toDomain(isOwnProfile: Boolean = false): Profile {
    return Profile(
        user = User(
            id = id,
            username = username,
            email = email,
            imageUrl = imageUrl,
            description = description,
            role = role.toUserRole(),
            isActive = true
        ),
        points = points,
        medal = medal.toProfileMedal(),
        nextMedal = resolveNextMedal(medal.toProfileMedal()),
        pointsToNextMedal = nextRankPoints ?: 0,
        progressPercentage = progressToNextRank?.toInt() ?: 0,
        programmingLanguages = programmingLanguages,
        posts = emptyList(),
        friends = emptyList(),
        friendsCount = friendsCount,
        mutualFriendsCount = mutualFriendsCount,
        starsReceived = starsReceived,
        coursesPublished = coursesPublished,
        questionsCount = questionsCount,
        projectsCount = projectsCount,
        isOwnProfile = isOwnProfile
    )
}

private fun resolveNextMedal(current: ProfileMedal): ProfileMedal? {
    return when (current) {
        ProfileMedal.BRONZE -> ProfileMedal.SILVER
        ProfileMedal.SILVER -> ProfileMedal.GOLD
        ProfileMedal.GOLD -> ProfileMedal.PLATINUM
        ProfileMedal.PLATINUM -> ProfileMedal.EMERALD
        ProfileMedal.EMERALD -> ProfileMedal.RUBY
        ProfileMedal.RUBY -> ProfileMedal.DIAMOND
        ProfileMedal.DIAMOND -> null
    }
}

fun FriendResponseDto.toDomain(): User {
    return User(
        id = id,
        username = username,
        email = null,
        imageUrl = imageUrl,
        description = null,
        role = role.toUserRole(),
        isActive = true
    )
}

fun ProfilePostSummaryResponseDto.toDomain(): ProfilePostSummary {
    return ProfilePostSummary(
        id = id,
        title = title,
        type = postType.toPostType(),
        category = category.toPostCategory(),
        starsCount = starsCount
    )
}

fun String?.toProfileMedal(): ProfileMedal {
    return when (this?.uppercase()) {
        "SILVER", "PLATA" -> ProfileMedal.SILVER
        "GOLD", "ORO" -> ProfileMedal.GOLD
        "PLATINUM", "PLATINO" -> ProfileMedal.PLATINUM
        "EMERALD", "ESMERALDA" -> ProfileMedal.EMERALD
        "RUBY", "RUBI", "RUBÍ" -> ProfileMedal.RUBY
        "DIAMOND", "DIAMANTE" -> ProfileMedal.DIAMOND
        else -> ProfileMedal.BRONZE
    }
}
