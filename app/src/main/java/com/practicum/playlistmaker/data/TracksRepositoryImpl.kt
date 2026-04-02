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
import java.io.IOException

class TracksRepositoryImpl(
    private val networkClient: NetworkClient,
    database: AppDatabase,
) : TracksRepository {

    private val dao = database.tracksDao()

    override suspend fun searchTracks(expression: String): List<Track> {
        if (expression.isBlank()) {
            return dao.getAllTracks().map { it.toTrack() }
        }

        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode != 200) {
            throw IOException("Search request failed: ${response.resultCode}")
        }

        val searchResults = (response as? TracksSearchResponse)?.results.orEmpty()

        return searchResults.mapNotNull { dto ->
            val mapped = mapDtoToTrack(dto) ?: return@mapNotNull null

            val local = dao.getTrackByNameAndArtistOnce(
                name = mapped.trackName,
                artist = mapped.artistName,
            )?.toTrack()

            val merged = if (local != null) {
                mapped.copy(
                    favorite = local.favorite,
                    playlistId = local.playlistId,
                )
            } else {
                mapped
            }

            dao.insertTrack(merged.toEntity())
            merged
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

    private fun mapDtoToTrack(dto: TrackDto): Track? {
        val trackName = dto.trackName?.trim().orEmpty()
        val artistName = dto.artistName?.trim().orEmpty()
        if (trackName.isEmpty() && artistName.isEmpty()) return null

        val id = dto.trackId ?: kotlin.math.abs("$trackName|$artistName".hashCode().toLong())
        val durationMillis = dto.trackTimeMillis ?: 0L
        val totalSeconds = (durationMillis / 1000L).toInt().coerceAtLeast(0)
        val minutes = totalSeconds / 60
        val seconds = totalSeconds % 60
        val trackTime = String.format("%02d:%02d", minutes, seconds)

        return Track(
            id = id,
            trackName = if (trackName.isEmpty()) "Unknown track" else trackName,
            artistName = if (artistName.isEmpty()) "Unknown artist" else artistName,
            trackTime = trackTime,
            image = dto.artworkUrl100.orEmpty(),
            favorite = false,
            playlistId = 0L,
        )
    }
}
