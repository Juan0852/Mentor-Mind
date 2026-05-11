package com.mentormindapp.mentormind.ui.screens.profile.seeders

import com.mentormindapp.mentormind.ui.screens.profile.ProfileFriendUi
import com.mentormindapp.mentormind.ui.screens.profile.ProfilePostUi
import com.mentormindapp.mentormind.ui.screens.profile.ProfileUi
import com.mentormindapp.mentormind.ui.screens.profile.ProfileUiState
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileErrorType
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileMedal
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileProgrammingLanguage
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileRole

object ProfileSeeders {
    val teacherLoaded = ProfileUiState(
        profile = buildProfile(
            id = 1,
            username = "CuentaEjemplo",
            email = "cuentaejemplo@mentormind.com",
            imageUrl = null,
            description = "Profesor de Android y Spring. Me encanta ayudar a estudiantes a dominar la programación.",
            role = ProfileRole.TEACHER,
            points = 150,
            medal = ProfileMedal.PLATA,
            languages = listOf(
                ProfileProgrammingLanguage.JAVA,
                ProfileProgrammingLanguage.JAVASCRIPT,
                ProfileProgrammingLanguage.HTML,
                ProfileProgrammingLanguage.CSS
            ),
            posts = listOf(
                ProfilePostUi(
                    title = "Curso de APIs con Spring Security",
                    type = "COURSE_ANNOUNCEMENT",
                    category = null,
                    starsCount = 42
                ),
                ProfilePostUi(
                    title = "Mi primer flujo MVVM completo",
                    type = "COMMUNITY_POST",
                    category = "PROJECT",
                    starsCount = 18
                )
            ),
            friends = listOf(
                ProfileFriendUi(id = 1, username = "Ana García", role = ProfileRole.STUDENT),
                ProfileFriendUi(id = 2, username = "Carlos Dev", role = ProfileRole.TEACHER),
                ProfileFriendUi(id = 3, username = "Lucía Code", role = ProfileRole.STUDENT),
                ProfileFriendUi(id = 4, username = "Mateo API", role = ProfileRole.TEACHER)
            ),
            friendsCount = 24,
            starsReceived = 138,
            coursesPublished = 3,
            questionsCount = 6,
            projectsCount = 4
        )
    )

    val studentLoaded = ProfileUiState(
        profile = buildProfile(
            id = 2,
            username = "CuentaEjemplo",
            email = "cuentaejemplo@mentormind.com",
            imageUrl = null,
            description = "Estudiante aprendiendo Python y Java. En busca de mi primer proyecto.",
            role = ProfileRole.STUDENT,
            points = 80,
            medal = ProfileMedal.BRONCE,
            languages = listOf(
                ProfileProgrammingLanguage.PYTHON,
                ProfileProgrammingLanguage.JAVA,
                ProfileProgrammingLanguage.CSS
            ),
            posts = emptyList(),
            friends = listOf(
                ProfileFriendUi(id = 5, username = "Sara Front", role = ProfileRole.STUDENT),
                ProfileFriendUi(id = 6, username = "Diego Data", role = ProfileRole.STUDENT),
                ProfileFriendUi(id = 7, username = "Nora UX", role = ProfileRole.TEACHER)
            ),
            friendsCount = 11,
            starsReceived = 21,
            coursesPublished = 0,
            questionsCount = 8,
            projectsCount = 2
        )
    )

    val withoutLanguages = teacherLoaded.copy(
        profile = teacherLoaded.profile?.copy(languages = emptyList())
    )
    val friendsDialogVisible = teacherLoaded.copy(isFriendsDialogVisible = true)

    val loading = ProfileUiState(isLoading = true)
    val forbidden = ProfileUiState(errorType = ProfileErrorType.Forbidden)
    val unauthorized = ProfileUiState(errorType = ProfileErrorType.Unauthorized)
    val deactivated = ProfileUiState(
        profile = teacherLoaded.profile?.copy(isActive = false)
    )
}

private fun buildProfile(
    id: Long,
    username: String,
    email: String,
    imageUrl: String?,
    description: String? = null,
    role: ProfileRole,
    points: Int,
    medal: ProfileMedal,
    languages: List<ProfileProgrammingLanguage>,
    posts: List<ProfilePostUi>,
    friends: List<ProfileFriendUi>,
    friendsCount: Int,
    starsReceived: Int,
    coursesPublished: Int,
    questionsCount: Int,
    projectsCount: Int,
    isActive: Boolean = true
): ProfileUi {
    val nextMedal = medal.nextMedal()
    val pointsToNextMedal = nextMedal
        ?.let { next -> (next.requiredPoints - points).coerceAtLeast(0) }
        ?: 0

    val currentMedalPoints = medal.requiredPoints
    val nextMedalPoints = nextMedal?.requiredPoints ?: points
    val progressPercentage = if (nextMedal == null) {
        100
    } else {
        (((points - currentMedalPoints).toFloat() /
            (nextMedalPoints - currentMedalPoints).toFloat()) * 100)
            .toInt()
            .coerceIn(0, 100)
    }

    return ProfileUi(
        id = id,
        username = username,
        email = email,
        imageUrl = imageUrl,
        description = description,
        role = role,
        points = points,
        medal = medal,
        nextMedal = nextMedal,
        pointsToNextMedal = pointsToNextMedal,
        progressPercentage = progressPercentage,
        languages = languages,
        posts = posts,
        friends = friends,
        friendsCount = friendsCount,
        starsReceived = starsReceived,
        coursesPublished = coursesPublished,
        questionsCount = questionsCount,
        projectsCount = projectsCount,
        isActive = isActive
    )
}
