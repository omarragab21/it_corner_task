package com.example.moodleassignment.presentation.grades

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.moodleassignment.core.NetworkResult
import com.example.moodleassignment.core.UiState
import com.example.moodleassignment.domain.model.GradeItem
import com.example.moodleassignment.domain.usecase.GetGradesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GradesViewModel(
    private val getGradesUseCase: GetGradesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<GradeItem>>>(UiState.Idle)
    val uiState: StateFlow<UiState<List<GradeItem>>> = _uiState.asStateFlow()

    init {
        fetchGrades()
    }

    fun fetchGrades() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            when (val result = getGradesUseCase()) {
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
    class Factory(private val getGradesUseCase: GetGradesUseCase) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return GradesViewModel(getGradesUseCase) as T
        }
    }
}
