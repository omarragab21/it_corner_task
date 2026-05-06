package com.example.moodleassignment.domain.usecase

import com.example.moodleassignment.core.NetworkResult
import com.example.moodleassignment.data.repository.MoodleRepository
import com.example.moodleassignment.domain.model.GradeItem

class GetGradesUseCase(private val repository: MoodleRepository) {
    suspend operator fun invoke(): NetworkResult<List<GradeItem>> {
        return repository.getGrades()
    }
}
