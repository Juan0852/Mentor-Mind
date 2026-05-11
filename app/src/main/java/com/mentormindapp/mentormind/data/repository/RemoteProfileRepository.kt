package com.mentormindapp.mentormind.data.repository

import com.mentormindapp.mentormind.data.mapper.profile.toDomain
import com.mentormindapp.mentormind.data.remote.api.ProfileApi
import com.mentormindapp.mentormind.data.remote.dto.profile.FriendshipRequestDto
import com.mentormindapp.mentormind.data.remote.dto.profile.UpdateProfileRequestDto
import com.mentormindapp.mentormind.data.remote.safeNetworkCall
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Profile
import com.mentormindapp.mentormind.domain.model.ProfilePostSummary
import com.mentormindapp.mentormind.domain.model.User
import com.mentormindapp.mentormind.domain.model.map
import com.mentormindapp.mentormind.domain.repository.ProfileRepository

class RemoteProfileRepository(
    private val profileApi: ProfileApi
) : ProfileRepository {

    override suspend fun getMyProfile(): AppResult<Profile> {
        return safeNetworkCall { profileApi.getMyProfile() }.map { it.toDomain() }
    }

    override suspend fun updateMyProfile(
        username: String?,
        imageUrl: String?,
        description: String?,
        programmingLanguages: List<String>?
    ): AppResult<Profile> {
        return safeNetworkCall {
            profileApi.updateMyProfile(
                UpdateProfileRequestDto(
                    username = username,
                    imageUrl = imageUrl,
                    description = description,
                    programmingLanguages = programmingLanguages
                )
            )
        }.map { it.toDomain() }
    }

    override suspend fun getPublicProfile(userId: Long): AppResult<Profile> {
        return safeNetworkCall { profileApi.getPublicProfile(userId) }.map { it.toDomain() }
    }

    override suspend fun getMyFriends(): AppResult<List<User>> {
        return safeNetworkCall { profileApi.getMyFriends() }
            .map { friends -> friends.map { it.toDomain() } }
    }

    override suspend fun getUserFriends(userId: Long): AppResult<List<User>> {
        return safeNetworkCall { profileApi.getUserFriends(userId) }
            .map { friends -> friends.map { it.toDomain() } }
    }

    override suspend fun requestFriendship(targetUserId: Long): AppResult<User> {
        return safeNetworkCall {
            profileApi.requestFriendship(FriendshipRequestDto(targetUserId = targetUserId))
        }.map { it.toDomain() }
    }

    override suspend fun getUserPosts(userId: Long): AppResult<List<ProfilePostSummary>> {
        return safeNetworkCall { profileApi.getUserPosts(userId) }
            .map { response -> response.posts.map { it.toDomain() } }
    }
}
