package com.mentormindapp.mentormind.data.mapper.ui

import com.mentormindapp.mentormind.domain.model.PostCategory
import com.mentormindapp.mentormind.domain.model.PostType
import com.mentormindapp.mentormind.domain.model.Profile
import com.mentormindapp.mentormind.domain.model.ProfileMedal
import com.mentormindapp.mentormind.domain.model.ProfilePostSummary
import com.mentormindapp.mentormind.domain.model.User
import com.mentormindapp.mentormind.domain.model.UserRole
import com.mentormindapp.mentormind.ui.screens.profile.ProfileFriendUi
import com.mentormindapp.mentormind.ui.screens.profile.ProfilePostUi
import com.mentormindapp.mentormind.ui.screens.profile.ProfileUi
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileProgrammingLanguage
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileRole
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileMedal as UiProfileMedal

fun Profile.toProfileUi(): ProfileUi {
    return ProfileUi(
        id = user.id,
        username = user.username,
        email = user.email.orEmpty(),
        imageUrl = user.imageUrl,
        description = user.description,
        role = user.role.toProfileRole(),
        points = points,
        medal = medal.toUiProfileMedal(),
        nextMedal = nextMedal?.toUiProfileMedal(),
        pointsToNextMedal = pointsToNextMedal,
        progressPercentage = progressPercentage,
        languages = programmingLanguages.mapNotNull { it.toProfileProgrammingLanguage() },
        posts = posts.map { it.toProfilePostUi() },
        friends = friends.map { it.toProfileFriendUi() },
        friendsCount = friendsCount,
        starsReceived = starsReceived,
        coursesPublished = coursesPublished,
        questionsCount = questionsCount,
        projectsCount = projectsCount,
        isOwnProfile = isOwnProfile,
        isActive = user.isActive
    )
}

fun User.toProfileFriendUi(): ProfileFriendUi {
    return ProfileFriendUi(
        id = id,
        username = username,
        role = role.toProfileRole()
    )
}

fun ProfilePostSummary.toProfilePostUi(): ProfilePostUi {
    return ProfilePostUi(
        title = title,
        type = type.toUiLabel(),
        category = category?.toProfileCategoryLabel(),
        starsCount = starsCount
    )
}

fun UserRole.toProfileRole(): ProfileRole {
    return when (this) {
        UserRole.TEACHER -> ProfileRole.TEACHER
        UserRole.STUDENT -> ProfileRole.STUDENT
    }
}

fun ProfileMedal.toUiProfileMedal(): UiProfileMedal {
    return when (this) {
        ProfileMedal.BRONZE -> UiProfileMedal.BRONCE
        ProfileMedal.SILVER -> UiProfileMedal.PLATA
        ProfileMedal.GOLD -> UiProfileMedal.ORO
        ProfileMedal.PLATINUM -> UiProfileMedal.PLATINO
        ProfileMedal.EMERALD -> UiProfileMedal.ESMERALDA
        ProfileMedal.RUBY -> UiProfileMedal.RUBI
        ProfileMedal.DIAMOND -> UiProfileMedal.DIAMANTE
    }
}

private fun String.toProfileProgrammingLanguage(): ProfileProgrammingLanguage? {
    return ProfileProgrammingLanguage.entries.firstOrNull { language ->
        language.apiValue.equals(this, ignoreCase = true)
    }
}

private fun PostType.toUiLabel(): String {
    return when (this) {
        PostType.COMMUNITY_POST -> "Comunidad"
        PostType.COURSE_ANNOUNCEMENT -> "Curso"
    }
}

private fun PostCategory.toProfileCategoryLabel(): String {
    return when (this) {
        PostCategory.GENERAL -> "General"
        PostCategory.ACHIEVEMENT -> "Logro"
        PostCategory.QUESTION -> "Pregunta"
        PostCategory.PROJECT -> "Proyecto"
        PostCategory.RESOURCE -> "Recurso"
    }
}
