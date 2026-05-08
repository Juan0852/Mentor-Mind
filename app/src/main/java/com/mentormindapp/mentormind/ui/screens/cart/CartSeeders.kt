package com.mentormindapp.mentormind.ui.screens.cart

import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.cart.CartItemUi

object CartSeeders {
    val sampleItems = listOf(
        CartItemUi(
            id = 1,
            title = "Mentoria Kotlin Compose",
            mentorName = "MentorMind Team",
            description = "Sesion guiada para pulir arquitectura UI y estado.",
            imageRes = R.drawable.image_product,
            priceCents = 2499,
            technologyText = "Kotlin",
            technologyIconRes = R.drawable.badge_language_java
        ),
        CartItemUi(
            id = 2,
            title = "Revision de proyecto Android",
            mentorName = "Carlos Dev",
            description = "Feedback practico sobre estructura, patrones y calidad.",
            imageRes = R.drawable.image_product,
            priceCents = 3999,
            technologyText = "Android",
            technologyIconRes = R.drawable.badge_language_java
        )
    )

    val loaded = CartUiState(items = sampleItems)
    val empty = CartUiState()
}
