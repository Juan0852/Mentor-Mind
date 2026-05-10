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
    val maxParticipants: String = "",
    val description: String = "",
    val courseClasses: List<PublishCourseClassForm> = emptyList(),
    val postType: PublishPostType = PublishPostType.COMMUNITY_POST
) {
    companion object {
        const val DESCRIPTION_MAX_CHARACTERS = 500
        const val MAX_COURSE_PARTICIPANTS = 10
    }

    val isCourseAnnouncement: Boolean
        get() = postType == PublishPostType.COURSE_ANNOUNCEMENT

    val isValid: Boolean
        get() = title.isNotBlank() &&
            (!isCommunityPost || category != null) &&
            description.isNotBlank() &&
            (!isCourseAnnouncement || isCourseValid)

    private val isCommunityPost: Boolean
        get() = postType == PublishPostType.COMMUNITY_POST

    private val isCourseValid: Boolean
        get() = price.toDoubleOrNull()?.let { it > 0 } == true &&
            maxParticipants.toIntOrNull()
                ?.let { participants -> participants in 1..MAX_COURSE_PARTICIPANTS } == true &&
            courseClasses.any { courseClass -> courseClass.type == PublishCourseClassType.PRIMARY } &&
            courseClasses.all { courseClass -> courseClass.isValid }
}

data class PublishCourseClassForm(
    val id: String,
    val title: String = "",
    val runDay: PublishRunDay = PublishRunDay.MONDAY,
    val startTime: String = "10:00",
    val endTime: String = "11:30",
    val type: PublishCourseClassType = PublishCourseClassType.PRIMARY,
    val description: String = "",
    val isSaved: Boolean = false
) {
    val isValid: Boolean
        get() = title.isNotBlank() &&
            startTime.isValidTime() &&
            endTime.isValidTime() &&
            startTime < endTime
}

enum class PublishCourseClassType(
    val backendValue: String,
    val label: String
) {
    PRIMARY("PRIMARY", "Principal"),
    SECONDARY("SECONDARY", "Secundaria")
}

enum class PublishRunDay(
    val backendValue: String,
    val label: String
) {
    MONDAY("MONDAY", "Lun"),
    TUESDAY("TUESDAY", "Mar"),
    WEDNESDAY("WEDNESDAY", "Mié"),
    THURSDAY("THURSDAY", "Jue"),
    FRIDAY("FRIDAY", "Vie"),
    SATURDAY("SATURDAY", "Sáb"),
    SUNDAY("SUNDAY", "Dom")
}

private fun String.isValidTime(): Boolean {
    val parts = split(":")
    if (parts.size != 2) return false

    val hour = parts[0].toIntOrNull() ?: return false
    val minute = parts[1].toIntOrNull() ?: return false

    return hour in 0..23 && minute in 0..59 && parts[0].length == 2 && parts[1].length == 2
}
