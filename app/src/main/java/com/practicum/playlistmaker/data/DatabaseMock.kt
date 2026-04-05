package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.domain.models.Playlist
import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class DatabaseMock(
    private val scope: CoroutineScope,
) {
    private val historyList = mutableListOf<String>()
    private val historyUpdates = MutableSharedFlow<Unit>(replay = 1)
    private val playlistsUpdates = MutableSharedFlow<Unit>(replay = 1)
    private val tracksUpdates = MutableSharedFlow<Unit>(replay = 1)
    private val playlists = mutableListOf<Playlist>()
    private val tracks = mutableListOf(
        Track(1, "Владивосток 2000", "Мумий Тролль", "2:38", "", false, 0),
        Track(2, "Группа крови", "Кино", "4:43", "", false, 0),
        Track(3, "Не смотри назад", "Ария", "5:12", "", false, 0),
        Track(4, "Звезда по имени Солнце", "Кино", "3:45", "", false, 0),
        Track(5, "Лондон", "Аквариум", "4:32", "", false, 0),
        Track(6, "На заре", "Альянс", "3:50", "", false, 0),
        Track(7, "Перемен", "Кино", "4:56", "", false, 0),
        Track(8, "Розовый фламинго", "Сплин", "3:15", "", false, 0),
        Track(9, "Танцевать", "Мельница", "3:42", "", false, 0),
        Track(10, "Чёрный бумер", "Серега", "4:01", "", false, 0),
    )

    init {
        notifyHistoryChanged()
        notifyPlaylistsChanged()
        notifyTracksChanged()
    }

    fun getHistoryRequests(): Flow<List<String>> {
        return historyUpdates.map { historyList.toList() }
    }

    fun getHistory(): List<String> {
        return historyList.toList()
    }

    fun addToHistory(word: String) {
        if (word.isBlank()) return
        val existing = historyList.find { it.equals(word, ignoreCase = true) }
        if (existing == null) {
            historyList.add(word)
        }
        notifyHistoryChanged()
    }

    private fun notifyHistoryChanged() {
        scope.launch(Dispatchers.IO) {
            historyUpdates.emit(Unit)
        }
    }

    private fun notifyPlaylistsChanged() {
        scope.launch(Dispatchers.IO) {
            playlistsUpdates.emit(Unit)
        }
    }

    private fun notifyTracksChanged() {
        scope.launch(Dispatchers.IO) {
            tracksUpdates.emit(Unit)
        }
    }

    fun getAllPlaylists(): Flow<List<Playlist>> = playlistsUpdates.map {
        delay(300)
        playlists.map { playlist ->
            val playlistTracks = tracks.filter { track -> track.playlistId == playlist.id }
            playlist.copy(tracks = playlistTracks)
        }
    }

    fun getPlaylist(id: Long): Flow<Playlist?> = playlistsUpdates.map {
        playlists.find { it.id == id }?.copy(
            tracks = tracks.filter { track -> track.playlistId == id },
        )
    }

    fun addNewPlaylist(name: String, description: String, coverImageUri: String?) {
        playlists.add(
            Playlist(
                id = playlists.size.toLong() + 1,
                name = name,
                description = description,
                coverImageUri = coverImageUri,
                tracks = emptyList(),
            ),
        )
        notifyPlaylistsChanged()
    }

    fun deletePlaylistById(playlistId: Long) {
        playlists.removeIf { it.id == playlistId }
        notifyPlaylistsChanged()
    }

    fun deleteTrackFromPlaylist(trackId: Long) {
        tracks.removeIf { it.id == trackId }
        notifyTracksChanged()
        notifyPlaylistsChanged()
    }

    fun getTrackByNameAndArtist(track: Track): Flow<Track?> = flow {
        emit(tracks.find { it.trackName == track.trackName && it.artistName == track.artistName })
    }

    fun insertTrack(track: Track) {
        tracks.removeIf { it.id == track.id }
        tracks.add(track)
        notifyTracksChanged()
        notifyPlaylistsChanged()
    }

    fun insertTrackToPlaylist(track: Track, playlistId: Long) {
        insertTrack(track.copy(playlistId = playlistId))
    }

    fun getFavoriteTracks(): Flow<List<Track>> = tracksUpdates.map {
        delay(200)
        tracks.filter { it.favorite }
    }

    fun updateFavoriteStatus(trackId: Long, favorite: Boolean) {
        val index = tracks.indexOfFirst { it.id == trackId }
        if (index != -1) {
            tracks[index] = tracks[index].copy(favorite = favorite)
            notifyTracksChanged()
        }
    }

    fun deleteTracksByPlaylistId(playlistId: Long) {
        tracks.removeIf { it.playlistId == playlistId }
        notifyTracksChanged()
        notifyPlaylistsChanged()
    }

    fun searchTracks(expression: String): List<Track> {
        return tracks.filter {
            it.trackName.contains(expression, ignoreCase = true) ||
                it.artistName.contains(expression, ignoreCase = true)
        }
    }
}
