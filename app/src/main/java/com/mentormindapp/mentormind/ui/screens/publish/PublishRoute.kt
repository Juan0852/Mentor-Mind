package com.mentormindapp.mentormind.ui.screens.publish

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PublishRoute(
    onBackClick: () -> Unit = {},
    onCartClick: () -> Unit = {},
    onPublishClick: () -> Unit = {},
    onCoursesClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCreatePostClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    val viewModel: PublishViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    PublishScreen(
        uiState = uiState,
        onBackClick = onBackClick,
        onCartClick = onCartClick,
        onTitleChanged = viewModel::onTitleChanged,
        onCategoryExpandedChange = viewModel::onCategoryExpandedChange,
        onCategorySelected = viewModel::onCategorySelected,
        onImageSelected = viewModel::onImageSelected,
        onImageCropChanged = viewModel::onImageCropChanged,
        onPriceChanged = viewModel::onPriceChanged,
        onMaxParticipantsChanged = viewModel::onMaxParticipantsChanged,
        onAddCourseClassClick = viewModel::onAddCourseClassClicked,
        onRemoveCourseClassClick = viewModel::onRemoveCourseClassClicked,
        onCourseClassChanged = viewModel::onCourseClassChanged,
        onDescriptionChanged = viewModel::onDescriptionChanged,
        onPostTypeSelected = viewModel::onPostTypeSelected,
        onPostTypeDismissed = onHomeClick,
        onPublishAction = {
            if (viewModel.onPublishClicked()) {
                viewModel.onPublishNavigationHandled()
                onPublishClick()
            }
        },
        onCoursesClick = onCoursesClick,
        onHomeClick = onHomeClick,
        onCreatePostClick = onCreatePostClick,
        onNotificationsClick = onNotificationsClick,
        onProfileClick = onProfileClick
    )
}
