package com.practicum.playlistmaker.creator

import com.practicum.playlistmaker.data.DatabaseMock
import com.practicum.playlistmaker.data.PlaylistsRepositoryImpl
import com.practicum.playlistmaker.data.SearchHistoryRepositoryImpl
import com.practicum.playlistmaker.data.SimpleTrackPlayer
import com.practicum.playlistmaker.data.TracksRepositoryImpl
import com.practicum.playlistmaker.data.network.RetrofitNetworkClient
import com.practicum.playlistmaker.data.network.RetrofitProvider
import com.practicum.playlistmaker.domain.api.PlaylistsRepository
import com.practicum.playlistmaker.domain.api.SearchHistoryRepository
import com.practicum.playlistmaker.domain.api.TrackPlayer
import com.practicum.playlistmaker.domain.api.TracksInteractor
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.impl.TracksInteractorImpl
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

object Creator {
    private val appScope = kotlinx.coroutines.CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val database = DatabaseMock(scope = appScope)
    private val networkClient = RetrofitNetworkClient(api = RetrofitProvider.api)

    fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(
            database = database,
            networkClient = networkClient,
        )
    }

    fun getPlaylistsRepository(): PlaylistsRepository {
        return PlaylistsRepositoryImpl(database = database)
    }

    fun getSearchHistoryRepository(): SearchHistoryRepository {
        return SearchHistoryRepositoryImpl(database = database)
    }

    fun provideTracksInteractor(): TracksInteractor {
        return TracksInteractorImpl(getTracksRepository())
    }

    fun provideTrackPlayer(): TrackPlayer {
        return SimpleTrackPlayer()
    }
}
