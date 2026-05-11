package com.mentormindapp.mentormind.data.mapper.common

import com.mentormindapp.mentormind.data.remote.dto.common.UserSummaryResponseDto
import com.mentormindapp.mentormind.domain.model.User
import com.mentormindapp.mentormind.domain.model.UserRole

fun UserSummaryResponseDto.toDomain(): User {
    return User(
        id = id,
        username = username,
        email = email,
        imageUrl = imageUrl,
        description = description,
        role = role.toUserRole(),
        isActive = isActive
    )
}

fun String?.toUserRole(): UserRole {
    return when (this?.uppercase()) {
        "TEACHER", "PROFESSOR" -> UserRole.TEACHER
        else -> UserRole.STUDENT
    }
}
