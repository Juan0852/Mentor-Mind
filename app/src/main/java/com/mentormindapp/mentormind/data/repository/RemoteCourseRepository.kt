package com.mentormindapp.mentormind.data.repository

import com.mentormindapp.mentormind.data.mapper.course.toDomain
import com.mentormindapp.mentormind.data.mapper.course.toRequestDto
import com.mentormindapp.mentormind.data.remote.api.CourseApi
import com.mentormindapp.mentormind.data.remote.dto.course.CreateCourseRequestDto
import com.mentormindapp.mentormind.data.remote.safeNetworkCall
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Course
import com.mentormindapp.mentormind.domain.model.CourseClass
import com.mentormindapp.mentormind.domain.model.map
import com.mentormindapp.mentormind.domain.repository.CourseRepository

class RemoteCourseRepository(
    private val courseApi: CourseApi
) : CourseRepository {

    override suspend fun getCourses(page: Int?, size: Int?): AppResult<List<Course>> {
        return safeNetworkCall { courseApi.getCourses(page = page, size = size) }
            .map { page -> page.content.map { it.toDomain() } }
    }

    override suspend fun getCourse(courseId: Long): AppResult<Course> {
        return safeNetworkCall { courseApi.getCourse(courseId) }.map { it.toDomain() }
    }

    override suspend fun createCourse(
        title: String,
        description: String,
        imageUrl: String?,
        price: Double,
        maxParticipants: Int,
        classes: List<CourseClass>
    ): AppResult<Course> {
        return safeNetworkCall {
            courseApi.createCourse(
                CreateCourseRequestDto(
                    title = title,
                    description = description,
                    imageUrl = imageUrl,
                    price = price,
                    maxParticipants = maxParticipants,
                    classes = classes.map { it.toRequestDto() }
                )
            )
        }.map { it.toDomain() }
    }

    override suspend fun enrollCourse(courseId: Long): AppResult<Course> {
        return safeNetworkCall { courseApi.enrollCourse(courseId) }.map { it.toDomain() }
    }
}
