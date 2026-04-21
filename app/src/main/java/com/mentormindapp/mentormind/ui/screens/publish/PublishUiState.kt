package com.mentormindapp.mentormind.ui.screens.publish

data class PublishUiState(
    val form: PublishFormState = PublishFormState(),
    val isCategoryExpanded: Boolean = false,
    val isPublishing: Boolean = false,
    val showPostTypeSelector: Boolean = true
)
