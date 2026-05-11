package com.mentormindapp.mentormind.ui.screens.publish

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.domain.repository.CourseRepository
import com.mentormindapp.mentormind.domain.repository.PostRepository

@Composable
fun PublishRoute(
    courseRepository: CourseRepository,
    postRepository: PostRepository,
    onBackClick: () -> Unit = {},
    onCartClick: () -> Unit = {},
    onPublishClick: () -> Unit = {},
    onCoursesClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCreatePostClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    val viewModel: PublishViewModel = viewModel(
        factory = PublishViewModel.factory(
            courseRepository = courseRepository,
            postRepository = postRepository
        )
    )
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                PublishUiEvent.NavigateAfterPublish -> {
                    viewModel.onPublishNavigationHandled()
                    onPublishClick()
                }
            }
        }
    }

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
