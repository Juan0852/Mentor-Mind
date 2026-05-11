package com.mentormindapp.mentormind.ui.screens.notifications.seeders

import com.mentormindapp.mentormind.ui.screens.notifications.NotificationType
import com.mentormindapp.mentormind.ui.screens.notifications.NotificationUiModel

object NotificationsSeeders {

    val loaded = listOf(
        NotificationUiModel(
            id = 1,
            title = "Nueva estrella",
            body = "Carlos Dev le dio una estrella a tu post \"Mi primer flujo MVVM completo\".",
            timeLabel = "Hace 5 min",
            type = NotificationType.STAR,
            isRead = false,
            relatedResourceId = "post-1"
        ),
        NotificationUiModel(
            id = 2,
            title = "Nuevo comentario",
            body = "Laura comentó en tu curso \"Android Compose desde cero\".",
            timeLabel = "Hace 20 min",
            type = NotificationType.COMMENT,
            isRead = false,
            relatedResourceId = "post-2"
        ),
        NotificationUiModel(
            id = 3,
            title = "Inscripción a curso",
            body = "Marta se inscribió en tu curso \"Arquitectura limpia en Android\".",
            timeLabel = "Hace 1 hora",
            type = NotificationType.COURSE_ENROLLMENT,
            isRead = false,
            relatedResourceId = "course-1"
        ),
        NotificationUiModel(
            id = 4,
            title = "Solicitud de amistad",
            body = "Ana Garcia quiere ser tu amiga.",
            timeLabel = "Hace 3 horas",
            type = NotificationType.FRIEND_REQUEST,
            isRead = true,
            relatedResourceId = "user-5"
        ),
        NotificationUiModel(
            id = 5,
            title = "Recordatorio de clase",
            body = "\"Android Compose desde cero\" empieza en 30 minutos.",
            timeLabel = "Ayer",
            type = NotificationType.COURSE_REMINDER,
            isRead = true,
            relatedResourceId = "course-1"
        ),
        NotificationUiModel(
            id = 6,
            title = "Te mencionaron",
            body = "Mateo API te mencionó en un comentario.",
            timeLabel = "Hace 2 días",
            type = NotificationType.MENTION,
            isRead = true,
            relatedResourceId = "post-3"
        )
    )
}