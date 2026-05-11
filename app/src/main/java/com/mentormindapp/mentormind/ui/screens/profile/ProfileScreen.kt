package com.mentormindapp.mentormind.ui.screens.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.bottomBar.BottomNavFourActionsPanel
import com.mentormindapp.mentormind.ui.components.bottomBar.CutoutButton
import com.mentormindapp.mentormind.ui.components.profile.ProfileEmptyStateCard
import com.mentormindapp.mentormind.ui.components.profile.ProfileEditDialog
import com.mentormindapp.mentormind.ui.components.profile.ProfileErrorStateCard
import com.mentormindapp.mentormind.ui.components.profile.ProfileFriendsDialog
import com.mentormindapp.mentormind.ui.components.profile.ProfileFriendsSection
import com.mentormindapp.mentormind.ui.components.profile.ProfileHeaderCard
import com.mentormindapp.mentormind.ui.components.profile.ProfileLanguagesCard
import com.mentormindapp.mentormind.ui.components.profile.ProfileLoadingSkeleton
import com.mentormindapp.mentormind.ui.components.profile.ProfileMedalProgressCard
import com.mentormindapp.mentormind.ui.components.profile.ProfilePostSummaryCard
import com.mentormindapp.mentormind.ui.components.profile.ProfilePublicDialog
import com.mentormindapp.mentormind.ui.components.profile.ProfileRoleHighlightsCard
import com.mentormindapp.mentormind.ui.components.profile.ProfileStatsCard
import com.mentormindapp.mentormind.ui.components.topBar.AppTopBar
import com.mentormindapp.mentormind.ui.components.imageCrop.ImageCropUiModel
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileErrorType
import com.mentormindapp.mentormind.ui.screens.profile.seeders.ProfileSeeders
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    onCartClick: () -> Unit = {},
    onCoursesClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCreatePostClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onEditProfileClick: () -> Unit = {},
    onViewAllFriendsClick: () -> Unit = {},
    onDismissFriendsDialog: () -> Unit = {},
    onFriendClick: (Long) -> Unit = {},
    onDismissPublicProfile: () -> Unit = {},
    onDismissEditProfileDialog: () -> Unit = {},
    onEditUsernameChanged: (String) -> Unit = {},
    onEditProfileImageClick: () -> Unit = {},
    onEditProfileImageSelected: (String) -> Unit = {},
    onEditProfileImageCropChanged: (ImageCropUiModel) -> Unit = {},
    onSaveProfileChanges: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {
    val profile = uiState.profile
    val errorType = uiState.errorType
    val hasEditChanges = uiState.editUsername.trim() != uiState.originalEditUsername.trim() ||
        uiState.editProfileImageUrl.trim() != uiState.originalEditProfileImageUrl.trim() ||
        uiState.editProfileImageCrop != uiState.originalEditProfileImageCrop

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Perfil",
                showShoppingCartButton = true,
                shoppingCartButtonEnabled = false,
                onShoppingCartClicked = onCartClick
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                uiState.isLoading -> ProfileLoadingSkeleton()
                errorType != null -> ProfileErrorStateCard(errorType = errorType)
                profile?.isActive == false -> ProfileErrorStateCard(
                    errorType = ProfileErrorType.Deactivated
                )
                profile != null -> ProfileContent(
                    profile = profile,
                    isOwnProfile = profile.isOwnProfile,
                    onEditProfileClick = onEditProfileClick,
                    onViewAllFriendsClick = onViewAllFriendsClick,
                    onFriendClick = onFriendClick,
                    onLogoutClick = onLogoutClick
                )
                else -> Unit
            }

            if (uiState.isFriendsDialogVisible && profile != null) {
                ProfileFriendsDialog(
                    friends = profile.friends,
                    onDismissRequest = onDismissFriendsDialog,
                    onFriendClick = onFriendClick
                )
            }

            if (uiState.isEditProfileDialogVisible) {
                ProfileEditDialog(
                    username = uiState.editUsername,
                    profileImageUrl = uiState.editProfileImageUrl,
                    profileImageCrop = uiState.editProfileImageCrop,
                    usernameError = uiState.editUsernameError,
                    hasChanges = hasEditChanges,
                    onUsernameChanged = onEditUsernameChanged,
                    onProfileImageClick = onEditProfileImageClick,
                    onProfileImageSelected = onEditProfileImageSelected,
                    onProfileImageCropChanged = onEditProfileImageCropChanged,
                    onDismissRequest = onDismissEditProfileDialog,
                    onSaveClick = onSaveProfileChanges
                )
            }

            if (uiState.selectedFriendId != null && profile != null) {
                val friend = profile.friends.find { it.id == uiState.selectedFriendId }
                if (friend != null) {
                    ProfilePublicDialog(
                        friend = friend,
                        publicProfile = uiState.selectedPublicProfile,
                        isLoading = uiState.isPublicProfileLoading,
                        errorMessage = uiState.publicProfileError,
                        onDismissRequest = onDismissPublicProfile
                    )
                }
            }

            BottomNavFourActionsPanel(
                isFabSelected = false,
                onFabClick = onCreatePostClick,
                leftContent = {
                    CutoutButton(
                        iconRes = R.drawable.ic_home,
                        isSelected = false,
                        onClick = onHomeClick
                    )
                    CutoutButton(
                        iconRes = R.drawable.ic_book,
                        isSelected = false,
                        onClick = onCoursesClick
                    )
                },
                rightContent = {
                    CutoutButton(
                        iconRes = R.drawable.ic_notification,
                        isSelected = false,
                        onClick = onNotificationsClick
                    )
                    CutoutButton(
                        iconRes = R.drawable.ic_profile,
                        isSelected = true,
                        onClick = onProfileClick
                    )
                }
            )
        }
    }
}

@Composable
private fun ProfileContent(
    profile: ProfileUi,
    isOwnProfile: Boolean,
    onEditProfileClick: () -> Unit,
    onViewAllFriendsClick: () -> Unit,
    onFriendClick: (Long) -> Unit,
    onLogoutClick: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = Spacing.M,
            end = Spacing.M,
            top = Spacing.M,
            bottom = 116.dp
        ),
        verticalArrangement = Arrangement.spacedBy(Spacing.M)
    ) {
        item {
            ProfileHeaderCard(
                profile = profile,
                onEditProfileClick = onEditProfileClick
            )
        }

        item {
            ProfileMedalProgressCard(profile = profile)
        }

        item {
            ProfileStatsCard(profile = profile)
        }

        item {
            ProfileRoleHighlightsCard(profile = profile)
        }

        item {
            ProfileLanguagesCard(languages = profile.languages)
        }

        item {
            ProfileFriendsSection(
                friends = profile.friends,
                onViewAllClick = onViewAllFriendsClick,
                onFriendClick = onFriendClick
            )
        }

        item {
            Text(
                text = "PUBLICACIONES",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        if (profile.posts.isEmpty()) {
            item {
                ProfileEmptyStateCard(text = "Aún no ha publicado nada.")
            }
        } else {
            items(profile.posts) { post ->
                ProfilePostSummaryCard(post = post)
            }
        }

        if (isOwnProfile) {
            item {
                TextButton(
                    onClick = onLogoutClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Cerrar sesión",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileTeacherPreview() {
    MentorMindTheme {
        ProfileScreen(uiState = ProfileSeeders.teacherLoaded)
    }
}
