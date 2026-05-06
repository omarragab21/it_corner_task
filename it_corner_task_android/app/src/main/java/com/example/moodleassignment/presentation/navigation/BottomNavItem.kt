package com.example.moodleassignment.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Courses : BottomNavItem(
        route = Screen.Courses.route,
        title = "Courses",
        icon = Icons.Default.List
    )
    object Grades : BottomNavItem(
        route = Screen.Grades.route,
        title = "Grades",
        icon = Icons.Default.Star
    )
}
