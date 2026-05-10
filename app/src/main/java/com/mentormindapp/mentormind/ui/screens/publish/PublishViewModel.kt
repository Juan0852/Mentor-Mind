package com.mentormindapp.mentormind.ui.screens.publish

import androidx.lifecycle.ViewModel
import com.mentormindapp.mentormind.ui.components.imageCrop.ImageCropUiModel
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishCategory
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishPostType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PublishViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PublishUiState())
    val uiState: StateFlow<PublishUiState> = _uiState.asStateFlow()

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
        val canPublish = _uiState.value.form.isValid

        _uiState.update { state ->
            state.copy(isPublishing = canPublish)
        }

        return canPublish
    }

    fun onPublishNavigationHandled() {
        _uiState.update { state ->
            state.copy(isPublishing = false)
        }
    }
}
