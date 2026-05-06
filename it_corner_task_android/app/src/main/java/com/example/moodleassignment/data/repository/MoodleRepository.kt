package com.example.moodleassignment.data.repository

import com.example.moodleassignment.core.NetworkResult
import com.example.moodleassignment.domain.model.Course
import com.example.moodleassignment.domain.model.CourseSection
import com.example.moodleassignment.domain.model.GradeItem

interface MoodleRepository {
    suspend fun getCourses(): NetworkResult<List<Course>>
    suspend fun getCourseContents(courseId: Int): NetworkResult<List<CourseSection>>
    suspend fun getGrades(): NetworkResult<List<GradeItem>>
}
