package com.mentormindapp.mentormind.ui.screens.publish

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mentormindapp.mentormind.ui.components.imageCrop.ImageCropUiModel
import com.mentormindapp.mentormind.domain.model.AppError
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.CourseClass
import com.mentormindapp.mentormind.domain.model.CourseClassType
import com.mentormindapp.mentormind.domain.model.PostCategory
import com.mentormindapp.mentormind.domain.model.RunDay
import com.mentormindapp.mentormind.domain.repository.CourseRepository
import com.mentormindapp.mentormind.domain.repository.PostRepository
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishCategory
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishPostType
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PublishViewModel(
    private val courseRepository: CourseRepository,
    private val postRepository: PostRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PublishUiState())
    val uiState: StateFlow<PublishUiState> = _uiState.asStateFlow()
    private val _events = MutableSharedFlow<PublishUiEvent>()
    val events = _events.asSharedFlow()
    private var nextCourseClassId = 1

    fun onPostTypeSelected(postType: PublishPostType) {
        _uiState.update { state ->
            state.copy(
                showPostTypeSelector = false,
                form = state.form.copy(
                    postType = postType,
                    category = if (postType == PublishPostType.COURSE_ANNOUNCEMENT) {
                        null
                    } else {
                        state.form.category
                    },
                    price = if (postType == PublishPostType.COURSE_ANNOUNCEMENT) {
                        state.form.price
                    } else {
                        ""
                    },
                    maxParticipants = if (postType == PublishPostType.COURSE_ANNOUNCEMENT) {
                        state.form.maxParticipants
                    } else {
                        ""
                    },
                    courseClasses = if (postType == PublishPostType.COURSE_ANNOUNCEMENT) {
                        state.form.courseClasses.ifEmpty { listOf(createCourseClass()) }
                    } else {
                        emptyList()
                    }
                )
            )
        }
    }

    fun onTitleChanged(title: String) {
        _uiState.update { state ->
            state.copy(form = state.form.copy(title = title))
        }
    }

    fun onCategoryExpandedChange(isExpanded: Boolean) {
        _uiState.update { state ->
            state.copy(isCategoryExpanded = isExpanded)
        }
    }

    fun onCategorySelected(category: PublishCategory) {
        _uiState.update { state ->
            state.copy(
                isCategoryExpanded = false,
                form = state.form.copy(category = category)
            )
        }
    }

    fun onImageSelected(imageUri: String) {
        _uiState.update { state ->
            state.copy(
                form = state.form.copy(
                    imageUrl = imageUri,
                    imageCrop = ImageCropUiModel.Default
                )
            )
        }
    }

    fun onImageCropChanged(imageCrop: ImageCropUiModel) {
        _uiState.update { state ->
            state.copy(form = state.form.copy(imageCrop = imageCrop))
        }
    }

    fun onPriceChanged(price: String) {
        val sanitizedPrice = price
            .filter { character -> character.isDigit() || character == '.' }
            .let { filtered ->
                val firstDotIndex = filtered.indexOf('.')
                if (firstDotIndex == -1) {
                    filtered
                } else {
                    filtered.take(firstDotIndex + 1) +
                        filtered.drop(firstDotIndex + 1).replace(".", "")
                }
            }

        _uiState.update { state ->
            state.copy(form = state.form.copy(price = sanitizedPrice))
        }
    }

    fun onMaxParticipantsChanged(maxParticipants: String) {
        val sanitizedParticipants = maxParticipants
            .filter { character -> character.isDigit() }
            .toIntOrNull()
            ?.coerceAtMost(PublishFormState.MAX_COURSE_PARTICIPANTS)
            ?.toString()
            .orEmpty()

        _uiState.update { state ->
            state.copy(form = state.form.copy(maxParticipants = sanitizedParticipants))
        }
    }

    fun onAddCourseClassClicked() {
        _uiState.update { state ->
            state.copy(
                form = state.form.copy(
                    courseClasses = state.form.courseClasses + createCourseClass()
                )
            )
        }
    }

    fun onRemoveCourseClassClicked(courseClassId: String) {
        _uiState.update { state ->
            val updatedClasses = state.form.courseClasses
                .filterNot { courseClass -> courseClass.id == courseClassId }

            state.copy(
                form = state.form.copy(
                    courseClasses = updatedClasses.ifEmpty { listOf(createCourseClass()) }
                )
            )
        }
    }

    fun onCourseClassChanged(updatedCourseClass: PublishCourseClassForm) {
        _uiState.update { state ->
            state.copy(
                form = state.form.copy(
                    courseClasses = state.form.courseClasses.map { courseClass ->
                        if (courseClass.id == updatedCourseClass.id) {
                            updatedCourseClass
                        } else {
                            courseClass
                        }
                    }
                )
            )
        }
    }

    fun onDescriptionChanged(description: String) {
        _uiState.update { state ->
            state.copy(
                form = state.form.copy(
                    description = description.take(PublishFormState.DESCRIPTION_MAX_CHARACTERS)
                )
            )
        }
    }

    fun onPublishClicked(): Boolean {
        val form = _uiState.value.form
        val canPublish = form.isValid

        _uiState.update { state ->
            state.copy(isPublishing = canPublish, errorMessage = null)
        }

        if (!canPublish) return false

        viewModelScope.launch {
            val result = if (form.isCourseAnnouncement) {
                courseRepository.createCourse(
                    title = form.title,
                    description = form.description,
                    imageUrl = form.imageUrl.takeIf { it.isNotBlank() },
                    price = form.price.toDoubleOrNull() ?: 0.0,
                    maxParticipants = form.maxParticipants.toIntOrNull() ?: 0,
                    classes = form.courseClasses.mapIndexed { index, courseClass ->
                        courseClass.toDomain(orderIndex = index + 1)
                    }
                )
            } else {
                val category = form.category?.toPostCategory() ?: PostCategory.GENERAL
                postRepository.createCommunityPost(
                    title = form.title,
                    body = form.description,
                    imageUrl = form.imageUrl.takeIf { it.isNotBlank() },
                    category = category
                )
            }

            when (result) {
                is AppResult.Success -> {
                    _uiState.update { state -> state.copy(isPublishing = false) }
                    _events.emit(PublishUiEvent.NavigateAfterPublish)
                }
                is AppResult.Error -> {
                    _uiState.update { state ->
                        state.copy(
                            isPublishing = false,
                            errorMessage = result.error.toPublishMessage()
                        )
                    }
                }
            }
        }

        return false
    }

    fun onPublishNavigationHandled() {
        _uiState.update { state ->
            state.copy(isPublishing = false)
        }
    }

    private fun createCourseClass(): PublishCourseClassForm {
        val id = "course-class-${nextCourseClassId++}"
        return PublishCourseClassForm(id = id)
    }

    private fun PublishCourseClassForm.toDomain(orderIndex: Int): CourseClass {
        return CourseClass(
            title = title,
            runDay = runDay.toDomain(),
            startTime = startTime,
            endTime = endTime,
            type = type.toDomain(),
            orderIndex = orderIndex,
            description = description.takeIf { it.isNotBlank() }
        )
    }

    private fun PublishCourseClassType.toDomain(): CourseClassType {
        return when (this) {
            PublishCourseClassType.PRIMARY -> CourseClassType.PRIMARY
            PublishCourseClassType.SECONDARY -> CourseClassType.SECONDARY
        }
    }

    private fun PublishRunDay.toDomain(): RunDay {
        return when (this) {
            PublishRunDay.MONDAY -> RunDay.MONDAY
            PublishRunDay.TUESDAY -> RunDay.TUESDAY
            PublishRunDay.WEDNESDAY -> RunDay.WEDNESDAY
            PublishRunDay.THURSDAY -> RunDay.THURSDAY
            PublishRunDay.FRIDAY -> RunDay.FRIDAY
            PublishRunDay.SATURDAY -> RunDay.SATURDAY
            PublishRunDay.SUNDAY -> RunDay.SUNDAY
        }
    }

    private fun AppError.toPublishMessage(): String {
        return when (this) {
            AppError.Network -> "No se pudo conectar con el servidor."
            AppError.Unauthorized -> "Tu sesión expiró. Inicia sesión de nuevo."
            AppError.EmptyBody -> "El servidor no devolvió el curso creado."
            is AppError.Validation -> message ?: "Revisa los datos del curso."
            is AppError.Server -> message ?: "Error del servidor al crear el curso."
            is AppError.Unknown -> message ?: "No se pudo crear el curso."
        }
    }

    companion object {
        fun factory(
            courseRepository: CourseRepository,
            postRepository: PostRepository
        ): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return PublishViewModel(
                        courseRepository = courseRepository,
                        postRepository = postRepository
                    ) as T
                }
            }
        }
    }
}

private fun PublishCategory.toPostCategory(): PostCategory {
    return when (this) {
        PublishCategory.GENERAL -> PostCategory.GENERAL
        PublishCategory.ACHIEVEMENT -> PostCategory.ACHIEVEMENT
        PublishCategory.QUESTION -> PostCategory.QUESTION
        PublishCategory.PROJECT -> PostCategory.PROJECT
        PublishCategory.RESOURCE -> PostCategory.RESOURCE
    }
}
