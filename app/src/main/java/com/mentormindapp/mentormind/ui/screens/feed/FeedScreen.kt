package com.mentormindapp.mentormind.ui.screens.feed

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Scaffold
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.bottomBar2.BottomNavFourActionsPanel
import com.mentormindapp.mentormind.ui.components.bottomBar2.CutoutButton
import com.mentormindapp.mentormind.ui.components.buttons.ShoppingCartButton
import com.mentormindapp.mentormind.ui.components.feedFilter.FeedFilter
import com.mentormindapp.mentormind.ui.components.feedFilter.FeedFilterTabs
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedPostCard
import com.mentormindapp.mentormind.ui.screens.feed.seeders.FeedSeeders
import com.mentormindapp.mentormind.ui.components.topBar.AppTopBar
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun FeedScreen(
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
    val viewModel: FeedViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    val filters = remember {
        listOf(FeedFilter.DESTACADOS, FeedFilter.NUEVOS, FeedFilter.AMIGOS)
    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Feed",
                actions = {
                    ShoppingCartButton(
                        size = 36.dp,
                        enabled = uiState.cartItemsCount > 0,
                        badgeCount = uiState.cartItemsCount,
                        modifier = Modifier.padding(end = Spacing.M),
                        onClick = {
                            onCartClick()
                        }
                    )
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                FeedFilterTabs(
                    filters = filters,
                    selectedFilter = uiState.selectedFilter,
                    onFilterSelected = viewModel::onFilterSelected
                )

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
                    itemsIndexed(FeedSeeders.samplePosts) { index, post ->
                        val visibleStarCount = viewModel.getVisibleStarCount(
                            cardIndex = index,
                            baseStarsCount = post.starsCount
                        )
                        FeedPostCard(
                            post = post.copy(starsCount = visibleStarCount),
                            onHireClick = {
                                viewModel.onContractClicked(index)
                                onHireClick(index)
                            },
                            onCommentClick = {
                                viewModel.onMessageClicked(index)
                                onCommentClick(index)
                            },
                            onStarClick = {
                                viewModel.onStarClicked(
                                    cardIndex = index,
                                    baseStarsCount = post.starsCount
                                )
                                onStarClick(index)
                            },
                            onReportClick = {
                                onReportClick(index)
                            },
                            isStarClicked = viewModel.isPostStarred(index)
                        )
                    }
                }
            }

            BottomNavFourActionsPanel(
                isFabSelected = uiState.isCreateNewPostClicked,
                onFabClick = {
                    viewModel.onCreateNewPostClicked()
                    onCreatePostClick()
                },
                leftContent = {
                    CutoutButton(
                        iconRes = R.drawable.ic_home,
                        isSelected = uiState.isHomeClicked,
                        onClick = {
                            viewModel.onHomeClicked()
                            onHomeClick()
                        }
                    )
                    CutoutButton(
                        iconRes = R.drawable.ic_book,
                        isSelected = uiState.isCoursesClicked,
                        onClick = {
                            viewModel.onCoursesClicked()
                            onCoursesClick()
                        }
                    )
                },
                rightContent = {
                    CutoutButton(
                        iconRes = R.drawable.ic_notification,
                        isSelected = uiState.isNotificationsClicked,
                        onClick = {
                            viewModel.onNotificationsClicked()
                            onNotificationsClick()
                        }
                    )
                    CutoutButton(
                        iconRes = R.drawable.ic_profile,
                        isSelected = uiState.isProfileClicked,
                        onClick = {
                            viewModel.onProfileClicked()
                            onProfileClick()
                        }
                    )
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FeedScreenPreview() {
    MentorMindTheme {
        FeedScreen()
    }
}
