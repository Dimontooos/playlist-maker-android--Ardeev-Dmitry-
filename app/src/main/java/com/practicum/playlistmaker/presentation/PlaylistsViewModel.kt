package com.practicum.playlistmaker.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.practicum.playlistmaker.creator.Creator
import com.practicum.playlistmaker.domain.api.PlaylistsRepository
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.models.Playlist
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PlaylistsViewModel(
    private val playlistsRepository: PlaylistsRepository,
    private val tracksRepository: TracksRepository,
) : ViewModel() {

    private val _playlists = MutableStateFlow<List<Playlist>>(emptyList())
    val playlists = _playlists.asStateFlow()

    init {
        viewModelScope.launch {
            playlistsRepository.getAllPlaylists().collect { list ->
                _playlists.value = list
            }
        }
    }

    fun addNewPlaylist(name: String, description: String, coverImageUri: String? = null) {
        viewModelScope.launch {
            playlistsRepository.addNewPlaylist(
                name = name,
                description = description,
                coverImageUri = coverImageUri,
            )
        }
    }

    fun deletePlaylist(playlistId: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            playlistsRepository.deletePlaylistById(playlistId)
        }
    }

    fun mergePlaylists(sourcePlaylist: Playlist, targetPlaylistId: Long) {
        if (sourcePlaylist.id == targetPlaylistId) return

        viewModelScope.launch(Dispatchers.IO) {
            sourcePlaylist.tracks.forEach { track ->
                tracksRepository.insertTrackToPlaylist(track, targetPlaylistId)
            }
            playlistsRepository.deletePlaylistById(sourcePlaylist.id)
        }
    }

    companion object {
        fun getViewModelFactory(
            playlistsRepository: PlaylistsRepository = Creator.getPlaylistsRepository(),
            tracksRepository: TracksRepository = Creator.getTracksRepository(),
        ): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return PlaylistsViewModel(playlistsRepository, tracksRepository) as T
                }
            }
    }
}
