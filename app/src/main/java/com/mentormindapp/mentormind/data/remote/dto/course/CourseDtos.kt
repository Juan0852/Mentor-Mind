package com.mentormindapp.mentormind.data.remote.dto.course

import com.mentormindapp.mentormind.data.remote.dto.common.UserSummaryResponseDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateCourseRequestDto(
    val title: String,
    val description: String,
    @SerialName("imageUrl")
    val imageUrl: String? = null,
    val price: Double,
    val maxParticipants: Int,
    val classes: List<CourseClassRequestDto>
)

@Serializable
data class CourseResponseDto(
    val id: Long,
    val title: String,
    val description: String,
    @SerialName("imageUrl")
    val imageUrl: String? = null,
    val price: Double,
    val maxParticipants: Int,
    @SerialName("enrollmentCount")
    val currentParticipants: Int = 0,
    val teacher: UserSummaryResponseDto,
    @SerialName("state")
    val status: String? = null,
    val classes: List<CourseClassResponseDto> = emptyList(),
    val nextClass: CourseClassResponseDto? = null,
    @SerialName("nextClassStart")
    val nextClassStart: String? = null,
    @SerialName("nextClassTitle")
    val nextClassTitle: String? = null,
    @SerialName("createdAt")
    val createdAt: String? = null,
    @SerialName("updatedAt")
    val updatedAt: String? = null
)

@Serializable
data class CourseSummaryResponseDto(
    val id: Long,
    val title: String,
    val description: String? = null,
    @SerialName("imageUrl")
    val imageUrl: String? = null,
    val price: Double,
    val maxParticipants: Int? = null,
    @SerialName("enrollmentCount")
    val currentParticipants: Int = 0,
    val teacher: UserSummaryResponseDto,
    @SerialName("state")
    val status: String? = null,
    val nextClass: CourseClassResponseDto? = null,
    @SerialName("nextClassStart")
    val nextClassStart: String? = null,
    @SerialName("nextClassTitle")
    val nextClassTitle: String? = null
)

@Serializable
data class CourseClassRequestDto(
    val title: String,
    val runDay: String,
    val startTime: String,
    val endTime: String,
    val classType: String,
    val orderIndex: Int,
    val description: String? = null
)

@Serializable
data class CourseClassResponseDto(
    val id: Long? = null,
    val title: String,
    val runDay: String,
    val startTime: String,
    val endTime: String,
    val classType: String,
    val orderIndex: Int,
    val description: String? = null
)
