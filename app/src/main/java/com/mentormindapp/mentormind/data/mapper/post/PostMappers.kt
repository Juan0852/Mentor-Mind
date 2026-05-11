package com.mentormindapp.mentormind.data.mapper.post

import com.mentormindapp.mentormind.data.mapper.common.toDomain
import com.mentormindapp.mentormind.data.mapper.course.toDomain
import com.mentormindapp.mentormind.data.remote.dto.post.PostCommentResponseDto
import com.mentormindapp.mentormind.data.remote.dto.post.PostResponseDto
import com.mentormindapp.mentormind.data.remote.dto.post.PostSummaryResponseDto
import com.mentormindapp.mentormind.domain.model.Post
import com.mentormindapp.mentormind.domain.model.PostCategory
import com.mentormindapp.mentormind.domain.model.PostComment
import com.mentormindapp.mentormind.domain.model.PostType
import com.mentormindapp.mentormind.domain.model.ProfilePostSummary

fun PostResponseDto.toDomain(): Post {
    return Post(
        id = id,
        author = author.toDomain(),
        type = postType.toPostType(),
        category = category.toPostCategory(),
        title = title,
        body = description,
        imageUrl = imageUrl,
        course = course?.toDomain(),
        commentsCount = commentsCount,
        starsCount = starsCount,
        isStarredByMe = false,
        createdAt = createdAt,
        comments = emptyList()
    )
}

fun PostSummaryResponseDto.toDomain(): Post {
    return Post(
        id = id,
        author = author.toDomain(),
        type = postType.toPostType(),
        category = category.toPostCategory(),
        title = title,
        body = description,
        imageUrl = imageUrl,
        course = course?.toDomain(),
        commentsCount = commentsCount,
        starsCount = starsCount,
        isStarredByMe = false,
        createdAt = createdAt
    )
}

fun PostCommentResponseDto.toDomain(): PostComment {
    return PostComment(
        id = id,
        author = author.toDomain(),
        body = content,
        createdAt = createdAt
    )
}

fun PostSummaryResponseDto.toProfilePostSummary(): ProfilePostSummary {
    return ProfilePostSummary(
        id = id,
        title = title ?: "",
        type = postType.toPostType(),
        category = category.toPostCategory(),
        starsCount = starsCount
    )
}

fun String?.toPostType(): PostType {
    return when (this?.uppercase()) {
        "COURSE_ANNOUNCEMENT" -> PostType.COURSE_ANNOUNCEMENT
        else -> PostType.COMMUNITY_POST
    }
}

fun String?.toPostCategory(): PostCategory? {
    return when (this?.uppercase()) {
        "GENERAL" -> PostCategory.GENERAL
        "ACHIEVEMENT" -> PostCategory.ACHIEVEMENT
        "QUESTION" -> PostCategory.QUESTION
        "PROJECT" -> PostCategory.PROJECT
        "RESOURCE" -> PostCategory.RESOURCE
        else -> null
    }
}
