package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.data.database.AppDatabase
import com.practicum.playlistmaker.data.database.converter.toPlaylist
import com.practicum.playlistmaker.data.database.entity.PlaylistEntity
import com.practicum.playlistmaker.domain.api.PlaylistsRepository
import com.practicum.playlistmaker.domain.models.Playlist
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlaylistsRepositoryImpl(
    database: AppDatabase,
) : PlaylistsRepository {
    private val dao = database.playlistDao()
    private val tracksDao = database.tracksDao()

    override fun getPlaylist(playlistId: Long): Flow<Playlist?> {
        return dao.getPlaylist(playlistId).map { it?.toPlaylist() }
    }

    override fun getAllPlaylists(): Flow<List<Playlist>> {
        return dao.getAllPlaylists().map { list -> list.map { it.toPlaylist() } }
    }

    override suspend fun addNewPlaylist(name: String, description: String, coverImageUri: String?) {
        dao.insertPlaylist(
            PlaylistEntity(
                name = name,
                description = description,
                coverImageUri = coverImageUri,
            ),
        )
    }

    override suspend fun deletePlaylistById(id: Long) {
        dao.deletePlaylistById(playlistId = id)
        tracksDao.deleteTracksByPlaylistId(playlistId = id)
    }
}
