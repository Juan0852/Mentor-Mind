package com.mentormindapp.mentormind.data.mapper.ui

import com.mentormindapp.mentormind.domain.model.Notification
import com.mentormindapp.mentormind.domain.model.NotificationType
import com.mentormindapp.mentormind.ui.screens.notifications.NotificationUiModel
import com.mentormindapp.mentormind.ui.screens.notifications.NotificationType as UiNotificationType

fun Notification.toNotificationUiModel(): NotificationUiModel {
    return NotificationUiModel(
        id = id,
        title = title,
        body = body,
        timeLabel = createdAt.toTimeLabel(),
        type = type.toUiNotificationType(),
        isRead = isRead,
        relatedResourceId = relatedResource?.id
    )
}

private fun NotificationType.toUiNotificationType(): UiNotificationType {
    return when (this) {
        NotificationType.STAR -> UiNotificationType.STAR
        NotificationType.COMMENT -> UiNotificationType.COMMENT
        NotificationType.COURSE_ENROLLMENT -> UiNotificationType.COURSE_ENROLLMENT
        NotificationType.FRIEND_REQUEST -> UiNotificationType.FRIEND_REQUEST
        NotificationType.COURSE_REMINDER -> UiNotificationType.COURSE_REMINDER
        NotificationType.MENTION -> UiNotificationType.MENTION
    }
}
