package com.mentormindapp.mentormind.ui.components.courseCatalogCard

import androidx.annotation.DrawableRes
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel

data class CourseCatalogCardUiModel(
    val id: String,
    @param:DrawableRes val image: Int,
    val title: String,
    val authorName: String,
    val description: String,
    val formattedPrice: String,
    val currentParticipants: Int,
    val maxParticipants: Int,
    val status: CourseCatalogStatus = CourseCatalogStatus.Available,
    val nextClassStartsIn: String,
    val nextClassTitle: String,
    val classPlan: List<CourseClassUiModel>,
    val technologyText: String,
    @param:DrawableRes val technologyIcon: Int
)

enum class CourseCatalogStatus(
    val label: String
) {
    Available("Disponible"),
    Full("Curso lleno"),
    Enrolled("Inscrito"),
    Owner("Tu curso")
}
