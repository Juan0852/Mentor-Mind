package com.mentormindapp.mentormind.ui.screens.courses

import androidx.lifecycle.ViewModel
import com.mentormindapp.mentormind.ui.screens.courses.seeders.CoursesSeeders
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CoursesViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        CoursesUiState(courses = CoursesSeeders.sampleCourses())
    )
    val uiState = _uiState.asStateFlow()

    fun onCourseExpandClicked(courseId: String) {
        _uiState.update { state ->
            val expandedCourseIds = if (state.expandedCourseIds.contains(courseId)) {
                state.expandedCourseIds - courseId
            } else {
                state.expandedCourseIds + courseId
            }

            state.copy(expandedCourseIds = expandedCourseIds)
        }
    }

    fun onHomeClicked() {
        updateSelectedNavigation(home = true)
    }

    fun onCoursesClicked() {
        updateSelectedNavigation(courses = true)
    }

    fun onCreateNewPostClicked() {
        updateSelectedNavigation(createPost = true)
    }

    fun onNotificationsClicked() {
        updateSelectedNavigation(notifications = true)
    }

    fun onProfileClicked() {
        updateSelectedNavigation(profile = true)
    }

    private fun updateSelectedNavigation(
        courses: Boolean = false,
        home: Boolean = false,
        createPost: Boolean = false,
        notifications: Boolean = false,
        profile: Boolean = false
    ) {
        _uiState.update { state ->
            state.copy(
                isCoursesClicked = courses,
                isHomeClicked = home,
                isCreateNewPostClicked = createPost,
                isNotificationsClicked = notifications,
                isProfileClicked = profile
            )
        }
    }
}
