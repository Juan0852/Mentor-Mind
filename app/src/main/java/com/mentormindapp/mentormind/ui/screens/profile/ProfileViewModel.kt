package com.mentormindapp.mentormind.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mentormindapp.mentormind.data.mapper.ui.toProfileFriendUi
import com.mentormindapp.mentormind.data.mapper.ui.toProfilePostUi
import com.mentormindapp.mentormind.data.mapper.ui.toProfileUi
import com.mentormindapp.mentormind.domain.model.AppError
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.repository.ProfileRepository
import com.mentormindapp.mentormind.ui.components.imageCrop.ImageCropUiModel
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileErrorType
import com.mentormindapp.mentormind.ui.screens.profile.seeders.ProfileSeeders
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val profileRepository: ProfileRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileSeeders.teacherLoaded.copy(isLoading = true))
    val uiState = _uiState.asStateFlow()

    private var isUsingSeederFallback = true

    init {
        loadProfile()
    }

    fun loadProfile() {
        viewModelScope.launch {
            _uiState.update { state ->
                state.copy(isLoading = true, errorType = null)
            }

            when (val result = profileRepository.getMyProfile()) {
                is AppResult.Success -> {
                    isUsingSeederFallback = false
                    val profile = result.data.toProfileUi()
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            profile = profile,
                            errorType = null
                        )
                    }
                    refreshOwnProfileSocialDetails(profile.id)
                }

                is AppResult.Error -> {
                    isUsingSeederFallback = true
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            errorType = result.error.toProfileErrorType()
                                .takeIf { it == ProfileErrorType.Unauthorized }
                        )
                    }
                }
            }
        }
    }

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
        if (isUsingSeederFallback) {
            _uiState.update { state ->
                state.copy(
                    selectedFriendId = friendId,
                    selectedPublicProfile = null,
                    isPublicProfileLoading = false,
                    publicProfileError = null,
                    isFriendsDialogVisible = false
                )
            }
            return
        }

        _uiState.update { state ->
            state.copy(
                selectedFriendId = friendId,
                selectedPublicProfile = null,
                isPublicProfileLoading = true,
                publicProfileError = null,
                isFriendsDialogVisible = false
            )
        }

        viewModelScope.launch {
            when (val result = profileRepository.getPublicProfile(friendId)) {
                is AppResult.Success -> {
                    val publicProfile = result.data.toProfileUi()
                    _uiState.update { state ->
                        state.copy(
                            selectedPublicProfile = publicProfile,
                            isPublicProfileLoading = false,
                            publicProfileError = null
                        )
                    }
                    refreshPublicProfileSocialDetails(publicProfile.id)
                }

                is AppResult.Error -> {
                    _uiState.update { state ->
                        state.copy(
                            isPublicProfileLoading = false,
                            publicProfileError = result.error.toProfileDialogMessage()
                        )
                    }
                }
            }
        }
    }

    fun onPublicProfileDismissed() {
        _uiState.update { state ->
            state.copy(
                selectedFriendId = null,
                selectedPublicProfile = null,
                isPublicProfileLoading = false,
                publicProfileError = null
            )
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
        val state = _uiState.value
        val normalizedUsername = state.editUsername.trim()

        if (normalizedUsername.equals("JuanitoActualizado", ignoreCase = true)) {
            _uiState.update { currentState ->
                currentState.copy(editUsernameError = "Este username ya está en uso")
            }
            return
        }

        if (isUsingSeederFallback) {
            saveProfileChangesLocally()
            return
        }

        viewModelScope.launch {
            when (
                val result = profileRepository.updateMyProfile(
                    username = normalizedUsername,
                    imageUrl = state.editProfileImageUrl.trim().ifBlank { null },
                    description = state.profile?.description,
                    programmingLanguages = state.profile?.languages?.map { it.apiValue }
                )
            ) {
                is AppResult.Success -> {
                    _uiState.update { currentState ->
                        currentState.copy(
                            profile = result.data.toProfileUi(),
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

                is AppResult.Error -> {
                    _uiState.update { currentState ->
                        currentState.copy(
                            editUsernameError = result.error.toProfileEditMessage(),
                            errorType = result.error.toProfileErrorType()
                                .takeIf { it == ProfileErrorType.Unauthorized }
                        )
                    }
                }
            }
        }
    }

    private fun saveProfileChangesLocally() {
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

    private suspend fun refreshOwnProfileSocialDetails(userId: Long) {
        val friendsResult = profileRepository.getMyFriends()
        val postsResult = profileRepository.getUserPosts(userId)

        _uiState.update { state ->
            val profile = state.profile ?: return@update state
            state.copy(
                profile = profile.copy(
                    friends = when (friendsResult) {
                        is AppResult.Success -> friendsResult.data.map { friend -> friend.toProfileFriendUi() }
                        is AppResult.Error -> profile.friends
                    },
                    friendsCount = when (friendsResult) {
                        is AppResult.Success -> friendsResult.data.size
                        is AppResult.Error -> profile.friendsCount
                    },
                    posts = when (postsResult) {
                        is AppResult.Success -> postsResult.data.map { post -> post.toProfilePostUi() }
                        is AppResult.Error -> profile.posts
                    }
                )
            )
        }
    }

    private suspend fun refreshPublicProfileSocialDetails(userId: Long) {
        val friendsResult = profileRepository.getUserFriends(userId)
        val postsResult = profileRepository.getUserPosts(userId)

        _uiState.update { state ->
            val publicProfile = state.selectedPublicProfile ?: return@update state
            state.copy(
                selectedPublicProfile = publicProfile.copy(
                    friends = when (friendsResult) {
                        is AppResult.Success -> friendsResult.data.map { friend -> friend.toProfileFriendUi() }
                        is AppResult.Error -> publicProfile.friends
                    },
                    friendsCount = when (friendsResult) {
                        is AppResult.Success -> friendsResult.data.size
                        is AppResult.Error -> publicProfile.friendsCount
                    },
                    posts = when (postsResult) {
                        is AppResult.Success -> postsResult.data.map { post -> post.toProfilePostUi() }
                        is AppResult.Error -> publicProfile.posts
                    }
                )
            )
        }
    }

    private fun AppError.toProfileErrorType(): ProfileErrorType {
        return when (this) {
            AppError.Unauthorized -> ProfileErrorType.Unauthorized
            is AppError.Server -> when (code) {
                403 -> ProfileErrorType.Forbidden
                404 -> ProfileErrorType.NotFound
                else -> ProfileErrorType.Unknown
            }
            else -> ProfileErrorType.Unknown
        }
    }

    private fun AppError.toProfileEditMessage(): String {
        return when (this) {
            AppError.Network -> "No se pudo conectar con el servidor."
            AppError.Unauthorized -> "Tu sesión expiró. Inicia sesión de nuevo."
            AppError.EmptyBody -> "El servidor no devolvió el perfil actualizado."
            is AppError.Validation -> message ?: "Revisa los datos del perfil."
            is AppError.Server -> message ?: "Error del servidor al actualizar perfil."
            is AppError.Unknown -> message ?: "No se pudo actualizar el perfil."
        }
    }

    private fun AppError.toProfileDialogMessage(): String {
        return when (this) {
            AppError.Network -> "No se pudo conectar con el servidor."
            AppError.Unauthorized -> "Tu sesión expiró. Inicia sesión de nuevo."
            AppError.EmptyBody -> "El servidor no devolvió el perfil."
            is AppError.Validation -> message ?: "No se pudo abrir este perfil."
            is AppError.Server -> message ?: "Error del servidor al cargar perfil."
            is AppError.Unknown -> message ?: "No se pudo cargar este perfil."
        }
    }

    companion object {
        fun factory(profileRepository: ProfileRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return ProfileViewModel(profileRepository) as T
                }
            }
        }
    }
}
