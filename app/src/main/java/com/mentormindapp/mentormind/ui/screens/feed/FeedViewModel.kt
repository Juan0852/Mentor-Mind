package com.mentormindapp.mentormind.ui.screens.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.data.mapper.ui.toFeedPostUi
import com.mentormindapp.mentormind.domain.model.AppError
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.repository.PostRepository
import com.mentormindapp.mentormind.ui.components.feedFilter.FeedFilter
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedPostCommentUi
import com.mentormindapp.mentormind.ui.screens.feed.seeders.FeedSeeders
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FeedViewModel(
    private val postRepository: PostRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        FeedUiState(posts = mockPosts, isLoading = true)
    )
    val uiState = _uiState.asStateFlow()

    init {
        loadPosts()
    }

    fun loadPosts() {
        viewModelScope.launch {
            _uiState.update { state ->
                state.copy(isLoading = true, errorMessage = null)
            }

            when (val result = postRepository.getPosts(filter = _uiState.value.selectedFilter.toRemoteFilter())) {
                is AppResult.Success -> {
                    val posts = result.data.map { it.toFeedPostUi() }
                    _uiState.update { state ->
                        state.copy(
                            posts = posts,
                            isLoading = false,
                            errorMessage = null,
                            starredPostIndexes = posts.mapIndexedNotNull { index, post ->
                                index.takeIf { result.data.getOrNull(index)?.isStarredByMe == true }
                            }.toSet(),
                            starCountByPostIndex = emptyMap()
                        )
                    }
                }
                is AppResult.Error -> {
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            errorMessage = result.error.toFeedMessage()
                        )
                    }
                }
            }
        }
    }

    fun onFilterSelected(filter: FeedFilter) {
        _uiState.update { state ->
            state.copy(
                selectedFilter = filter,
                isDestacadosClicked = filter == FeedFilter.DESTACADOS,
                isNuevosClicked = filter == FeedFilter.NUEVOS,
                isAmigosClicked = filter == FeedFilter.AMIGOS
            )
        }
        loadPosts()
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

        val postId = _uiState.value.posts.getOrNull(cardIndex)?.id
        if (postId == null || postId == 0L) {
            addLocalComment(cardIndex, cleanBody)
            return
        }

        viewModelScope.launch {
            when (val result = postRepository.createComment(postId, cleanBody)) {
                is AppResult.Success -> {
                    val updatedPost = result.data.toFeedPostUi()
                    _uiState.update { state ->
                        state.copy(
                            posts = state.posts.mapIndexed { index, post ->
                                if (index == cardIndex) updatedPost else post
                            },
                            selectedPostIndex = cardIndex,
                            openSelectedPostAtComments = true,
                            errorMessage = null
                        )
                    }
                }
                is AppResult.Error -> {
                    _uiState.update { state ->
                        state.copy(errorMessage = result.error.toFeedMessage())
                    }
                }
            }
        }
    }

    private fun addLocalComment(cardIndex: Int, cleanBody: String) {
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
        val stateBeforeUpdate = _uiState.value
        val postId = stateBeforeUpdate.posts.getOrNull(cardIndex)?.id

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

        if (postId == null || postId == 0L) return

        viewModelScope.launch {
            val wasStarred = stateBeforeUpdate.starredPostIndexes.contains(cardIndex)
            val result = if (wasStarred) {
                postRepository.unstarPost(postId)
            } else {
                postRepository.starPost(postId)
            }

            when (result) {
                is AppResult.Success -> {
                    val updatedPost = result.data.toFeedPostUi()
                    _uiState.update { state ->
                        state.copy(
                            posts = state.posts.mapIndexed { index, post ->
                                if (index == cardIndex) updatedPost else post
                            },
                            errorMessage = null
                        )
                    }
                }
                is AppResult.Error -> {
                    _uiState.value = stateBeforeUpdate.copy(
                        errorMessage = result.error.toFeedMessage()
                    )
                }
            }
        }
    }

    fun onReportClicked(cardIndex: Int) {
        val postId = _uiState.value.posts.getOrNull(cardIndex)?.id

        _uiState.update { state ->
            state.copy(
                reportedPostIndexes = state.reportedPostIndexes + cardIndex,
                isCardButtonClicked = true
            )
        }

        if (postId == null || postId == 0L) return

        viewModelScope.launch {
            when (val result = postRepository.reportPost(postId)) {
                is AppResult.Success -> Unit
                is AppResult.Error -> {
                    _uiState.update { state ->
                        state.copy(
                            reportedPostIndexes = state.reportedPostIndexes - cardIndex,
                            errorMessage = result.error.toFeedMessage()
                        )
                    }
                }
            }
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

    private fun FeedFilter.toRemoteFilter(): String {
        return when (this) {
            FeedFilter.DESTACADOS -> "featured"
            FeedFilter.NUEVOS -> "new"
            FeedFilter.AMIGOS -> "friends"
        }
    }

    private fun AppError.toFeedMessage(): String {
        return when (this) {
            AppError.Network -> "No se pudo conectar con el servidor."
            AppError.Unauthorized -> "Tu sesión expiró. Inicia sesión de nuevo."
            AppError.EmptyBody -> "El servidor no devolvió publicaciones."
            is AppError.Validation -> message ?: "No se pudo procesar la acción."
            is AppError.Server -> message ?: "Error del servidor al cargar el feed."
            is AppError.Unknown -> message ?: "No se pudo cargar el feed."
        }
    }

    companion object {
        fun factory(postRepository: PostRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return FeedViewModel(postRepository) as T
                }
            }
        }
    }
}

private val mockPosts = FeedSeeders.samplePosts
