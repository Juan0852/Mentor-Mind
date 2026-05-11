package com.mentormindapp.mentormind.ui.screens.messages

import androidx.annotation.DrawableRes

data class CourseMessageUiModel(
    val id: String,
    val authorName: String,
    val body: String,
    val timeLabel: String,
    @param:DrawableRes val avatarRes: Int,
    val isMine: Boolean = false,
    val isAuthorTeacher: Boolean = false,
    val isPinned: Boolean = false
)
