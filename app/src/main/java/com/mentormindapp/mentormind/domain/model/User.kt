package com.mentormindapp.mentormind.domain.model

data class User(
    val id: Long,
    val username: String,
    val email: String? = null,
    val imageUrl: String? = null,
    val description: String? = null,
    val role: UserRole,
    val isActive: Boolean = true
)
