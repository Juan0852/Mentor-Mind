package com.mentormindapp.mentormind.ui.screens.feed

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.domain.repository.PostRepository

@Composable
fun FeedRoute(
    postRepository: PostRepository,
    onCartClick: () -> Unit = {},
    onCoursesClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCreatePostClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onHireClick: (Int) -> Unit = {},
    onCommentClick: (Int) -> Unit = {},
    onStarClick: (Int) -> Unit = {},
    onReportClick: (Int) -> Unit = {}
) {
    val viewModel: FeedViewModel = viewModel(
        factory = FeedViewModel.factory(postRepository)
    )
    val uiState by viewModel.uiState.collectAsState()

    FeedScreen(
        uiState = uiState,
        posts = uiState.posts,
        onFilterSelected = viewModel::onFilterSelected,
        onPostClick = viewModel::onPostClicked,
        onPostLightboxDismiss = viewModel::onPostLightboxDismissed,
        onCartClick = onCartClick,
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
        },
        onHireClick = { index ->
            viewModel.onContractClicked(index)
            onHireClick(index)
        },
        onCommentClick = { index ->
            viewModel.onMessageClicked(index)
            onCommentClick(index)
        },
        onCommentSubmit = viewModel::onCommentSubmitted,
        onStarClick = { index, baseStarsCount ->
            viewModel.onStarClicked(index, baseStarsCount)
            onStarClick(index)
        },
        onReportClick = { index ->
            viewModel.onReportClicked(index)
            onReportClick(index)
        },
        onAuthorClick = viewModel::onAuthorClicked,
        onAuthorProfileDismiss = viewModel::onAuthorProfileDismissed
    )
}
