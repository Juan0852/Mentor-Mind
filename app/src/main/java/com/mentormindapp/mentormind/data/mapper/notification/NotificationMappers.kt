package com.mentormindapp.mentormind.data.mapper.notification

import com.mentormindapp.mentormind.data.remote.dto.notification.NotificationResponseDto
import com.mentormindapp.mentormind.domain.model.Notification
import com.mentormindapp.mentormind.domain.model.NotificationType
import com.mentormindapp.mentormind.domain.model.RelatedResource
import com.mentormindapp.mentormind.domain.model.RelatedResourceType

fun NotificationResponseDto.toDomain(): Notification {
    return Notification(
        id = id,
        title = title,
        body = body,
        type = type.toNotificationType(),
        relatedResource = referenceId?.let { refId ->
            RelatedResource(
                id = refId.toString(),
                type = type.toRelatedResourceType()
            )
        },
        isRead = isRead,
        createdAt = createdAt
    )
}

fun String?.toNotificationType(): NotificationType {
    return when (this?.uppercase()) {
        "COMMENT" -> NotificationType.COMMENT
        "COURSE_ENROLLMENT" -> NotificationType.COURSE_ENROLLMENT
        "FRIEND_REQUEST" -> NotificationType.FRIEND_REQUEST
        "COURSE_REMINDER" -> NotificationType.COURSE_REMINDER
        "MENTION" -> NotificationType.MENTION
        else -> NotificationType.STAR
    }
}

fun String?.toRelatedResourceType(): RelatedResourceType {
    return when (this?.uppercase()) {
        "COURSE" -> RelatedResourceType.COURSE
        "COURSE_ENROLLMENT" -> RelatedResourceType.COURSE
        "COURSE_ROOM", "MESSAGE_ROOM" -> RelatedResourceType.COURSE_ROOM
        "FRIEND_REQUEST" -> RelatedResourceType.USER
        "USER", "PROFILE" -> RelatedResourceType.USER
        else -> RelatedResourceType.POST
    }
}
