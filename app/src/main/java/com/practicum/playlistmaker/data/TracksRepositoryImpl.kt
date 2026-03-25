package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.data.dto.TrackDto
import com.practicum.playlistmaker.data.dto.TracksSearchRequest
import com.practicum.playlistmaker.data.dto.TracksSearchResponse
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.api.NetworkClient
import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.flow.Flow
import java.io.IOException

class TracksRepositoryImpl(
    private val database: DatabaseMock,
    private val networkClient: NetworkClient,
) : TracksRepository {

    override suspend fun searchTracks(expression: String): List<Track> {
        if (expression.isBlank()) return database.searchTracks("")

        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode != 200) throw IOException("Search request failed: ${response.resultCode}")

        val localById = database.searchTracks("").associateBy { it.id }
        return (response as? TracksSearchResponse)
            ?.results
            .orEmpty()
            .mapNotNull { dto -> mapDtoToTrack(dto) }
            .map { remoteTrack ->
                val local = localById[remoteTrack.id]
                if (local == null) {
                    database.insertTrack(remoteTrack)
                    remoteTrack
                } else {
                    val merged = remoteTrack.copy(
                        favorite = local.favorite,
                        playlistId = local.playlistId,
                    )
                    database.insertTrack(merged)
                    merged
                }
            }
    }

    override fun getTrackByNameAndArtist(track: Track): Flow<Track?> {
        return database.getTrackByNameAndArtist(track)
    }

    override suspend fun insertTrackToPlaylist(track: Track, playlistId: Long) {
        database.insertTrack(track.copy(playlistId = playlistId))
    }

    override suspend fun deleteTrackFromPlaylist(track: Track) {
        database.insertTrack(track.copy(playlistId = 0))
    }

    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        database.insertTrack(track.copy(favorite = isFavorite))
    }

    override fun deleteTracksByPlaylistId(playlistId: Long) {
        database.deleteTracksByPlaylistId(playlistId)
    }

    override fun getFavoriteTracks(): Flow<List<Track>> {
        return database.getFavoriteTracks()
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
