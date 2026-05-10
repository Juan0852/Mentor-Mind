package com.mentormindapp.mentormind.ui.screens.courses

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CoursesRoute(
    onCartClick: () -> Unit = {},
    onCoursesClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCreatePostClick: () -> Unit = {},
    onMessagesClick: (String) -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    val viewModel: CoursesViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    CoursesScreen(
        uiState = uiState,
        onCourseExpandClick = viewModel::onCourseExpandClicked,
        onCartClick = onCartClick,
        onMessagesClick = onMessagesClick,
        onCoursesClick = {
            viewModel.onCoursesClicked()
            onCoursesClick()
        },
        onHomeClick = {
            viewModel.onHomeClicked()
            onHomeClick()
        },
        onCreatePostClick = {
            viewModel.onCreateNewPostClicked()
            onCreatePostClick()
        },
        onNotificationsClick = {
            viewModel.onNotificationsClicked()
            onNotificationsClick()
        },
        onProfileClick = {
            viewModel.onProfileClicked()
            onProfileClick()
        }
    )
}
