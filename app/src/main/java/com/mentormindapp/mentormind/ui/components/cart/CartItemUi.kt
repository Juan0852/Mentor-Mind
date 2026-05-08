package com.mentormindapp.mentormind.ui.components.cart

import androidx.annotation.DrawableRes

data class CartItemUi(
    val id: Int,
    val title: String,
    val mentorName: String,
    val description: String,
    @param:DrawableRes val imageRes: Int,
    val priceCents: Int,
    val technologyText: String,
    @param:DrawableRes val technologyIconRes: Int
)
