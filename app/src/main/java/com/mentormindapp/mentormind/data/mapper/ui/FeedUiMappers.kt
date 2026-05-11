package com.mentormindapp.mentormind.data.mapper.ui

import com.mentormindapp.mentormind.domain.model.Post
import com.mentormindapp.mentormind.domain.model.PostCategory
import com.mentormindapp.mentormind.domain.model.PostComment
import com.mentormindapp.mentormind.domain.model.PostType
import com.mentormindapp.mentormind.domain.model.UserRole
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedAuthorRole
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedPostCommentUi
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedPostUi

fun Post.toFeedPostUi(): FeedPostUi {
    return FeedPostUi(
        id = id,
        authorId = author.id,
        author = author.username,
        role = author.role.toFeedAuthorRole(),
        timeAgo = createdAt.toTimeLabel(),
        content = body,
        imageRes = UiFallbackResources.feedImage(course),
        avatarRes = UiFallbackResources.avatar(),
        categoryLabel = category?.toUiLabel(),
        commentsCount = commentsCount,
        starsCount = starsCount,
        isCourseAnnouncement = type == PostType.COURSE_ANNOUNCEMENT,
        coursePlan = course?.classes?.toCourseClassUiModels().orEmpty(),
        detailComments = comments.map { it.toFeedPostCommentUi() }
    )
}

fun PostComment.toFeedPostCommentUi(): FeedPostCommentUi {
    return FeedPostCommentUi(
        authorName = author.username,
        timeAgo = createdAt.toTimeLabel(),
        body = body,
        avatarRes = UiFallbackResources.avatar()
    )
}

fun UserRole.toFeedAuthorRole(): FeedAuthorRole {
    return when (this) {
        UserRole.TEACHER -> FeedAuthorRole.TEACHER
        UserRole.STUDENT -> FeedAuthorRole.STUDENT
    }
}

fun PostCategory.toUiLabel(): String {
    return when (this) {
        PostCategory.GENERAL -> "General"
        PostCategory.ACHIEVEMENT -> "Logro"
        PostCategory.QUESTION -> "Pregunta"
        PostCategory.PROJECT -> "Proyecto"
        PostCategory.RESOURCE -> "Recurso"
    }
}

fun String.toTimeLabel(): String {
    return takeIf { it.isNotBlank() } ?: "Ahora"
}
