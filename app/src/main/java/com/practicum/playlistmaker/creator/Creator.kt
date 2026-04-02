package com.practicum.playlistmaker.creator

import android.content.Context
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.preferencesDataStoreFile
import androidx.room.Room
import com.practicum.playlistmaker.data.PlaylistsRepositoryImpl
import com.practicum.playlistmaker.data.SearchHistoryRepositoryImpl
import com.practicum.playlistmaker.data.SimpleTrackPlayer
import com.practicum.playlistmaker.data.TracksRepositoryImpl
import com.practicum.playlistmaker.data.database.AppDatabase
import com.practicum.playlistmaker.data.database.dao.TracksDao
import com.practicum.playlistmaker.data.network.RetrofitNetworkClient
import com.practicum.playlistmaker.data.network.RetrofitProvider
import com.practicum.playlistmaker.data.preferences.SearchHistoryPreferences
import com.practicum.playlistmaker.domain.api.NetworkClient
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
    private val networkClient: NetworkClient = RetrofitNetworkClient(api = RetrofitProvider.api)

    private lateinit var appDatabase: AppDatabase
    private lateinit var searchHistoryPreferences: SearchHistoryPreferences

    fun init(context: Context) {
        if (!::appDatabase.isInitialized) {
            appDatabase = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "playlists_maker",
            )
                .fallbackToDestructiveMigration()
                .build()
        }

        if (!::searchHistoryPreferences.isInitialized) {
            searchHistoryPreferences = SearchHistoryPreferences(
                dataStore = PreferenceDataStoreFactory.create(
                    scope = appScope,
                    produceFile = {
                        context.applicationContext.preferencesDataStoreFile("search_history.preferences_pb")
                    },
                ),
            )
        }
    }

    fun provideAppDatabase(): AppDatabase {
        check(::appDatabase.isInitialized) {
            "AppDatabase is not initialized. Call Creator.init(context) in Application.onCreate()"
        }
        return appDatabase
    }

    fun provideTracksDao(): TracksDao = provideAppDatabase().tracksDao()

    fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(
            networkClient = networkClient,
            database = provideAppDatabase(),
        )
    }

    fun getPlaylistsRepository(): PlaylistsRepository {
        return PlaylistsRepositoryImpl(database = provideAppDatabase())
    }

    fun getSearchHistoryRepository(): SearchHistoryRepository {
        check(::searchHistoryPreferences.isInitialized) {
            "SearchHistoryPreferences is not initialized. Call Creator.init(context) in Application.onCreate()"
        }
        return SearchHistoryRepositoryImpl(preferences = searchHistoryPreferences)
    }

    fun provideTracksInteractor(): TracksInteractor {
        return TracksInteractorImpl(getTracksRepository())
    }

    fun provideTrackPlayer(): TrackPlayer {
        return SimpleTrackPlayer()
    }
}
