package com.mentormindapp.mentormind.ui.screens.feed

import androidx.lifecycle.ViewModel
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.feedFilter.FeedFilter
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedPostCommentUi
import com.mentormindapp.mentormind.ui.screens.feed.seeders.FeedSeeders
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FeedViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        FeedUiState(posts = mockPosts)
    )
    val uiState = _uiState.asStateFlow()

    fun onFilterSelected(filter: FeedFilter) {
        _uiState.update { state ->
            state.copy(
                selectedFilter = filter,
                isDestacadosClicked = filter == FeedFilter.DESTACADOS,
                isNuevosClicked = filter == FeedFilter.NUEVOS,
                isAmigosClicked = filter == FeedFilter.AMIGOS
            )
        }
    }

    fun onContractClicked(cardIndex: Int) {
        _uiState.update { state ->
            state.copy(
                cartItemsCount = state.cartItemsCount + 1,
                isContractClicked = true,
                isCardButtonClicked = true
            )
        }
    }

    fun onMessageClicked(cardIndex: Int) {
        _uiState.update { state ->
            state.copy(
                selectedPostIndex = cardIndex,
                openSelectedPostAtComments = true,
                isMessageClicked = true,
                isCardButtonClicked = true
            )
        }
    }

    fun onPostClicked(cardIndex: Int) {
        _uiState.update { state ->
            state.copy(
                selectedPostIndex = cardIndex,
                openSelectedPostAtComments = false
            )
        }
    }

    fun onPostLightboxDismissed() {
        _uiState.update { state ->
            state.copy(
                selectedPostIndex = null,
                openSelectedPostAtComments = false
            )
        }
    }

    fun onCommentSubmitted(cardIndex: Int, body: String) {
        val cleanBody = body.trim()

        if (cleanBody.isBlank()) return

        _uiState.update { state ->
            val updatedPosts = state.posts.mapIndexed { index, post ->
                if (index != cardIndex) {
                    post
                } else {
                    post.copy(
                        commentsCount = post.commentsCount + 1,
                        detailComments = post.detailComments + FeedPostCommentUi(
                            authorName = "Tú",
                            timeAgo = "Ahora",
                            body = cleanBody,
                            avatarRes = R.drawable.ic_profile
                        )
                    )
                }
            }

            state.copy(
                posts = updatedPosts,
                selectedPostIndex = cardIndex,
                openSelectedPostAtComments = true
            )
        }
    }

    fun onStarClicked(cardIndex: Int, baseStarsCount: Int) {
        _uiState.update { state ->
            val isCurrentlyStarred = state.starredPostIndexes.contains(cardIndex)
            val currentVisibleCount = state.starCountByPostIndex[cardIndex] ?: baseStarsCount
            val newVisibleCount = if (isCurrentlyStarred) {
                (currentVisibleCount - 1).coerceAtLeast(0)
            } else {
                currentVisibleCount + 1
            }

            val newStarred = if (isCurrentlyStarred) {
                state.starredPostIndexes - cardIndex
            } else {
                state.starredPostIndexes + cardIndex
            }

            val newStarCountByPostIndex = state.starCountByPostIndex.toMutableMap()
            newStarCountByPostIndex[cardIndex] = newVisibleCount

            state.copy(
                starredPostIndexes = newStarred,
                starCountByPostIndex = newStarCountByPostIndex,
                isStarClicked = true,
                isCardButtonClicked = true
            )
        }
    }

    fun onReportClicked(cardIndex: Int) {
        _uiState.update { state ->
            state.copy(
                reportedPostIndexes = state.reportedPostIndexes + cardIndex,
                isCardButtonClicked = true
            )
        }
    }

    fun onHomeClicked() {
        _uiState.update { state ->
            state.copy(
                isCoursesClicked = false,
                isHomeClicked = true,
                isCreateNewPostClicked = false,
                isNotificationsClicked = false,
                isProfileClicked = false
            )
        }
    }

    fun onCreateNewPostClicked() {
        _uiState.update { state ->
            state.copy(
                isCoursesClicked = false,
                isHomeClicked = false,
                isCreateNewPostClicked = true,
                isNotificationsClicked = false,
                isProfileClicked = false
            )
        }
    }

    fun onProfileClicked() {
        _uiState.update { state ->
            state.copy(
                isCoursesClicked = false,
                isHomeClicked = false,
                isCreateNewPostClicked = false,
                isNotificationsClicked = false,
                isProfileClicked = true
            )
        }
    }

    fun onCoursesClicked() {
        _uiState.update { state ->
            state.copy(
                isCoursesClicked = true,
                isHomeClicked = false,
                isCreateNewPostClicked = false,
                isNotificationsClicked = false,
                isProfileClicked = false
            )
        }
    }

    fun onNotificationsClicked() {
        _uiState.update { state ->
            state.copy(
                isCoursesClicked = false,
                isHomeClicked = false,
                isCreateNewPostClicked = false,
                isNotificationsClicked = true,
                isProfileClicked = false
            )
        }
    }

    fun onAuthorClicked(authorId: Long) {
        _uiState.update { state ->
            state.copy(selectedAuthorId = authorId)
        }
    }

    fun onAuthorProfileDismissed() {
        _uiState.update { state ->
            state.copy(selectedAuthorId = null)
        }
    }
}

private val mockPosts = FeedSeeders.samplePosts
