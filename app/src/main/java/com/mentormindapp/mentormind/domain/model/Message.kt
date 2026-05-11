package com.mentormindapp.mentormind.domain.model

data class CourseRoom(
    val courseId: Long,
    val title: String,
    val participantsCount: Int,
    val teacher: User,
    val messages: List<Message>,
    val pinnedMessages: List<Message> = emptyList()
)

data class Message(
    val id: Long,
    val author: User,
    val body: String,
    val createdAt: String,
    val isMine: Boolean,
    val isPinned: Boolean = false,
    val deletedForMe: Boolean = false,
    val deletedForEveryone: Boolean = false
)
