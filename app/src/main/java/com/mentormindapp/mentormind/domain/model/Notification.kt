package com.mentormindapp.mentormind.domain.model

data class Notification(
    val id: Long,
    val title: String,
    val body: String,
    val type: NotificationType,
    val relatedResource: RelatedResource?,
    val isRead: Boolean,
    val createdAt: String
)

data class RelatedResource(
    val id: String,
    val type: RelatedResourceType
)

enum class NotificationType {
    STAR,
    COMMENT,
    COURSE_ENROLLMENT,
    FRIEND_REQUEST,
    COURSE_REMINDER,
    MENTION
}

enum class RelatedResourceType {
    POST,
    COURSE,
    COURSE_ROOM,
    USER
}
