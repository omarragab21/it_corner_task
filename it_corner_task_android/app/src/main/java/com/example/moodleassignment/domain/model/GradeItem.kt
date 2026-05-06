package com.example.moodleassignment.domain.model

data class GradeItem(
    val id: Int,
    val name: String,
    val gradeFormatted: String?,
    val percentageFormatted: String?,
    val feedback: String?,
    val courseName: String
)
