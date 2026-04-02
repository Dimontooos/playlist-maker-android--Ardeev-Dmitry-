package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.data.database.AppDatabase
import com.practicum.playlistmaker.data.database.converter.toEntity
import com.practicum.playlistmaker.data.database.converter.toTrack
import com.practicum.playlistmaker.data.dto.TrackDto
import com.practicum.playlistmaker.data.dto.TracksSearchRequest
import com.practicum.playlistmaker.data.dto.TracksSearchResponse
import com.practicum.playlistmaker.domain.api.NetworkClient
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TracksRepositoryImpl(
    private val networkClient: NetworkClient,
    database: AppDatabase,
) : TracksRepository {
    private val dao = database.tracksDao()

    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode != 200) return emptyList()

        return (response as TracksSearchResponse).results.map { dto ->
            val local = dao.getTrackByNameAndArtistOnce(
                name = dto.trackName,
                artist = dto.artistName,
            )?.toTrack()

            val mapped = dto.toTrack(
                favorite = local?.favorite ?: false,
                playlistId = local?.playlistId ?: 0L,
            )
            dao.insertTrack(mapped.toEntity())
            mapped
        }
    }

    override fun getTrackByNameAndArtist(track: Track): Flow<Track?> {
        return dao.getTrackByNameAndArtist(track.trackName, track.artistName).map { it?.toTrack() }
    }

    override suspend fun insertTrackToPlaylist(track: Track, playlistId: Long) {
        dao.insertTrack(track.copy(playlistId = playlistId).toEntity())
    }

    override suspend fun deleteTrackFromPlaylist(track: Track) {
        dao.insertTrack(track.copy(playlistId = 0).toEntity())
    }

    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        dao.insertTrack(track.copy(favorite = isFavorite).toEntity())
    }

    override suspend fun deleteTracksByPlaylistId(playlistId: Long) {
        dao.deleteTracksByPlaylistId(playlistId)
    }

    override fun getFavoriteTracks(): Flow<List<Track>> {
        return dao.getFavoriteTracks().map { list -> list.map { it.toTrack() } }
    }

    private fun TrackDto.toTrack(favorite: Boolean, playlistId: Long): Track {
        val totalSeconds = trackTimeMillis / 1000
        val minutes = totalSeconds / 60
        val seconds = totalSeconds % 60
        return Track(
            id = (trackName + "|" + artistName).hashCode().toLong(),
            trackName = trackName,
            artistName = artistName,
            trackTime = String.format("%02d:%02d", minutes, seconds),
            image = "",
            favorite = favorite,
            playlistId = playlistId,
        )
    }
}
