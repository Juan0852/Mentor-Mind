package com.mentormindapp.mentormind.domain.model

data class Post(
    val id: Long,
    val author: User,
    val type: PostType,
    val category: PostCategory?,
    val title: String? = null,
    val body: String,
    val imageUrl: String? = null,
    val course: Course? = null,
    val commentsCount: Int,
    val starsCount: Int,
    val isStarredByMe: Boolean = false,
    val createdAt: String,
    val comments: List<PostComment> = emptyList()
)

data class PostComment(
    val id: Long,
    val author: User,
    val body: String,
    val createdAt: String
)

enum class PostType {
    COMMUNITY_POST,
    COURSE_ANNOUNCEMENT
}

enum class PostCategory {
    GENERAL,
    ACHIEVEMENT,
    QUESTION,
    PROJECT,
    RESOURCE
}
