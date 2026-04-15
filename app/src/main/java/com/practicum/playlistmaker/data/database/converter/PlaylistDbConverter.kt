package com.practicum.playlistmaker.data.database.converter

import com.practicum.playlistmaker.data.database.entity.PlaylistEntity
import com.practicum.playlistmaker.data.database.model.PlaylistWithTracks
import com.practicum.playlistmaker.domain.models.Playlist

fun PlaylistWithTracks.toPlaylist(): Playlist {
    return Playlist(
        id = playlist.id,
        name = playlist.name,
        description = playlist.description,
        coverImageUri = playlist.coverImageUri,
        tracks = tracks.map { it.toTrack() },
    )
}

fun Playlist.toEntity(): PlaylistEntity {
    return PlaylistEntity(
        id = id,
        name = name,
        description = description,
        coverImageUri = coverImageUri,
    )
}

