package com.mentormindapp.mentormind.ui.screens.publish.seeders

import com.mentormindapp.mentormind.ui.screens.publish.PublishFormState
import com.mentormindapp.mentormind.ui.screens.publish.PublishCourseClassForm
import com.mentormindapp.mentormind.ui.screens.publish.PublishCourseClassType
import com.mentormindapp.mentormind.ui.screens.publish.PublishUiState
import com.mentormindapp.mentormind.ui.screens.publish.PublishRunDay
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishCategory
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishPostType

object PublishSeeders {
    val communityPost = PublishUiState(
        form = PublishFormState(
            title = "Curso rápido para entender arquitectura limpia",
            category = PublishCategory.RESOURCE,
            imageUrl = "local-preview://selected-image",
            description = "Mira el nuevo curso que pensé para aprender un poco de Data Science. Está dividido en 4 etapas y empieza desde lo más básico...",
            postType = PublishPostType.COMMUNITY_POST
        ),
        showPostTypeSelector = false
    )

    val courseAnnouncement = PublishUiState(
        form = PublishFormState(
            title = "Mentoría de APIs con Spring Boot",
            category = null,
            imageUrl = "local-preview://selected-image",
            price = "49.99",
            maxParticipants = "10",
            description = "Aprende Java desde lo básico hasta herencia y polimorfismo en 8 semanas con clases teóricas y prácticas semanales.",
            courseClasses = listOf(
                PublishCourseClassForm(
                    id = "class-1",
                    title = "Clase 1 - Introducción, variables y tipos de datos",
                    runDay = PublishRunDay.MONDAY,
                    startTime = "10:00",
                    endTime = "11:30",
                    type = PublishCourseClassType.PRIMARY,
                    description = "Primera sesión del núcleo del curso.",
                    isSaved = true
                ),
                PublishCourseClassForm(
                    id = "class-2",
                    title = "Práctica de variables y operadores",
                    runDay = PublishRunDay.WEDNESDAY,
                    startTime = "10:00",
                    endTime = "11:00",
                    type = PublishCourseClassType.SECONDARY,
                    description = "Sesión de repaso y ejercicios.",
                    isSaved = true
                ),
                PublishCourseClassForm(
                    id = "class-3",
                    title = "Clase 2 - Estructuras de control",
                    runDay = PublishRunDay.MONDAY,
                    startTime = "10:00",
                    endTime = "11:30",
                    type = PublishCourseClassType.PRIMARY,
                    description = "if, else, switch y bucles.",
                    isSaved = true
                )
            ),
            postType = PublishPostType.COURSE_ANNOUNCEMENT
        ),
        showPostTypeSelector = false
    )
}
