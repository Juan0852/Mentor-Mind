package com.mentormindapp.mentormind.data.remote.api

import com.mentormindapp.mentormind.data.remote.dto.common.ApiMessageResponseDto
import com.mentormindapp.mentormind.data.remote.dto.profile.FriendResponseDto
import com.mentormindapp.mentormind.data.remote.dto.profile.ProfileResponseDto
import com.mentormindapp.mentormind.data.remote.dto.profile.UpdateProfileRequestDto
import com.mentormindapp.mentormind.data.remote.dto.profile.UserPostsResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface ProfileApi {

    @GET("users/me")
    suspend fun getMyProfile(): Response<ProfileResponseDto>

    @PATCH("users/me")
    suspend fun updateMyProfile(
        @Body request: UpdateProfileRequestDto
    ): Response<ProfileResponseDto>

    @PATCH("users/me/deactivate")
    suspend fun deactivateAccount(): Response<ApiMessageResponseDto>

    @GET("users/{userId}")
    suspend fun getPublicProfile(
        @Path("userId") userId: Long
    ): Response<ProfileResponseDto>

    @GET("friendships/me/friends")
    suspend fun getMyFriends(): Response<List<FriendResponseDto>>

    @GET("friendships/users/{userId}/friends")
    suspend fun getUserFriends(
        @Path("userId") userId: Long
    ): Response<List<FriendResponseDto>>

    @POST("friendships/{userId}")
    suspend fun requestFriendship(
        @Path("userId") userId: Long
    ): Response<FriendResponseDto>

    @GET("posts/author/{userId}")
    suspend fun getUserPosts(
        @Path("userId") userId: Long
    ): Response<List<com.mentormindapp.mentormind.data.remote.dto.post.PostSummaryResponseDto>>
}
