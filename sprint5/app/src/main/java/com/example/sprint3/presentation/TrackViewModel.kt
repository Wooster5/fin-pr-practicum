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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface TrackScreenState {
    data object Loading : TrackScreenState
    data class Content(val track: Track) : TrackScreenState
    data object Error : TrackScreenState
}

class TrackViewModel(
    private val repository: TracksRepository,
    private val trackId: Long,
) : ViewModel() {
    private val mutableState = MutableStateFlow<TrackScreenState>(TrackScreenState.Loading)
    val state = mutableState.asStateFlow()

    init {
        viewModelScope.launch {
            mutableState.value = try {
                repository.loadTrackDetail(trackId)?.let { TrackScreenState.Content(it) }
                    ?: TrackScreenState.Error
            } catch (_: IOException) {
                TrackScreenState.Error
            }
        }
    }

    companion object {
        fun factory(trackId: Long) = viewModelFactory {
            initializer {
                TrackViewModel((this[APPLICATION_KEY] as MyApplication).tracksRepository, trackId)
            }
        }
    }
}
