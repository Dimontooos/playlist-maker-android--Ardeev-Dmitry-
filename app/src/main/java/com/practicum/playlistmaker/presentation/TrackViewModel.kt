package com.practicum.playlistmaker.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.practicum.playlistmaker.MyApplication
import com.practicum.playlistmaker.domain.api.TrackPlayer
import com.practicum.playlistmaker.domain.api.TracksInteractor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TrackViewModel(
    private val trackId: String,
    private val tracksInteractor: TracksInteractor,
    private val trackPlayer: TrackPlayer,
) : ViewModel() {

    private val _trackScreenState = MutableStateFlow<TrackScreenState>(TrackScreenState.Loading)
    val trackScreenState = _trackScreenState.asStateFlow()

    private val _playerStatusState = MutableStateFlow(PlayerStatus.Initial)
    val playerStatusState = _playerStatusState.asStateFlow()

    init {
        Log.d("TEST", "init!: $trackId")
        tracksInteractor.loadTrackData(
            trackId = trackId,
            onComplete = { trackModel ->
                _trackScreenState.value = TrackScreenState.Content(trackModel)
            }
        )
    }

    fun play() {
        trackPlayer.play(
            trackId = trackId,
            statusObserver = object : TrackPlayer.StatusObserver {
                override fun onProgress(progress: Float) {
                    _playerStatusState.value = getCurrentPlayStatus().copy(progress = progress)
                }

                override fun onStop() {
                    _playerStatusState.value = getCurrentPlayStatus().copy(isPlaying = false)
                }

                override fun onPlay() {
                    _playerStatusState.value = getCurrentPlayStatus().copy(isPlaying = true)
                }
            }
        )
    }

    fun pause() {
        trackPlayer.pause(trackId)
    }

    fun seek(position: Float) {
        trackPlayer.seek(trackId, position)
    }

    override fun onCleared() {
        trackPlayer.release(trackId)
        super.onCleared()
    }

    private fun getCurrentPlayStatus(): PlayerStatus = playerStatusState.value

    companion object {
        fun getViewModelFactory(trackId: String): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val myApp = this[APPLICATION_KEY] as MyApplication
                val interactor = myApp.provideTracksInteractor()
                val trackPlayer = myApp.provideTrackPlayer()

                TrackViewModel(
                    trackId = trackId,
                    tracksInteractor = interactor,
                    trackPlayer = trackPlayer,
                )
            }
        }
    }
}
