package com.mentormindapp.mentormind.domain.repository

import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Profile
import com.mentormindapp.mentormind.domain.model.ProfilePostSummary
import com.mentormindapp.mentormind.domain.model.User

interface ProfileRepository {
    suspend fun getMyProfile(): AppResult<Profile>
    suspend fun updateMyProfile(
        username: String? = null,
        imageUrl: String? = null,
        description: String? = null,
        programmingLanguages: List<String>? = null
    ): AppResult<Profile>
    suspend fun getPublicProfile(userId: Long): AppResult<Profile>
    suspend fun getMyFriends(): AppResult<List<User>>
    suspend fun getUserFriends(userId: Long): AppResult<List<User>>
    suspend fun requestFriendship(targetUserId: Long): AppResult<User>
    suspend fun getUserPosts(userId: Long): AppResult<List<ProfilePostSummary>>
}
