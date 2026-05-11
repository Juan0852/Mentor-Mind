package com.mentormindapp.mentormind.domain.model

data class Course(
    val id: Long,
    val title: String,
    val description: String,
    val imageUrl: String?,
    val price: Double,
    val maxParticipants: Int,
    val currentParticipants: Int,
    val teacher: User,
    val status: CourseStatus,
    val classes: List<CourseClass>,
    val nextClass: CourseClass? = null
)

data class CourseClass(
    val id: Long? = null,
    val title: String,
    val runDay: RunDay,
    val startTime: String,
    val endTime: String,
    val type: CourseClassType,
    val orderIndex: Int,
    val description: String? = null
)

enum class CourseStatus {
    AVAILABLE,
    FULL,
    ENROLLED,
    OWNER
}

enum class CourseClassType {
    PRIMARY,
    SECONDARY
}

enum class RunDay {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY
}
