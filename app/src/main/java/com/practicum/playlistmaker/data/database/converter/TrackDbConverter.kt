package com.practicum.playlistmaker.data.database.converter

import com.practicum.playlistmaker.data.database.entity.TrackEntity
import com.practicum.playlistmaker.domain.models.Track

fun TrackEntity.toTrack(): Track {
    return Track(
        id = id,
        trackName = trackName,
        artistName = artistName,
        trackTime = trackTime,
        image = image,
        favorite = favorite,
        playlistId = playlistId,
    )
}

fun Track.toEntity(): TrackEntity {
    return TrackEntity(
        id = id,
        trackName = trackName,
        artistName = artistName,
        trackTime = trackTime,
        image = image,
        favorite = favorite,
        playlistId = playlistId,
    )
}

