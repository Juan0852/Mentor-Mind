package com.mentormindapp.mentormind.ui.screens.messages.seeders

import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.screens.messages.CourseMessageUiModel

object MessagesSeeders {

    fun courseTitle(courseId: String): String = when (courseId) {
        "android-compose" -> "Android Compose desde cero"
        "clean-architecture" -> "Arquitectura limpia en Android"
        "frontend-fundamentals" -> "Fundamentos frontend"
        else -> "Sala del curso"
    }

    fun participantsLabel(courseId: String): String = when (courseId) {
        "android-compose" -> "8 estudiantes y 1 profesor"
        "clean-architecture" -> "6 estudiantes y 1 profesor"
        "frontend-fundamentals" -> "10 estudiantes y 1 profesora"
        else -> "Estudiantes y profesor"
    }

    fun sampleMessages(courseId: String): List<CourseMessageUiModel> = when (courseId) {
        "clean-architecture" -> cleanArchitectureMessages
        "frontend-fundamentals" -> frontendMessages
        else -> composeMessages
    }

    private val composeMessages = listOf(
        CourseMessageUiModel(
            id = "compose-1",
            authorName = "MentorMind Team",
            body = "Hoy revisamos estado, recomposicion y como partir componentes sin sufrir.",
            timeLabel = "09:10",
            avatarRes = R.drawable.mentor_mind_logo_recortado,
            isAuthorTeacher = true
        ),
        CourseMessageUiModel(
            id = "compose-2",
            authorName = "Laura",
            body = "Puedo compartir mi pantalla al final? Tengo una duda con rememberSaveable.",
            timeLabel = "09:18",
            avatarRes = R.drawable.image_product
        ),
        CourseMessageUiModel(
            id = "compose-3",
            authorName = "Tu",
            body = "Me apunto a esa duda, tambien me esta pasando con el preview.",
            timeLabel = "09:20",
            avatarRes = R.drawable.image_product,
            isMine = true
        )
    )

    private val cleanArchitectureMessages = listOf(
        CourseMessageUiModel(
            id = "architecture-1",
            authorName = "Carlos Dev",
            body = "Traigan una feature pequena para mapear capas en clase.",
            timeLabel = "12:04",
            avatarRes = R.drawable.mentor_mind_logo_recortado,
            isAuthorTeacher = true
        ),
        CourseMessageUiModel(
            id = "architecture-2",
            authorName = "Marta",
            body = "Voy a usar el flujo de login, creo que se entiende bien para separar casos de uso.",
            timeLabel = "12:11",
            avatarRes = R.drawable.image_product
        )
    )

    private val frontendMessages = listOf(
        CourseMessageUiModel(
            id = "frontend-1",
            authorName = "Ana Garcia",
            body = "El reto de hoy es reconstruir una card responsive sin romper el contenido.",
            timeLabel = "16:30",
            avatarRes = R.drawable.mentor_mind_logo_recortado,
            isAuthorTeacher = true
        ),
        CourseMessageUiModel(
            id = "frontend-2",
            authorName = "Tu",
            body = "Perfecto, quiero practicar grid y estados hover.",
            timeLabel = "16:32",
            avatarRes = R.drawable.image_product,
            isMine = true
        )
    )
}