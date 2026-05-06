package com.example.moodleassignment.presentation.grades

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
import com.example.moodleassignment.presentation.components.EmptyView
import com.example.moodleassignment.presentation.components.ErrorView
import com.example.moodleassignment.presentation.components.GradeCard
import com.example.moodleassignment.presentation.components.LoadingView
import com.example.moodleassignment.presentation.theme.Dimens

@Composable
fun GradesScreen(viewModel: GradesViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    AnimatedContent(
        targetState = uiState,
        transitionSpec = {
            fadeIn(animationSpec = tween(300)) togetherWith fadeOut(animationSpec = tween(300))
        },
        label = "GradesScreenState"
    ) { state ->
        when (state) {
            is UiState.Idle, is UiState.Loading -> {
                LoadingView()
            }
            is UiState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(Dimens.paddingMedium),
                    verticalArrangement = Arrangement.spacedBy(Dimens.paddingSmall)
                ) {
                    items(state.data, key = { it.id }) { gradeItem ->
                        GradeCard(
                            gradeItem = gradeItem,
                            modifier = Modifier.animateItem()
                        )
                    }
                }
            }
            is UiState.Empty -> {
                EmptyView(message = "No grades available yet.")
            }
            is UiState.Error -> {
                ErrorView(
                    message = state.message,
                    onRetry = { viewModel.fetchGrades() }
                )
            }
        }
    }
}
