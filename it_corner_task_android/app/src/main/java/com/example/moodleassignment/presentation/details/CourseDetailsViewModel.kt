package com.example.moodleassignment.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.moodleassignment.core.NetworkResult
import com.example.moodleassignment.core.UiState
import com.example.moodleassignment.domain.model.CourseSection
import com.example.moodleassignment.domain.usecase.GetCourseContentsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CourseDetailsViewModel(
    private val getCourseContentsUseCase: GetCourseContentsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<CourseSection>>>(UiState.Idle)
    val uiState: StateFlow<UiState<List<CourseSection>>> = _uiState.asStateFlow()

    private var currentCourseId: Int = -1

    fun fetchCourseContents(courseId: Int) {
        if (uiState.value is UiState.Success && currentCourseId == courseId) return
        currentCourseId = courseId
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            when (val result = getCourseContentsUseCase(courseId)) {
                is NetworkResult.Success -> {
                    if (result.data.isEmpty()) {
                        _uiState.value = UiState.Empty
                    } else {
                        _uiState.value = UiState.Success(result.data)
                    }
                }
                is NetworkResult.Error -> {
                    _uiState.value = UiState.Error(result.message)
                }
            }
        }
    }

    fun retry() {
        if (currentCourseId != -1) {
            fetchCourseContents(currentCourseId)
        }
    }

    @Suppress("UNCHECKED_CAST")
    class Factory(private val getCourseContentsUseCase: GetCourseContentsUseCase) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return CourseDetailsViewModel(getCourseContentsUseCase) as T
        }
    }
}
