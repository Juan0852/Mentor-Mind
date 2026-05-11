package com.mentormindapp.mentormind.domain.repository

import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Course
import com.mentormindapp.mentormind.domain.model.CourseClass

interface CourseRepository {
    suspend fun getCourses(page: Int? = null, size: Int? = null): AppResult<List<Course>>
    suspend fun getCourse(courseId: Long): AppResult<Course>
    suspend fun createCourse(
        title: String,
        description: String,
        imageUrl: String?,
        price: Double,
        maxParticipants: Int,
        classes: List<CourseClass>
    ): AppResult<Course>
    suspend fun enrollCourse(courseId: Long): AppResult<Course>
}
