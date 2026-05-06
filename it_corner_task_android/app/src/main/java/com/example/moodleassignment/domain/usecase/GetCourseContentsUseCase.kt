package com.example.moodleassignment.domain.usecase

import com.example.moodleassignment.core.NetworkResult
import com.example.moodleassignment.data.repository.MoodleRepository
import com.example.moodleassignment.domain.model.CourseSection

class GetCourseContentsUseCase(private val repository: MoodleRepository) {
    suspend operator fun invoke(courseId: Int): NetworkResult<List<CourseSection>> {
        return repository.getCourseContents(courseId)
    }
}
