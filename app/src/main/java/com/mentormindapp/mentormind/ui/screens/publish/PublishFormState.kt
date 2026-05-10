package com.mentormindapp.mentormind.ui.screens.publish

import com.mentormindapp.mentormind.ui.components.imageCrop.ImageCropUiModel
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishCategory
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishPostType

data class PublishFormState(
    val title: String = "",
    val category: PublishCategory? = null,
    val imageUrl: String = "",
    val imageCrop: ImageCropUiModel = ImageCropUiModel.Default,
    val price: String = "",
    val description: String = "",
    val postType: PublishPostType = PublishPostType.COMMUNITY_POST
) {
    companion object {
        const val DESCRIPTION_MAX_CHARACTERS = 500
    }

    val isCourseAnnouncement: Boolean
        get() = postType == PublishPostType.COURSE_ANNOUNCEMENT

    val isValid: Boolean
        get() = title.isNotBlank() &&
            (!isCommunityPost || category != null) &&
            description.isNotBlank() &&
            (!isCourseAnnouncement || price.isNotBlank())

    private val isCommunityPost: Boolean
        get() = postType == PublishPostType.COMMUNITY_POST
}
