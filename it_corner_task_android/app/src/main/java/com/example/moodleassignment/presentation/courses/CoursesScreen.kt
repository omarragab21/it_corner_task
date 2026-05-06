package com.example.moodleassignment.presentation.courses

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moodleassignment.core.UiState
import com.example.moodleassignment.domain.model.Course
import com.example.moodleassignment.presentation.components.CourseCard
import com.example.moodleassignment.presentation.components.EmptyView
import com.example.moodleassignment.presentation.components.ErrorView
import com.example.moodleassignment.presentation.components.LoadingView
import com.example.moodleassignment.presentation.theme.Dimens

@Composable
fun CoursesScreen(
    viewModel: CoursesViewModel,
    onCourseClick: (Course) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    AnimatedContent(
        targetState = uiState,
        transitionSpec = {
            fadeIn(animationSpec = tween(300)) togetherWith fadeOut(animationSpec = tween(300))
        },
        label = "CoursesScreenState"
    ) { state ->
        when (state) {
            is UiState.Idle, is UiState.Loading -> {
                LoadingView()
            }
            is UiState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(Dimens.paddingMedium),
                    verticalArrangement = Arrangement.spacedBy(Dimens.paddingMedium)
                ) {
                    items(state.data, key = { it.id }) { course ->
                        CourseCard(
                            course = course,
                            onClick = { onCourseClick(course) },
                            modifier = Modifier.animateItem()
                        )
                    }
                }
            }
            is UiState.Empty -> {
                EmptyView(message = "No enrolled courses found.")
            }
            is UiState.Error -> {
                ErrorView(
                    message = state.message,
                    onRetry = { viewModel.fetchCourses() }
                )
            }
        }
    }
}
