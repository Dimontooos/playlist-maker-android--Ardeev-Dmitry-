package com.practicum.playlistmaker.domain.impl

import com.practicum.playlistmaker.domain.api.TrackSearchInteractor
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.runBlocking

class TrackSearchInteractorImpl(
    private val repository: TracksRepository,
) : TrackSearchInteractor {

    override suspend fun searchTracks(expression: String): List<Track> {
        return repository.searchTracks(expression)
    }

    override fun loadSomeData(onComplete: () -> Unit) {
        runBlocking {
            repository.searchTracks("")
        }
        onComplete()
    }
}
