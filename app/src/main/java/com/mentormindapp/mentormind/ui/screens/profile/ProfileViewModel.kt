package com.mentormindapp.mentormind.ui.screens.profile

import androidx.lifecycle.ViewModel
import com.mentormindapp.mentormind.ui.components.imageCrop.ImageCropUiModel
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileErrorType
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileMedal
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileProgrammingLanguage
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileRole
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        ProfileUiState(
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
                    ProfileProgrammingLanguage.HTML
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
    )
    val uiState = _uiState.asStateFlow()

    fun showLoadingState() {
        _uiState.update { state ->
            state.copy(isLoading = true, errorType = null)
        }
    }

    fun showError(errorType: ProfileErrorType) {
        _uiState.update {
            ProfileUiState(
                isLoading = false,
                profile = null,
                errorType = errorType
            )
        }
    }

    fun onErrorHandled() {
        _uiState.update { state ->
            state.copy(errorType = null)
        }
    }

    fun onShowAllFriendsClicked() {
        _uiState.update { state ->
            state.copy(isFriendsDialogVisible = true)
        }
    }

    fun onFriendsDialogDismissed() {
        _uiState.update { state ->
            state.copy(isFriendsDialogVisible = false)
        }
    }

    fun onFriendClick(friendId: Long) {
        _uiState.update { state ->
            state.copy(
                selectedFriendId = friendId,
                isFriendsDialogVisible = false
            )
        }
    }

    fun onPublicProfileDismissed() {
        _uiState.update { state ->
            state.copy(selectedFriendId = null)
        }
    }

    fun onEditProfileClicked() {
        _uiState.update { state ->
            val profile = state.profile ?: return@update state
            state.copy(
                isEditProfileDialogVisible = true,
                editUsername = profile.username,
                editProfileImageUrl = profile.imageUrl.orEmpty(),
                editUsernameError = null,
                originalEditUsername = profile.username,
                originalEditProfileImageUrl = profile.imageUrl.orEmpty(),
                editProfileImageCrop = ImageCropUiModel.Default,
                originalEditProfileImageCrop = ImageCropUiModel.Default
            )
        }
    }

    fun onEditProfileDialogDismissed() {
        _uiState.update { state ->
            state.copy(
                isEditProfileDialogVisible = false,
                editUsername = "",
                editProfileImageUrl = "",
                editUsernameError = null,
                originalEditUsername = "",
                originalEditProfileImageUrl = "",
                editProfileImageCrop = ImageCropUiModel.Default,
                originalEditProfileImageCrop = ImageCropUiModel.Default
            )
        }
    }

    fun onEditUsernameChanged(username: String) {
        _uiState.update { state ->
            state.copy(
                editUsername = username,
                editUsernameError = null
            )
        }
    }

    fun onEditProfileImageUrlChanged(profileImageUrl: String) {
        _uiState.update { state ->
            state.copy(editProfileImageUrl = profileImageUrl)
        }
    }

    fun onEditProfileImageClicked() {
        _uiState.update { state ->
            state.copy(
                editProfileImageUrl = if (state.editProfileImageUrl.isBlank()) {
                    "local-profile-image://selected"
                } else {
                    ""
                },
                editProfileImageCrop = ImageCropUiModel.Default
            )
        }
    }

    fun onEditProfileImageSelected(profileImageUri: String) {
        _uiState.update { state ->
            state.copy(
                editProfileImageUrl = profileImageUri,
                editProfileImageCrop = ImageCropUiModel.Default
            )
        }
    }

    fun onEditProfileImageCropChanged(imageCrop: ImageCropUiModel) {
        _uiState.update { state ->
            state.copy(editProfileImageCrop = imageCrop)
        }
    }

    fun onSaveProfileChanges() {
        _uiState.update { state ->
            val profile = state.profile ?: return@update state
            val normalizedUsername = state.editUsername.trim()

            if (normalizedUsername.equals("JuanitoActualizado", ignoreCase = true)) {
                return@update state.copy(
                    editUsernameError = "Este username ya está en uso"
                )
            }

            state.copy(
                profile = profile.copy(
                    username = normalizedUsername,
                    imageUrl = state.editProfileImageUrl.trim().ifBlank { null }
                ),
                isEditProfileDialogVisible = false,
                editUsername = "",
                editProfileImageUrl = "",
                editUsernameError = null,
                originalEditUsername = "",
                originalEditProfileImageUrl = "",
                editProfileImageCrop = ImageCropUiModel.Default,
                originalEditProfileImageCrop = ImageCropUiModel.Default
            )
        }
    }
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
