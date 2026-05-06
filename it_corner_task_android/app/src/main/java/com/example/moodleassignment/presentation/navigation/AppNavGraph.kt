package com.example.moodleassignment.presentation.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.moodleassignment.data.remote.RetrofitClient
import com.example.moodleassignment.data.repository.MoodleRepositoryImpl
import com.example.moodleassignment.domain.usecase.GetCourseContentsUseCase
import com.example.moodleassignment.domain.usecase.GetCoursesUseCase
import com.example.moodleassignment.domain.usecase.GetGradesUseCase
import com.example.moodleassignment.presentation.courses.CoursesScreen
import com.example.moodleassignment.presentation.courses.CoursesViewModel
import com.example.moodleassignment.presentation.details.CourseDetailsScreen
import com.example.moodleassignment.presentation.details.CourseDetailsViewModel
import com.example.moodleassignment.presentation.grades.GradesScreen
import com.example.moodleassignment.presentation.grades.GradesViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    innerPadding: PaddingValues
) {
    val repository = MoodleRepositoryImpl(RetrofitClient.apiService)
    
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        modifier = Modifier.padding(innerPadding),
        enterTransition = {
            slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left, animationSpec = tween(400))
        },
        exitTransition = {
            slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Left, animationSpec = tween(400))
        },
        popEnterTransition = {
            slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Right, animationSpec = tween(400))
        },
        popExitTransition = {
            slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right, animationSpec = tween(400))
        }
    ) {
        composable(route = Screen.Splash.route) {
            com.example.moodleassignment.presentation.components.SplashScreen(
                onSplashFinished = {
                    navController.navigate(Screen.Courses.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(route = Screen.Courses.route) {
            val getCoursesUseCase = GetCoursesUseCase(repository)
            val viewModel: CoursesViewModel = viewModel(
                factory = CoursesViewModel.Factory(getCoursesUseCase)
            )
            CoursesScreen(
                viewModel = viewModel,
                onCourseClick = { course ->
                    navController.navigate(Screen.CourseDetails.createRoute(course.id, course.shortName))
                }
            )
        }

        composable(route = Screen.Grades.route) {
            val getGradesUseCase = GetGradesUseCase(repository)
            val viewModel: GradesViewModel = viewModel(
                factory = GradesViewModel.Factory(getGradesUseCase)
            )
            GradesScreen(viewModel = viewModel)
        }

        composable(
            route = Screen.CourseDetails.route,
            arguments = listOf(
                navArgument("courseId") { type = NavType.IntType },
                navArgument("courseName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getInt("courseId") ?: -1
            val courseName = backStackEntry.arguments?.getString("courseName") ?: "Course Details"
            
            val getCourseContentsUseCase = GetCourseContentsUseCase(repository)
            val viewModel: CourseDetailsViewModel = viewModel(
                factory = CourseDetailsViewModel.Factory(getCourseContentsUseCase)
            )
            
            CourseDetailsScreen(
                courseId = courseId,
                courseName = courseName,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
