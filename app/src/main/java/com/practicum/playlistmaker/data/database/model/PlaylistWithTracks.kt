package com.practicum.playlistmaker.data.database.model

import androidx.room.Embedded
import androidx.room.Relation
import com.practicum.playlistmaker.data.database.entity.PlaylistEntity
import com.practicum.playlistmaker.data.database.entity.TrackEntity

data class PlaylistWithTracks(
    @Embedded
    val playlist: PlaylistEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "playlistId",
    )
    val tracks: List<TrackEntity>,
)

