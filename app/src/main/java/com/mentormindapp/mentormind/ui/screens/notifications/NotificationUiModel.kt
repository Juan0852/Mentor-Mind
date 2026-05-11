package com.mentormindapp.mentormind.ui.screens.notifications

data class NotificationUiModel(
    val id: Long,
    val title: String,
    val body: String,
    val timeLabel: String,
    val type: NotificationType,
    val isRead: Boolean = false,
    val relatedResourceId: String? = null
)

enum class NotificationType(val label: String) {
    STAR("Estrella"),
    COMMENT("Comentario"),
    COURSE_ENROLLMENT("Inscripción"),
    FRIEND_REQUEST("Solicitud de amistad"),
    COURSE_REMINDER("Recordatorio de clase"),
    MENTION("Mención")
}