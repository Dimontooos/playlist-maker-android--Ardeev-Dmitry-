package com.practicum.playlistmaker.presentation

import com.practicum.playlistmaker.domain.models.Track

sealed class SearchState {
    data object Initial : SearchState()
    data object Loading : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    data class Error(val error: String) : SearchState()
}
