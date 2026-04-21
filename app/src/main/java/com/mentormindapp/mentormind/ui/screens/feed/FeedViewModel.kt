package com.mentormindapp.mentormind.ui.screens.feed

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import com.mentormindapp.mentormind.ui.components.feedFilter.FeedFilter

class FeedViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(FeedUiState())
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
                isMessageClicked = true,
                isCardButtonClicked = true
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

    fun isPostStarred(cardIndex: Int): Boolean {
        return _uiState.value.starredPostIndexes.contains(cardIndex)
    }

    fun getVisibleStarCount(cardIndex: Int, baseStarsCount: Int): Int {
        return _uiState.value.starCountByPostIndex[cardIndex] ?: baseStarsCount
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
}
