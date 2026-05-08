package com.mentormindapp.mentormind.ui.components.feedPostCard

data class FeedPostUi(
    val author: String,
    val role: FeedAuthorRole,
    val timeAgo: String,
    val content: String,
    val imageRes: Int,
    val avatarRes: Int,
    val commentsCount: Int,
    val starsCount: Int,
    val isCourseAnnouncement: Boolean = false
)
