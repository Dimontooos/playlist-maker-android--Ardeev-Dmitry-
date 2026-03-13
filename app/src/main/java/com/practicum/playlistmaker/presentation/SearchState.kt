package com.practicum.playlistmaker.presentation

import com.practicum.playlistmaker.domain.models.Track

sealed class SearchState {
    data object Initial : SearchState()
    data object Searching : SearchState()
    data class Success(val list: List<Track>) : SearchState()
    data class Fail(val error: String) : SearchState()
}
