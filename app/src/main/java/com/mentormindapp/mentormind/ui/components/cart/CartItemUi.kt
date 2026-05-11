package com.mentormindapp.mentormind.ui.components.cart

import androidx.annotation.DrawableRes
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel

data class CartItemUi(
    val id: Int,
    val title: String,
    val mentorName: String,
    val description: String,
    val classPlan: List<CourseClassUiModel>,
    @param:DrawableRes val imageRes: Int,
    val priceCents: Int,
    val technologyText: String,
    @param:DrawableRes val technologyIconRes: Int,
    val isAvailable: Boolean = true,
    val isSelected: Boolean = true,
    val availabilityLabel: String? = null
)
