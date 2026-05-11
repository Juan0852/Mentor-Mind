package com.mentormindapp.mentormind.data.mapper.course

import com.mentormindapp.mentormind.data.mapper.common.toDomain
import com.mentormindapp.mentormind.data.remote.dto.course.CourseClassResponseDto
import com.mentormindapp.mentormind.data.remote.dto.course.CourseResponseDto
import com.mentormindapp.mentormind.data.remote.dto.course.CourseSummaryResponseDto
import com.mentormindapp.mentormind.domain.model.Course
import com.mentormindapp.mentormind.domain.model.CourseClass
import com.mentormindapp.mentormind.domain.model.CourseClassType
import com.mentormindapp.mentormind.domain.model.CourseStatus
import com.mentormindapp.mentormind.domain.model.RunDay

fun CourseResponseDto.toDomain(): Course {
    return Course(
        id = id,
        title = title,
        description = description,
        imageUrl = imageUrl,
        price = price,
        maxParticipants = maxParticipants,
        currentParticipants = currentParticipants,
        teacher = teacher.toDomain(),
        status = status.toCourseStatus(currentParticipants, maxParticipants),
        classes = classes.map { it.toDomain() },
        nextClass = nextClass?.toDomain()
    )
}

fun CourseSummaryResponseDto.toDomain(): Course {
    return Course(
        id = id,
        title = title,
        description = description ?: "",
        imageUrl = imageUrl,
        price = price,
        maxParticipants = maxParticipants ?: 0,
        currentParticipants = currentParticipants,
        teacher = teacher.toDomain(),
        status = status.toCourseStatus(currentParticipants, maxParticipants ?: 0),
        classes = emptyList(),
        nextClass = nextClass?.toDomain()
    )
}

fun CourseClassResponseDto.toDomain(): CourseClass {
    return CourseClass(
        id = id,
        title = title,
        runDay = runDay.toRunDay(),
        startTime = startTime,
        endTime = endTime,
        type = classType.toCourseClassType(),
        orderIndex = orderIndex,
        description = description
    )
}

fun String?.toCourseStatus(currentParticipants: Int = 0, maxParticipants: Int = 0): CourseStatus {
    return when (this?.uppercase()) {
        "ENROLLED" -> CourseStatus.ENROLLED
        "OWNER" -> CourseStatus.OWNER
        "FULL" -> CourseStatus.FULL
        "AVAILABLE" -> CourseStatus.AVAILABLE
        else -> if (maxParticipants > 0 && currentParticipants >= maxParticipants) {
            CourseStatus.FULL
        } else {
            CourseStatus.AVAILABLE
        }
    }
}

fun String?.toCourseClassType(): CourseClassType {
    return when (this?.uppercase()) {
        "SECONDARY", "PRACTICE" -> CourseClassType.SECONDARY
        else -> CourseClassType.PRIMARY
    }
}

fun String?.toRunDay(): RunDay {
    return when (this?.uppercase()) {
        "TUESDAY" -> RunDay.TUESDAY
        "WEDNESDAY" -> RunDay.WEDNESDAY
        "THURSDAY" -> RunDay.THURSDAY
        "FRIDAY" -> RunDay.FRIDAY
        "SATURDAY" -> RunDay.SATURDAY
        "SUNDAY" -> RunDay.SUNDAY
        else -> RunDay.MONDAY
    }
}
