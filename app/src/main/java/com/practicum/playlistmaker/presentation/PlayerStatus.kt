package com.practicum.playlistmaker.presentation

data class PlayerStatus(
    val progress: Float,
    val isPlaying: Boolean,
) {
    companion object {
        val Initial = PlayerStatus(
            progress = 0f,
            isPlaying = false,
        )
    }
}
