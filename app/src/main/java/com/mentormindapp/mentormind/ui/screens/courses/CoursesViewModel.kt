package com.mentormindapp.mentormind.ui.screens.courses

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mentormindapp.mentormind.data.mapper.ui.toCourseCatalogCardUiModel
import com.mentormindapp.mentormind.domain.model.AppError
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.repository.CourseRepository
import com.mentormindapp.mentormind.ui.screens.courses.seeders.CoursesSeeders
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CoursesViewModel(
    private val courseRepository: CourseRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        CoursesUiState(courses = CoursesSeeders.sampleCourses(), isLoading = true)
    )
    val uiState = _uiState.asStateFlow()

    init {
        loadCourses()
    }

    fun loadCourses() {
        viewModelScope.launch {
            _uiState.update { state ->
                state.copy(isLoading = true, errorMessage = null)
            }

            when (val result = courseRepository.getCourses()) {
                is AppResult.Success -> {
                    _uiState.update { state ->
                        state.copy(
                            courses = result.data.map { it.toCourseCatalogCardUiModel() },
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }
                is AppResult.Error -> {
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            errorMessage = result.error.toCoursesMessage()
                        )
                    }
                }
            }
        }
    }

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

    private fun AppError.toCoursesMessage(): String {
        return when (this) {
            AppError.Network -> "No se pudo conectar con el servidor."
            AppError.Unauthorized -> "Tu sesión expiró. Inicia sesión de nuevo."
            AppError.EmptyBody -> "El servidor no devolvió cursos."
            is AppError.Validation -> message ?: "No se pudo procesar la solicitud."
            is AppError.Server -> message ?: "Error del servidor al cargar cursos."
            is AppError.Unknown -> message ?: "No se pudieron cargar los cursos."
        }
    }

    companion object {
        fun factory(courseRepository: CourseRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return CoursesViewModel(courseRepository) as T
                }
            }
        }
    }
}
