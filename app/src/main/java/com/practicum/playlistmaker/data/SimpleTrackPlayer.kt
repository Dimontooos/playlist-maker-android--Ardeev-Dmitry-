package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.domain.api.TrackPlayer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap

class SimpleTrackPlayer : TrackPlayer {

    private val scope = CoroutineScope(Dispatchers.Default)
    private val jobs = ConcurrentHashMap<String, Job>()
    private val observers = ConcurrentHashMap<String, TrackPlayer.StatusObserver>()
    private val progressMap = ConcurrentHashMap<String, Float>()

    override fun play(trackId: String, statusObserver: TrackPlayer.StatusObserver) {
        observers[trackId] = statusObserver
        jobs[trackId]?.cancel()

        statusObserver.onPlay()

        val start = progressMap[trackId] ?: 0f
        jobs[trackId] = scope.launch {
            var progress = start
            while (progress < 1f) {
                delay(500)
                progress = (progress + 0.05f).coerceAtMost(1f)
                progressMap[trackId] = progress
                statusObserver.onProgress(progress)
            }
            statusObserver.onStop()
        }
    }

    override fun pause(trackId: String) {
        jobs[trackId]?.cancel()
        observers[trackId]?.onStop()
    }

    override fun seek(trackId: String, position: Float) {
        val newPosition = position.coerceIn(0f, 1f)
        progressMap[trackId] = newPosition
        observers[trackId]?.onProgress(newPosition)
    }

    override fun release(trackId: String) {
        jobs.remove(trackId)?.cancel()
        observers.remove(trackId)?.onStop()
        progressMap.remove(trackId)
    }
}
