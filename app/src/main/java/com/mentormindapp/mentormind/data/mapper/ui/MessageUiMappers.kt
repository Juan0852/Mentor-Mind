package com.mentormindapp.mentormind.data.mapper.ui

import com.mentormindapp.mentormind.domain.model.Message
import com.mentormindapp.mentormind.domain.model.UserRole
import com.mentormindapp.mentormind.ui.screens.messages.CourseMessageUiModel

fun Message.toCourseMessageUiModel(): CourseMessageUiModel {
    val isTeacher = author.role == UserRole.TEACHER
    return CourseMessageUiModel(
        id = id.toString(),
        authorName = author.username,
        body = body,
        timeLabel = createdAt.toTimeLabel(),
        avatarRes = UiFallbackResources.messageAvatar(isTeacher),
        isMine = isMine,
        isAuthorTeacher = isTeacher,
        isPinned = isPinned
    )
}
