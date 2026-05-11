package com.mentormindapp.mentormind.ui.screens.feed

import com.mentormindapp.mentormind.ui.components.feedFilter.FeedFilter
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedPostUi
import com.mentormindapp.mentormind.ui.screens.profile.ProfileFriendUi
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileRole

data class FeedUiState(
    val posts: List<FeedPostUi> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val selectedFilter: FeedFilter = FeedFilter.DESTACADOS,
    val selectedPostIndex: Int? = null,
    val openSelectedPostAtComments: Boolean = false,
    val cartItemsCount: Int = 0,
    val starredPostIndexes: Set<Int> = emptySet(),
    val starCountByPostIndex: Map<Int, Int> = emptyMap(),
    val reportedPostIndexes: Set<Int> = emptySet(),
    val isContractClicked: Boolean = false,
    val isMessageClicked: Boolean = false,
    val isStarClicked: Boolean = false,
    val isCoursesClicked: Boolean = false,
    val isHomeClicked: Boolean = true,
    val isCreateNewPostClicked: Boolean = false,
    val isNotificationsClicked: Boolean = false,
    val isProfileClicked: Boolean = false,
    val isCardButtonClicked: Boolean = false,
    val isDestacadosClicked: Boolean = true,
    val isNuevosClicked: Boolean = false,
    val isAmigosClicked: Boolean = false,
    val selectedAuthorId: Long? = null
)
