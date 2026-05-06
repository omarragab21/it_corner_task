package com.example.moodleassignment.data.remote

import com.example.moodleassignment.data.model.CourseContentDto
import com.example.moodleassignment.data.model.CourseDto
import com.example.moodleassignment.data.model.GradeReportDto
import retrofit2.http.GET
import retrofit2.http.Query

interface MoodleApiService {

    @GET("webservice/rest/server.php")
    suspend fun getCourses(
        @Query("wstoken") token: String,
        @Query("moodlewsrestformat") format: String,
        @Query("wsfunction") function: String,
        @Query("userid") userId: Int
    ): List<CourseDto>

    @GET("webservice/rest/server.php")
    suspend fun getCourseContents(
        @Query("wstoken") token: String,
        @Query("moodlewsrestformat") format: String,
        @Query("wsfunction") function: String,
        @Query("courseid") courseId: Int
    ): List<CourseContentDto>

    @GET("webservice/rest/server.php")
    suspend fun getGrades(
        @Query("wstoken") token: String,
        @Query("moodlewsrestformat") format: String,
        @Query("wsfunction") function: String,
        @Query("userid") userId: Int
    ): GradeReportDto
}
