package com.mentormindapp.mentormind.ui.screens.profile

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileErrorType

@Composable
fun ProfileRoute(
    userId: String? = null,
    onCartClick: () -> Unit = {},
    onCoursesClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCreatePostClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onEditProfileClick: () -> Unit = {},
    onPublicProfileClick: (String) -> Unit = {},
    onUnauthorized: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {
    val viewModel: ProfileViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()
    val isOwnProfile = userId == null

    LaunchedEffect(uiState.errorType) {
        if (uiState.errorType == ProfileErrorType.Unauthorized) {
            onUnauthorized()
            viewModel.onErrorHandled()
        }
    }

    ProfileScreen(
        uiState = uiState.copy(
            profile = uiState.profile?.copy(isOwnProfile = isOwnProfile)
        ),
        onCartClick = onCartClick,
        onCoursesClick = onCoursesClick,
        onHomeClick = onHomeClick,
        onCreatePostClick = onCreatePostClick,
        onNotificationsClick = onNotificationsClick,
        onProfileClick = onProfileClick,
        onEditProfileClick = {
            viewModel.onEditProfileClicked()
            onEditProfileClick()
        },
        onViewAllFriendsClick = viewModel::onShowAllFriendsClicked,
        onDismissFriendsDialog = viewModel::onFriendsDialogDismissed,
        onFriendClick = { friendId -> onPublicProfileClick(friendId.toString()) },
        onDismissEditProfileDialog = viewModel::onEditProfileDialogDismissed,
        onEditUsernameChanged = viewModel::onEditUsernameChanged,
        onEditProfileImageClick = viewModel::onEditProfileImageClicked,
        onEditProfileImageSelected = viewModel::onEditProfileImageSelected,
        onEditProfileImageCropChanged = viewModel::onEditProfileImageCropChanged,
        onSaveProfileChanges = viewModel::onSaveProfileChanges,
        onLogoutClick = onLogoutClick.takeIf { isOwnProfile } ?: { }
    )
}
