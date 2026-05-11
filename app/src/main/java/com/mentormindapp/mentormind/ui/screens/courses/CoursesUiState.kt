package com.mentormindapp.mentormind.ui.screens.courses

import com.mentormindapp.mentormind.ui.components.courseCatalogCard.CourseCatalogCardUiModel

data class CoursesUiState(
    val courses: List<CourseCatalogCardUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val expandedCourseIds: Set<String> = emptySet(),
    val isCoursesClicked: Boolean = true,
    val isHomeClicked: Boolean = false,
    val isCreateNewPostClicked: Boolean = false,
    val isNotificationsClicked: Boolean = false,
    val isProfileClicked: Boolean = false
)
