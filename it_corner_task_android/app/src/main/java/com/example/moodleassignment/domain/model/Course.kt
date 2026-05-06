package com.example.moodleassignment.domain.model

data class Course(
    val id: Int,
    val shortName: String,
    val fullName: String,
    val progress: Double?,
    val courseImage: String?
)
