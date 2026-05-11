package com.mentormindapp.mentormind.domain.repository

import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Post
import com.mentormindapp.mentormind.domain.model.PostCategory

interface PostRepository {
    suspend fun getPosts(filter: String? = null, page: Int? = null, size: Int? = null): AppResult<List<Post>>
    suspend fun getPost(postId: Long): AppResult<Post>
    suspend fun createCommunityPost(
        title: String?,
        body: String,
        imageUrl: String?,
        category: PostCategory
    ): AppResult<Post>
    suspend fun updatePost(postId: Long, title: String?, body: String?, imageUrl: String?, category: PostCategory?): AppResult<Post>
    suspend fun deletePost(postId: Long): AppResult<Unit>
    suspend fun createComment(postId: Long, body: String): AppResult<Post>
    suspend fun starPost(postId: Long): AppResult<Post>
    suspend fun unstarPost(postId: Long): AppResult<Post>
    suspend fun reportPost(postId: Long, reason: String = "", details: String? = null): AppResult<Unit>
    suspend fun getPostsByUser(userId: Long): AppResult<List<Post>>
}
