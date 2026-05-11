package com.mentormindapp.mentormind.ui.screens.profile

import com.mentormindapp.mentormind.ui.components.imageCrop.ImageCropUiModel
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileErrorType
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileMedal
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileProgrammingLanguage
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileRole

data class ProfileUiState(
    val isLoading: Boolean = false,
    val profile: ProfileUi? = null,
    val errorType: ProfileErrorType? = null,
    val isFriendsDialogVisible: Boolean = false,
    val isEditProfileDialogVisible: Boolean = false,
    val editUsername: String = "",
    val editProfileImageUrl: String = "",
    val editUsernameError: String? = null,
    val originalEditUsername: String = "",
    val originalEditProfileImageUrl: String = "",
    val editProfileImageCrop: ImageCropUiModel = ImageCropUiModel.Default,
    val originalEditProfileImageCrop: ImageCropUiModel = ImageCropUiModel.Default,
    val selectedFriendId: Long? = null,
    val selectedPublicProfile: ProfileUi? = null,
    val isPublicProfileLoading: Boolean = false,
    val publicProfileError: String? = null
)

data class ProfileUi(
    val id: Long,
    val username: String,
    val email: String,
    val imageUrl: String?,
    val description: String? = null,
    val role: ProfileRole,
    val points: Int,
    val medal: ProfileMedal,
    val nextMedal: ProfileMedal?,
    val pointsToNextMedal: Int,
    val progressPercentage: Int,
    val languages: List<ProfileProgrammingLanguage>,
    val posts: List<ProfilePostUi>,
    val friends: List<ProfileFriendUi>,
    val friendsCount: Int,
    val starsReceived: Int,
    val coursesPublished: Int,
    val questionsCount: Int,
    val projectsCount: Int,
    val isOwnProfile: Boolean = true,
    val isActive: Boolean = true
) {
    val initials: String
        get() = username
            .split(" ")
            .filter { part -> part.isNotBlank() }
            .take(2)
            .joinToString(separator = "") { part -> part.first().uppercase() }
            .ifBlank { "?" }
}

data class ProfilePostUi(
    val title: String,
    val type: String,
    val category: String?,
    val starsCount: Int
)

data class ProfileFriendUi(
    val id: Long,
    val username: String,
    val role: ProfileRole
) {
    val initials: String
        get() = username
            .split(" ")
            .filter { part -> part.isNotBlank() }
            .take(2)
            .joinToString(separator = "") { part -> part.first().uppercase() }
            .ifBlank { "?" }
}
