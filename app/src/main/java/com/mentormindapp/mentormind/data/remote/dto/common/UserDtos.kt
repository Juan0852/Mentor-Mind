package com.mentormindapp.mentormind.data.remote.dto.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserSummaryResponseDto(
    val id: Long,
    val username: String,
    val email: String? = null,
    @SerialName("profileImageUrl")
    val imageUrl: String? = null,
    val description: String? = null,
    @SerialName("rol")
    val role: String,
    val isActive: Boolean = true
)
