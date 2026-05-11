package com.mentormindapp.mentormind.ui.components.feedPostCard

import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel

data class FeedPostUi(
    val id: Long = 0L,
    val authorId: Long = 0L,
    val author: String,
    val role: FeedAuthorRole,
    val timeAgo: String,
    val content: String,
    val imageRes: Int,
    val avatarRes: Int,
    val categoryLabel: String? = null,
    val commentsCount: Int,
    val starsCount: Int,
    val isCourseAnnouncement: Boolean = false,
    val coursePlan: List<CourseClassUiModel> = emptyList(),
    val detailComments: List<FeedPostCommentUi> = emptyList()
)

data class FeedPostCommentUi(
    val authorName: String,
    val timeAgo: String,
    val body: String,
    val avatarRes: Int
)
