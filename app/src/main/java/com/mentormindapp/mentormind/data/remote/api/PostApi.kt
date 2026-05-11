package com.mentormindapp.mentormind.data.remote.api

import com.mentormindapp.mentormind.data.remote.dto.post.CreatePostRequestDto
import com.mentormindapp.mentormind.data.remote.dto.post.PostCommentRequestDto
import com.mentormindapp.mentormind.data.remote.dto.post.PostCommentResponseDto
import com.mentormindapp.mentormind.data.remote.dto.post.PostResponseDto
import com.mentormindapp.mentormind.data.remote.dto.post.PostSummaryResponseDto
import com.mentormindapp.mentormind.data.remote.dto.post.UpdatePostRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface PostApi {

    @GET("posts")
    suspend fun getPosts(
        @Query("filter") filter: String? = null,
        @Query("page") page: Int? = null,
        @Query("size") size: Int? = null
    ): Response<List<PostSummaryResponseDto>>

    @GET("posts/{postId}")
    suspend fun getPost(
        @Path("postId") postId: Long
    ): Response<PostResponseDto>

    @POST("posts")
    suspend fun createPost(
        @Body request: CreatePostRequestDto
    ): Response<PostResponseDto>

    @PATCH("posts/{postId}")
    suspend fun updatePost(
        @Path("postId") postId: Long,
        @Body request: UpdatePostRequestDto
    ): Response<PostResponseDto>

    @DELETE("posts/{postId}")
    suspend fun deletePost(
        @Path("postId") postId: Long
    ): Response<Unit>

    @POST("posts/{postId}/comments")
    suspend fun createComment(
        @Path("postId") postId: Long,
        @Body request: PostCommentRequestDto
    ): Response<PostCommentResponseDto>

    @POST("posts/{postId}/stars")
    suspend fun starPost(
        @Path("postId") postId: Long
    ): Response<PostResponseDto>

    @DELETE("posts/{postId}/stars")
    suspend fun unstarPost(
        @Path("postId") postId: Long
    ): Response<PostResponseDto>

    @POST("posts/{postId}/reports")
    suspend fun reportPost(
        @Path("postId") postId: Long
    ): Response<Unit>

    @GET("posts/users/{userId}")
    suspend fun getPostsByUser(
        @Path("userId") userId: Long
    ): Response<List<PostSummaryResponseDto>>
}
