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

data class HomeUiState(
    val isLoading: Boolean = false,
    val titles: List<Title> = emptyList(),
    val error: String? = null,
    val selectedType: TitleType = TitleType.MOVIE
)

class HomeViewModel(
    private val repository: MoviesRepository = MoviesRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadMovies()
    }

    fun loadMovies() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            repository.getMovies().fold(
                onSuccess = { movies ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        titles = movies,
                        selectedType = TitleType.MOVIE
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

    fun loadTVShows() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            repository.getTVShows().fold(
                onSuccess = { tvShows ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        titles = tvShows,
                        selectedType = TitleType.TV_SHOW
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

    fun switchToMovies() {
        if (_uiState.value.selectedType != TitleType.MOVIE) {
            loadMovies()
        }
    }

    fun switchToTVShows() {
        if (_uiState.value.selectedType != TitleType.TV_SHOW) {
            loadTVShows()
        }
    }
}