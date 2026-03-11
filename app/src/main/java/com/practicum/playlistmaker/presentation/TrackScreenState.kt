package com.practicum.playlistmaker.presentation

import com.practicum.playlistmaker.domain.models.TrackModel

sealed class TrackScreenState {
    data object Loading : TrackScreenState()

    data class Content(
        val trackModel: TrackModel,
    ) : TrackScreenState()
}
