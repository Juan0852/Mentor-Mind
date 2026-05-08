package com.mentormindapp.mentormind.ui.screens.cart

import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.cart.CartItemUi

object CartSeeders {
    // Use lazy to avoid initialization issues during class loading in Preview environment
    val sampleItems by lazy {
        listOf(
            CartItemUi(
                id = 1,
                title = "Mentoria Kotlin Compose",
                mentorName = "MentorMind Team",
                description = "Sesion guiada para pulir arquitectura UI y estado.",
                imageRes = R.drawable.image_cart_compose_mentorship_seeder,
                priceCents = 2499,
                technologyText = "Kotlin",
                technologyIconRes = R.drawable.badge_language_java
            ),
            CartItemUi(
                id = 2,
                title = "Revision de proyecto Android",
                mentorName = "Carlos Dev",
                description = "Feedback practico sobre estructura, patrones y calidad.",
                imageRes = R.drawable.image_cart_android_review_seeder,
                priceCents = 3999,
                technologyText = "Android",
                technologyIconRes = R.drawable.badge_language_java
            )
        )
    }

    val loaded by lazy { CartUiState(items = sampleItems) }
    val empty by lazy { CartUiState() }
}
