package com.mentormindapp.mentormind.ui.components.courseCard

import androidx.annotation.DrawableRes
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel

data class CourseCardUiModel(
    val id: String,
    @param:DrawableRes val image: Int,
    val title: String,
    val authorName: String,
    val description: String,
    val classPlan: List<CourseClassUiModel>,
    val formattedPrice: String,
    val technologyText: String,
    @param:DrawableRes val technologyIcon: Int,
    val isAvailable: Boolean = true,
    val availabilityLabel: String? = null
)
