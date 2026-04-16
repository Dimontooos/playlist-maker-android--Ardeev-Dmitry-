package com.practicum.playlistmaker.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.practicum.playlistmaker.creator.Creator
import com.practicum.playlistmaker.domain.api.PlaylistsRepository
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.models.Playlist
import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TrackDetailsViewModel(
    private val trackId: Long,
    private val tracksRepository: TracksRepository,
    private val playlistsRepository: PlaylistsRepository,
) : ViewModel() {

    private val _track = MutableStateFlow<Track?>(null)
    val track = _track.asStateFlow()

    private val _playlists = MutableStateFlow<List<Playlist>>(emptyList())
    val playlists = _playlists.asStateFlow()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            val found = tracksRepository.searchTracks("").find { it.id == trackId }
            _track.value = found
        }

        viewModelScope.launch {
            playlistsRepository.getAllPlaylists().collect { list ->
                _playlists.value = list
            }
        }
    }

    fun toggleFavorite() {
        val current = _track.value ?: return
        val updatedFavorite = !current.favorite
        viewModelScope.launch(Dispatchers.IO) {
            tracksRepository.updateTrackFavoriteStatus(current, updatedFavorite)
            _track.value = current.copy(favorite = updatedFavorite)
        }
    }

    fun addToPlaylist(playlistId: Long) {
        val current = _track.value ?: return
        viewModelScope.launch(Dispatchers.IO) {
            tracksRepository.insertTrackToPlaylist(current, playlistId)
            _track.value = current.copy(playlistId = playlistId)
        }
    }

    companion object {
        fun getViewModelFactory(
            trackId: Long,
            tracksRepository: TracksRepository = Creator.getTracksRepository(),
            playlistsRepository: PlaylistsRepository = Creator.getPlaylistsRepository(),
        ): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return TrackDetailsViewModel(trackId, tracksRepository, playlistsRepository) as T
                }
            }
    }
}
