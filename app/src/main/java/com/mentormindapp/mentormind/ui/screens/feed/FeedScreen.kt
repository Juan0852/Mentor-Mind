package com.mentormindapp.mentormind.ui.screens.feed

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.bottomBar.BottomNavFourActionsPanel
import com.mentormindapp.mentormind.ui.components.bottomBar.CutoutButton
import com.mentormindapp.mentormind.ui.components.feedFilter.FeedFilter
import com.mentormindapp.mentormind.ui.components.feedFilter.FeedFilterTabs
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedAuthorRole
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedPostCard
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedPostLightbox
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedPostUi
import com.mentormindapp.mentormind.ui.components.profile.ProfilePublicDialog
import com.mentormindapp.mentormind.ui.screens.profile.ProfileFriendUi
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileRole
import com.mentormindapp.mentormind.ui.screens.feed.seeders.FeedSeeders
import com.mentormindapp.mentormind.ui.components.topBar.AppTopBar
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun FeedScreen(
    uiState: FeedUiState,
    posts: List<FeedPostUi>,
    onFilterSelected: (FeedFilter) -> Unit,
    onCartClick: () -> Unit = {},
    onCoursesClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCreatePostClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onPostClick: (Int) -> Unit = {},
    onPostLightboxDismiss: () -> Unit = {},
    onHireClick: (Int) -> Unit = {},
    onCommentClick: (Int) -> Unit = {},
    onCommentSubmit: (Int, String) -> Unit = { _, _ -> },
    onStarClick: (Int, Int) -> Unit = { _, _ -> },
    onReportClick: (Int) -> Unit = {},
    onAuthorClick: (Long) -> Unit = {},
    onAuthorProfileDismiss: () -> Unit = {}
) {
    val filters = FeedFilter.entries.toList()
    val selectedPostIndex = uiState.selectedPostIndex
    val selectedPost = selectedPostIndex?.let { index -> posts.getOrNull(index) }
    val backgroundBlur = if (selectedPost != null) 10.dp else 0.dp
    val selectedAuthorFriend = uiState.selectedAuthorId?.let { authorId ->
        posts.find { it.authorId == authorId }?.let { post ->
            ProfileFriendUi(
                id = post.authorId,
                username = post.author,
                role = when (post.role) {
                    FeedAuthorRole.TEACHER -> ProfileRole.TEACHER
                    FeedAuthorRole.STUDENT -> ProfileRole.STUDENT
                }
            )
        }
    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Feed",
                hasRoundedBottomCorners = false,
                showShoppingCartButton = true,
                shoppingCartButtonEnabled = uiState.cartItemsCount > 0,
                shoppingCartBadgeCount = uiState.cartItemsCount,
                onShoppingCartClicked = onCartClick
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .blur(backgroundBlur)
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    FeedFilterTabs(
                        filters = filters,
                        selectedFilter = uiState.selectedFilter,
                        onFilterSelected = onFilterSelected
                    )

                    when {
                        uiState.isLoading && posts.isEmpty() -> {
                            FeedStateMessage(text = "Cargando publicaciones...")
                        }
                        uiState.errorMessage != null && posts.isEmpty() -> {
                            FeedStateMessage(text = uiState.errorMessage)
                        }
                        posts.isEmpty() -> {
                            FeedStateMessage(text = "No hay publicaciones por ahora.")
                        }
                        else -> {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.spacedBy(Spacing.S),
                                contentPadding = PaddingValues(
                                    start = Spacing.M,
                                    end = Spacing.M,
                                    top = Spacing.M,
                                    bottom = 116.dp
                                )
                            ) {
                                uiState.errorMessage?.let { message ->
                                    item {
                                        FeedInlineError(message = message)
                                    }
                                }

                                itemsIndexed(posts) { index, post ->
                                    val visibleStarCount =
                                        uiState.starCountByPostIndex[index] ?: post.starsCount
                                    val isStarred = uiState.starredPostIndexes.contains(index)
                                    val isReported = uiState.reportedPostIndexes.contains(index)

                                    FeedPostCard(
                                        post = post.copy(starsCount = visibleStarCount),
                                        onPostClick = {
                                            onPostClick(index)
                                        },
                                        onHireClick = {
                                            onHireClick(index)
                                        },
                                        onCommentClick = {
                                            onCommentClick(index)
                                        },
                                        onStarClick = {
                                            onStarClick(index, post.starsCount)
                                        },
                                        onReportClick = {
                                            onReportClick(index)
                                        },
                                        onAuthorClick = {
                                            onAuthorClick(post.authorId)
                                        },
                                        isStarClicked = isStarred,
                                        isReported = isReported
                                    )
                                }
                            }
                        }
                    }
                }

                BottomNavFourActionsPanel(
                    isFabSelected = uiState.isCreateNewPostClicked,
                    onFabClick = {
                        onCreatePostClick()
                    },
                    leftContent = {
                        CutoutButton(
                            iconRes = R.drawable.ic_home,
                            isSelected = uiState.isHomeClicked,
                            onClick = onHomeClick
                        )
                        CutoutButton(
                            iconRes = R.drawable.ic_book,
                            isSelected = uiState.isCoursesClicked,
                            onClick = onCoursesClick
                        )
                    },
                    rightContent = {
                        CutoutButton(
                            iconRes = R.drawable.ic_notification,
                            isSelected = uiState.isNotificationsClicked,
                            onClick = onNotificationsClick
                        )
                        CutoutButton(
                            iconRes = R.drawable.ic_profile,
                            isSelected = uiState.isProfileClicked,
                            onClick = onProfileClick
                        )
                    }
                )
            }

            if (selectedPost != null) {
                FeedPostLightbox(
                    post = selectedPost,
                    onDismissRequest = onPostLightboxDismiss,
                    openAtComments = uiState.openSelectedPostAtComments,
                    onHireClick = {
                        onHireClick(selectedPostIndex)
                    },
                    onCommentSubmit = { comment ->
                        onCommentSubmit(selectedPostIndex, comment)
                    },
                    onAuthorClick = {
                        onAuthorClick(selectedPost.authorId)
                    }
                )
            }

            if (selectedAuthorFriend != null) {
                ProfilePublicDialog(
                    friend = selectedAuthorFriend,
                    onDismissRequest = onAuthorProfileDismiss
                )
            }
        }
    }
}

@Composable
private fun FeedInlineError(message: String) {
    Text(
        text = message,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = Spacing.XS),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.error
    )
}

@Composable
private fun FeedStateMessage(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(Spacing.L),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text)
    }
}

@Preview(showBackground = true)
@Composable
private fun FeedScreenPreview() {
    MentorMindTheme {
        FeedScreen(
            uiState = FeedUiState(),
            posts = FeedSeeders.samplePosts,
            onFilterSelected = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun FeedScreenCommunityPostsPreview() {
    MentorMindTheme {
        FeedScreen(
            uiState = FeedUiState(),
            posts = FeedSeeders.samplePosts.map { post ->
                post.copy(isCourseAnnouncement = false)
            },
            onFilterSelected = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun FeedScreenLightboxPreview() {
    MentorMindTheme {
        FeedScreen(
            uiState = FeedUiState(selectedPostIndex = 0),
            posts = FeedSeeders.samplePosts,
            onFilterSelected = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun FeedScreenLightboxCommentsPreview() {
    MentorMindTheme {
        FeedScreen(
            uiState = FeedUiState(
                selectedPostIndex = 0,
                openSelectedPostAtComments = true
            ),
            posts = FeedSeeders.samplePosts,
            onFilterSelected = {}
        )
    }
}
