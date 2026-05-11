package com.mentormindapp.mentormind.data.mapper.course

import com.mentormindapp.mentormind.data.remote.dto.course.CourseClassRequestDto
import com.mentormindapp.mentormind.domain.model.CourseClass
import com.mentormindapp.mentormind.domain.model.CourseClassType
import com.mentormindapp.mentormind.domain.model.RunDay

fun CourseClass.toRequestDto(): CourseClassRequestDto {
    return CourseClassRequestDto(
        title = title,
        runDay = runDay.toRemoteValue(),
        startTime = startTime,
        endTime = endTime,
        classType = type.toRemoteValue(),
        orderIndex = orderIndex,
        description = description
    )
}

private fun CourseClassType.toRemoteValue(): String {
    return when (this) {
        CourseClassType.PRIMARY -> "PRIMARY"
        CourseClassType.SECONDARY -> "SECONDARY"
    }
}

private fun RunDay.toRemoteValue(): String {
    return when (this) {
        RunDay.MONDAY -> "MONDAY"
        RunDay.TUESDAY -> "TUESDAY"
        RunDay.WEDNESDAY -> "WEDNESDAY"
        RunDay.THURSDAY -> "THURSDAY"
        RunDay.FRIDAY -> "FRIDAY"
        RunDay.SATURDAY -> "SATURDAY"
        RunDay.SUNDAY -> "SUNDAY"
    }
}
