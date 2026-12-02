package com.example.sprint3.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.sprint3.MyApplication
import com.example.sprint3.domain.api.TracksRepository
import com.example.sprint3.domain.model.Track
import java.io.IOException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface SearchState {
    data object Initial : SearchState
    data object Searching : SearchState
    data class Success(val tracks: List<Track>) : SearchState
    data object Fail : SearchState
}

class SearchViewModel(private val repository: TracksRepository) : ViewModel() {
    private val mutableState = MutableStateFlow<SearchState>(SearchState.Initial)
    val state = mutableState.asStateFlow()
    private var searchJob: Job? = null

    fun searchTracks(query: String) {
        val expression = query.trim()
        if (expression.isEmpty()) {
            clearSearch()
            return
        }

        searchJob?.cancel()
        mutableState.value = SearchState.Searching
        searchJob = viewModelScope.launch {
            mutableState.value = try {
                SearchState.Success(repository.searchTracksContains(expression))
            } catch (_: IOException) {
                SearchState.Fail
            }
        }
    }

    fun clearSearch() {
        searchJob?.cancel()
        mutableState.value = SearchState.Initial
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                SearchViewModel((this[APPLICATION_KEY] as MyApplication).tracksRepository)
            }
        }
    }
}
