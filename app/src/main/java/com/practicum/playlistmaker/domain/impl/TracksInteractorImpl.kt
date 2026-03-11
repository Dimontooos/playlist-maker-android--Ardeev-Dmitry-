package com.practicum.playlistmaker.domain.impl

import com.practicum.playlistmaker.domain.api.TracksInteractor
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.models.TrackModel
import kotlinx.coroutines.runBlocking

class TracksInteractorImpl(
    private val repository: TracksRepository,
) : TracksInteractor {

    override fun loadTrackData(trackId: String, onComplete: (TrackModel) -> Unit) {
        val track = runBlocking { repository.searchTracks(trackId).firstOrNull() }

        val model = if (track != null) {
            TrackModel(
                id = trackId,
                name = track.trackName,
                author = track.artistName,
                pictureUrl = ""
            )
        } else {
            TrackModel(
                id = trackId,
                name = "Unknown track",
                author = "Unknown artist",
                pictureUrl = ""
            )
        }

        onComplete(model)
    }
}
