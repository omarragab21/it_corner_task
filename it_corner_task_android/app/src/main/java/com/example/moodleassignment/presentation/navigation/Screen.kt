package com.example.moodleassignment.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Courses : Screen("courses")
    object CourseDetails : Screen("course_details/{courseId}/{courseName}") {
        fun createRoute(courseId: Int, courseName: String): String {
            return "course_details/$courseId/$courseName"
        }
    }
    object Grades : Screen("grades")
}
