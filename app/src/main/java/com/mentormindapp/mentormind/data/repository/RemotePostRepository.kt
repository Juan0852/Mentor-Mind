package com.mentormindapp.mentormind.data.repository

import com.mentormindapp.mentormind.data.mapper.post.toDomain
import com.mentormindapp.mentormind.data.mapper.post.toRemoteValue
import com.mentormindapp.mentormind.data.remote.api.PostApi
import com.mentormindapp.mentormind.data.remote.dto.post.CreatePostReportRequestDto
import com.mentormindapp.mentormind.data.remote.dto.post.CreatePostRequestDto
import com.mentormindapp.mentormind.data.remote.dto.post.PostCommentRequestDto
import com.mentormindapp.mentormind.data.remote.dto.post.UpdatePostRequestDto
import com.mentormindapp.mentormind.data.remote.safeEmptyNetworkCall
import com.mentormindapp.mentormind.data.remote.safeNetworkCall
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Post
import com.mentormindapp.mentormind.domain.model.PostCategory
import com.mentormindapp.mentormind.domain.model.map
import com.mentormindapp.mentormind.domain.repository.PostRepository

class RemotePostRepository(
    private val postApi: PostApi
) : PostRepository {

    override suspend fun getPosts(filter: String?, page: Int?, size: Int?): AppResult<List<Post>> {
        return safeNetworkCall { postApi.getPosts(filter = filter, page = page, size = size) }
            .map { pageDto -> pageDto.content.map { it.toDomain() } }
    }

    override suspend fun getPost(postId: Long): AppResult<Post> {
        return safeNetworkCall { postApi.getPost(postId) }.map { it.toDomain() }
    }

    override suspend fun createCommunityPost(
        title: String?,
        body: String,
        imageUrl: String?,
        category: PostCategory
    ): AppResult<Post> {
        return safeNetworkCall {
            postApi.createPost(
                CreatePostRequestDto(
                    title = title ?: "",
                    description = body,
                    imageUrl = imageUrl,
                    category = category.toRemoteValue(),
                    postType = "COMMUNITY_POST"
                )
            )
        }.map { it.toDomain() }
    }

    override suspend fun updatePost(
        postId: Long,
        title: String?,
        body: String?,
        imageUrl: String?,
        category: PostCategory?
    ): AppResult<Post> {
        return safeNetworkCall {
            postApi.updatePost(
                postId = postId,
                request = UpdatePostRequestDto(
                    title = title,
                    description = body,
                    imageUrl = imageUrl,
                    category = category?.toRemoteValue()
                )
            )
        }.map { it.toDomain() }
    }

    override suspend fun deletePost(postId: Long): AppResult<Unit> {
        return safeNetworkCall { postApi.deletePost(postId) }.map { }
    }

    override suspend fun createComment(postId: Long, body: String): AppResult<Post> {
        return when (val result = safeNetworkCall {
            postApi.createComment(postId = postId, request = PostCommentRequestDto(content = body))
        }) {
            is AppResult.Error -> result
            is AppResult.Success -> getPost(postId)
        }
    }

    override suspend fun starPost(postId: Long): AppResult<Post> {
        return safeNetworkCall { postApi.starPost(postId) }.let { getPost(postId) }
    }

    override suspend fun unstarPost(postId: Long): AppResult<Post> {
        return getPost(postId)
    }

    override suspend fun reportPost(postId: Long, reason: String, details: String?): AppResult<Unit> {
        return safeNetworkCall {
            postApi.reportPost(postId, CreatePostReportRequestDto(reason = reason, details = details))
        }.map { }
    }

    override suspend fun getPostsByUser(userId: Long): AppResult<List<Post>> {
        return safeNetworkCall { postApi.getPostsByAuthor(userId) }
            .map { posts -> posts.map { it.toDomain() } }
    }
}
