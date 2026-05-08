package com.mentormindapp.mentormind.ui.components.courseCard

import androidx.annotation.DrawableRes

data class CourseCardUiModel(
    val id: String,
    @param:DrawableRes val image: Int,
    val title: String,
    val authorName: String,
    val formattedPrice: String,
    val technologyText: String,
    @param:DrawableRes val technologyIcon: Int
)
