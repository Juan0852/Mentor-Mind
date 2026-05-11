package com.mentormindapp.mentormind.ui.screens.cart

import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.cart.CartItemUi
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel

object CartSeeders {
    // Use lazy to avoid initialization issues during class loading in Preview environment
    val sampleItems by lazy {
        listOf(
            CartItemUi(
                id = 1,
                title = "Mentoria Kotlin Compose",
                mentorName = "MentorMind Team",
                description = "Sesion guiada para pulir arquitectura UI y estado.",
                classPlan = listOf(
                    CourseClassUiModel("Revision del estado actual", isReached = true),
                    CourseClassUiModel("Arquitectura de componentes", isMainClass = false, isReached = true),
                    CourseClassUiModel("Ajustes de UI state"),
                    CourseClassUiModel("Refactor de pantallas", isMainClass = false),
                    CourseClassUiModel("Cierre y recomendaciones")
                ),
                imageRes = R.drawable.image_cart_compose_mentorship_seeder,
                priceCents = 2499,
                technologyText = "Kotlin",
                technologyIconRes = R.drawable.badge_language_java,
                availabilityLabel = "Disponible"
            ),
            CartItemUi(
                id = 2,
                title = "Revision de proyecto Android",
                mentorName = "Carlos Dev",
                description = "Feedback practico sobre estructura, patrones y calidad.",
                classPlan = listOf(
                    CourseClassUiModel("Auditoria general del proyecto", isReached = true),
                    CourseClassUiModel("Capas y responsabilidades", isMainClass = false, isReached = true),
                    CourseClassUiModel("Revision de patrones"),
                    CourseClassUiModel("Calidad y mantenibilidad", isMainClass = false),
                    CourseClassUiModel("Plan de mejoras")
                ),
                imageRes = R.drawable.image_cart_android_review_seeder,
                priceCents = 3999,
                technologyText = "Android",
                technologyIconRes = R.drawable.badge_language_java,
                isAvailable = false,
                availabilityLabel = "Cupos agotados"
            )
        )
    }

    val loaded by lazy {
        CartUiState(
            items = sampleItems,
            selectedItemIds = sampleItems
                .filter { item -> item.isAvailable && item.isSelected }
                .map { item -> item.id }
                .toSet()
        )
    }
    val empty by lazy { CartUiState() }
}
