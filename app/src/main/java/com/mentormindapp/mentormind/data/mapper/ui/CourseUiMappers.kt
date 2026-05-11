package com.mentormindapp.mentormind.data.mapper.ui

import com.mentormindapp.mentormind.domain.model.Course
import com.mentormindapp.mentormind.domain.model.CourseClass
import com.mentormindapp.mentormind.domain.model.CourseClassType
import com.mentormindapp.mentormind.domain.model.CourseStatus
import com.mentormindapp.mentormind.ui.components.courseCard.CourseCardUiModel
import com.mentormindapp.mentormind.ui.components.courseCatalogCard.CourseCatalogCardUiModel
import com.mentormindapp.mentormind.ui.components.courseCatalogCard.CourseCatalogStatus
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel
import java.util.Locale

fun Course.toCourseCatalogCardUiModel(): CourseCatalogCardUiModel {
    val technology = resolveTechnologyText()
    return CourseCatalogCardUiModel(
        id = id.toString(),
        image = UiFallbackResources.courseImage(this),
        title = title,
        authorName = teacher.username,
        description = description,
        formattedPrice = price.toEuroPrice(),
        currentParticipants = currentParticipants,
        maxParticipants = maxParticipants,
        status = status.toCourseCatalogStatus(),
        nextClassStartsIn = nextClass?.let { "${it.runDay.name.lowercase().replaceFirstChar(Char::uppercase)} ${it.startTime}" }
            ?: "Por definir",
        nextClassTitle = nextClass?.title ?: classes.firstOrNull()?.title ?: "Proxima clase",
        classPlan = classes.toCourseClassUiModels(),
        technologyText = technology,
        technologyIcon = UiFallbackResources.technologyIcon(technology)
    )
}

fun Course.toCourseCardUiModel(): CourseCardUiModel {
    val technology = resolveTechnologyText()
    return CourseCardUiModel(
        id = id.toString(),
        image = UiFallbackResources.courseImage(this),
        title = title,
        authorName = teacher.username,
        description = description,
        classPlan = classes.toCourseClassUiModels(),
        formattedPrice = price.toEuroPrice(),
        technologyText = technology,
        technologyIcon = UiFallbackResources.technologyIcon(technology),
        isAvailable = status != CourseStatus.FULL,
        availabilityLabel = status.toAvailabilityLabel()
    )
}

fun List<CourseClass>.toCourseClassUiModels(): List<CourseClassUiModel> {
    return sortedBy { it.orderIndex }.mapIndexed { index, courseClass ->
        CourseClassUiModel(
            title = courseClass.title,
            isMainClass = courseClass.type == CourseClassType.PRIMARY,
            isReached = index == 0
        )
    }
}

fun Double.toEuroPrice(): String {
    return String.format(Locale.US, "%.2f EUR", this)
}

private fun CourseStatus.toCourseCatalogStatus(): CourseCatalogStatus {
    return when (this) {
        CourseStatus.FULL -> CourseCatalogStatus.Full
        CourseStatus.ENROLLED -> CourseCatalogStatus.Enrolled
        CourseStatus.OWNER -> CourseCatalogStatus.Owner
        CourseStatus.AVAILABLE -> CourseCatalogStatus.Available
    }
}

private fun CourseStatus.toAvailabilityLabel(): String? {
    return when (this) {
        CourseStatus.FULL -> "Cupos agotados"
        CourseStatus.ENROLLED -> "Inscrito"
        CourseStatus.OWNER -> "Tu curso"
        CourseStatus.AVAILABLE -> "Disponible"
    }
}

private fun Course.resolveTechnologyText(): String {
    val text = "$title $description".lowercase()
    return when {
        "javascript" in text || "frontend" in text -> "JavaScript"
        "python" in text -> "Python"
        "html" in text -> "HTML"
        "css" in text -> "CSS"
        "kotlin" in text || "compose" in text || "android" in text -> "Kotlin"
        else -> "Java"
    }
}
