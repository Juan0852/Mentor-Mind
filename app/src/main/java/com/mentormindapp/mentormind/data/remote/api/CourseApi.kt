package com.mentormindapp.mentormind.data.remote.api

import com.mentormindapp.mentormind.data.remote.dto.course.CourseResponseDto
import com.mentormindapp.mentormind.data.remote.dto.course.CourseSummaryResponseDto
import com.mentormindapp.mentormind.data.remote.dto.course.CreateCourseRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface CourseApi {

    @GET("courses")
    suspend fun getCourses(
        @Query("page") page: Int? = null,
        @Query("size") size: Int? = null
    ): Response<List<CourseSummaryResponseDto>>

    @GET("courses/{courseId}")
    suspend fun getCourse(
        @Path("courseId") courseId: Long
    ): Response<CourseResponseDto>

    @POST("courses")
    suspend fun createCourse(
        @Body request: CreateCourseRequestDto
    ): Response<CourseResponseDto>

    @POST("courses/{courseId}/enrollments")
    suspend fun enrollCourse(
        @Path("courseId") courseId: Long
    ): Response<CourseResponseDto>
}
