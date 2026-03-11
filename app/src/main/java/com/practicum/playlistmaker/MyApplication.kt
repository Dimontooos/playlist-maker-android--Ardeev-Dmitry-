package com.practicum.playlistmaker

import android.app.Application
import com.practicum.playlistmaker.creator.Creator
import com.practicum.playlistmaker.domain.api.TrackPlayer
import com.practicum.playlistmaker.domain.api.TracksInteractor

class MyApplication : Application() {
    fun provideTracksInteractor(): TracksInteractor {
        return Creator.provideTracksInteractor()
    }

    fun provideTrackPlayer(): TrackPlayer {
        return Creator.provideTrackPlayer()
    }
}
