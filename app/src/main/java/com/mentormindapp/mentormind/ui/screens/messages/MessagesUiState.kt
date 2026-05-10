package com.mentormindapp.mentormind.ui.screens.messages

data class MessagesUiState(
    val courseId: String,
    val courseTitle: String,
    val participantsLabel: String,
    val messages: List<CourseMessageUiModel>,
    val pinnedMessageIds: Set<String> = emptySet()
)
