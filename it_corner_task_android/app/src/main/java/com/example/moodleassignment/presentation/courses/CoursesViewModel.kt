package com.example.moodleassignment.presentation.courses

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.moodleassignment.core.NetworkResult
import com.example.moodleassignment.core.UiState
import com.example.moodleassignment.domain.model.Course
import com.example.moodleassignment.domain.usecase.GetCoursesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CoursesViewModel(
    private val getCoursesUseCase: GetCoursesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Course>>>(UiState.Idle)
    val uiState: StateFlow<UiState<List<Course>>> = _uiState.asStateFlow()

    init {
        fetchCourses()
    }

    fun fetchCourses() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            when (val result = getCoursesUseCase()) {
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

    @Suppress("UNCHECKED_CAST")
    class Factory(private val getCoursesUseCase: GetCoursesUseCase) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return CoursesViewModel(getCoursesUseCase) as T
        }
    }
}
