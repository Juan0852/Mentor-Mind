package com.mentormindapp.mentormind.data.mapper.profile

import com.mentormindapp.mentormind.data.mapper.common.toDomain
import com.mentormindapp.mentormind.data.mapper.post.toPostCategory
import com.mentormindapp.mentormind.data.mapper.post.toPostType
import com.mentormindapp.mentormind.data.remote.dto.profile.FriendResponseDto
import com.mentormindapp.mentormind.data.remote.dto.profile.ProfilePostSummaryResponseDto
import com.mentormindapp.mentormind.data.remote.dto.profile.ProfileResponseDto
import com.mentormindapp.mentormind.domain.model.Profile
import com.mentormindapp.mentormind.domain.model.ProfileMedal
import com.mentormindapp.mentormind.domain.model.ProfilePostSummary
import com.mentormindapp.mentormind.domain.model.User

fun ProfileResponseDto.toDomain(): Profile {
    return Profile(
        user = user.toDomain(),
        points = points,
        medal = medal.toProfileMedal(),
        nextMedal = nextMedal?.toProfileMedal(),
        pointsToNextMedal = pointsToNextMedal,
        progressPercentage = progressPercentage,
        programmingLanguages = programmingLanguages,
        posts = posts.map { it.toDomain() },
        friends = friends.map { it.toDomain() },
        friendsCount = friendsCount,
        mutualFriendsCount = mutualFriendsCount,
        starsReceived = starsReceived,
        coursesPublished = coursesPublished,
        questionsCount = questionsCount,
        projectsCount = projectsCount,
        isOwnProfile = isOwnProfile
    )
}

fun FriendResponseDto.toDomain(): User {
    return user.toDomain()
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
