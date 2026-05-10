package com.mentormindapp.mentormind.ui.screens.courses.seeders

import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.courseCatalogCard.CourseCatalogCardUiModel
import com.mentormindapp.mentormind.ui.components.courseCatalogCard.CourseCatalogStatus
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel

object CoursesSeeders {
    fun sampleCourses() = listOf(
        CourseCatalogCardUiModel(
            id = "android-compose",
            image = R.drawable.image_course_compose_seeder,
            title = "Android Compose desde cero",
            authorName = "MentorMind Team",
            description = "Aprende a construir interfaces modernas con estado, navegacion y componentes reutilizables en Jetpack Compose.",
            formattedPrice = "24.99 EUR",
            currentParticipants = 8,
            maxParticipants = 10,
            status = CourseCatalogStatus.Enrolled,
            nextClassStartsIn = "02:15:00",
            nextClassTitle = "Estado y recomposicion",
            classPlan = listOf(
                CourseClassUiModel("Fundamentos de Kotlin", isReached = true),
                CourseClassUiModel("Sintaxis, funciones y colecciones", isMainClass = false, isReached = true),
                CourseClassUiModel("Android Compose desde cero", isReached = true),
                CourseClassUiModel("Estado y recomposicion", isMainClass = false),
                CourseClassUiModel("ViewModel y UI state"),
                CourseClassUiModel("Navegacion entre pantallas", isMainClass = false),
                CourseClassUiModel("Componentes reutilizables")
            ),
            technologyText = "Java",
            technologyIcon = R.drawable.badge_language_java
        ),
        CourseCatalogCardUiModel(
            id = "clean-architecture",
            image = R.drawable.image_course_architecture_seeder,
            title = "Arquitectura limpia en Android",
            authorName = "Carlos Dev",
            description = "Organiza casos de uso, repositorios y modelos UI para que tus features escalen sin volverse inmanejables.",
            formattedPrice = "39.99 EUR",
            currentParticipants = 10,
            maxParticipants = 10,
            status = CourseCatalogStatus.Full,
            nextClassStartsIn = "04:40:00",
            nextClassTitle = "Casos de uso y contratos",
            classPlan = listOf(
                CourseClassUiModel("Capas y responsabilidades", isReached = true),
                CourseClassUiModel("Modelos de dominio", isMainClass = false, isReached = true),
                CourseClassUiModel("Casos de uso y contratos"),
                CourseClassUiModel("Repositorios y datasources", isMainClass = false),
                CourseClassUiModel("Mappers entre capas"),
                CourseClassUiModel("Testing de arquitectura", isMainClass = false)
            ),
            technologyText = "Kotlin",
            technologyIcon = R.drawable.badge_language_java
        ),
        CourseCatalogCardUiModel(
            id = "frontend-fundamentals",
            image = R.drawable.image_course_frontend_seeder,
            title = "Fundamentos frontend",
            authorName = "Ana Garcia",
            description = "Refuerza HTML, CSS y JavaScript con ejercicios progresivos orientados a crear interfaces limpias.",
            formattedPrice = "19.99 EUR",
            currentParticipants = 4,
            maxParticipants = 10,
            status = CourseCatalogStatus.Available,
            nextClassStartsIn = "01:05:00",
            nextClassTitle = "Layout responsive",
            classPlan = listOf(
                CourseClassUiModel("HTML semantico", isReached = true),
                CourseClassUiModel("Etiquetas y accesibilidad", isMainClass = false, isReached = true),
                CourseClassUiModel("CSS moderno", isReached = true),
                CourseClassUiModel("Layout responsive"),
                CourseClassUiModel("JavaScript para UI", isMainClass = false),
                CourseClassUiModel("Proyecto final")
            ),
            technologyText = "JavaScript",
            technologyIcon = R.drawable.badge_language_javascript
        )
    )
}
