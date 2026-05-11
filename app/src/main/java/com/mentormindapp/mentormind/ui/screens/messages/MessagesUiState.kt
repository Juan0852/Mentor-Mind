package com.mentormindapp.mentormind.ui.screens.messages

data class MessagesUiState(
    val courseId: String,
    val courseTitle: String,
    val participantsLabel: String,
    val messages: List<CourseMessageUiModel>,
    val pinnedMessageIds: Set<String> = emptySet(),
    val isLoading: Boolean = false,
    val error: String? = null
) {
    val pinnedMessages: List<CourseMessageUiModel>
        get() = messages.filter { pinnedMessageIds.contains(it.id) || it.isPinned }

    val unpinnedMessages: List<CourseMessageUiModel>
        get() = messages.filterNot { pinnedMessageIds.contains(it.id) || it.isPinned }
}
