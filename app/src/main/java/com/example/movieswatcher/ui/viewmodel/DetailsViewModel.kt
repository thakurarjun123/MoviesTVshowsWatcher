package com.example.movieswatcher.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieswatcher.data.model.Title
import com.example.movieswatcher.data.model.TitleType
import com.example.movieswatcher.data.repository.MoviesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DetailsUiState(
    val isLoading: Boolean = false,
    val title: Title? = null,
    val error: String? = null
)

class DetailsViewModel(
    private val repository: MoviesRepository = MoviesRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailsUiState())
    val uiState: StateFlow<DetailsUiState> = _uiState.asStateFlow()

    fun loadTitleDetails(titleId: Int, type: TitleType) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            repository.getTitleById(titleId, type).fold(
                onSuccess = { title ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        title = title
                    )
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = error.message ?: "Unknown error occurred"
                    )
                }
            )
        }
    }
}