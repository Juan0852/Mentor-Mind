package com.mentormindapp.mentormind.data.mapper.ui

import com.mentormindapp.mentormind.domain.model.CartItem
import com.mentormindapp.mentormind.domain.model.CourseStatus
import com.mentormindapp.mentormind.ui.components.cart.CartItemUi
import kotlin.math.roundToInt

fun CartItem.toCartItemUi(): CartItemUi {
    val technology = course.title.resolveTechnologyText()
    return CartItemUi(
        id = id.toInt(),
        title = course.title,
        mentorName = course.teacher.username,
        description = course.description,
        classPlan = course.classes.toCourseClassUiModels(),
        imageRes = UiFallbackResources.cartImage(course),
        priceCents = (course.price * 100).roundToInt(),
        technologyText = technology,
        technologyIconRes = UiFallbackResources.technologyIcon(technology),
        isAvailable = course.status != CourseStatus.FULL,
        isSelected = isSelected,
        availabilityLabel = if (course.status == CourseStatus.FULL) "Cupos agotados" else "Disponible"
    )
}

private fun String.resolveTechnologyText(): String {
    val text = lowercase()
    return when {
        "javascript" in text || "frontend" in text -> "JavaScript"
        "python" in text -> "Python"
        "android" in text || "compose" in text || "kotlin" in text -> "Kotlin"
        else -> "Java"
    }
}
