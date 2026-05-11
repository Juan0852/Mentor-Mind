package com.mentormindapp.mentormind.data.remote.dto.common

import kotlinx.serialization.Serializable

@Serializable
data class PageDto<T>(
    val content: List<T>,
    val totalElements: Int = 0,
    val totalPages: Int = 0,
    val last: Boolean = true,
    val first: Boolean = true,
    val empty: Boolean = true
)

@Serializable
data class ApiMessageResponseDto(
    val message: String? = null
)
