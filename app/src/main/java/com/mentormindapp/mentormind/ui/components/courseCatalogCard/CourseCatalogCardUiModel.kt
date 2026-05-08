package com.mentormindapp.mentormind.ui.components.courseCatalogCard

import androidx.annotation.DrawableRes

data class CourseCatalogCardUiModel(
    val id: String,
    @param:DrawableRes val image: Int,
    val title: String,
    val authorName: String,
    val description: String,
    val formattedPrice: String,
    val nextClassStartsIn: String,
    val nextClassTitle: String,
    val classPlan: List<CourseClassUiModel>,
    val technologyText: String,
    @param:DrawableRes val technologyIcon: Int
)

data class CourseClassUiModel(
    val title: String,
    val isMainClass: Boolean = true,
    val isReached: Boolean = false
)
