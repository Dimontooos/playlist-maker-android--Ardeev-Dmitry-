package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.practicum.playlistmaker.presentation.PlaylistsViewModel

@Composable
fun PlaylistDetailsScreen(
    playlistId: Long,
    playlistsViewModel: PlaylistsViewModel,
    onBackClick: () -> Unit,
) {
    val playlists by playlistsViewModel.playlists.collectAsState(emptyList())
    val playlist = playlists.find { it.id == playlistId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                modifier = Modifier
                    .size(28.dp)
                    .clickable(onClick = onBackClick),
            )
            Text(
                text = "Плейлист",
                fontSize = 24.sp,
                modifier = Modifier.padding(start = 8.dp),
            )
        }

        if (playlist != null) {
            PlaylistInfo(
                name = playlist.name,
                description = playlist.description,
                coverImageUri = playlist.coverImageUri,
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 8.dp),
            ) {
                items(playlist.tracks) { track ->
                    TrackListItem(
                        track = track,
                        onClick = {},
                    )
                }
            }
        }
    }
}

@Composable
private fun PlaylistInfo(
    name: String,
    description: String,
    coverImageUri: String?,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(modifier = Modifier.size(205.dp)) {
            if (coverImageUri.isNullOrEmpty()) {
                Image(
                    painter = painterResource(id = R.drawable.ic_music),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(Color.Gray),
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                )
            } else {
                AsyncImage(
                    model = coverImageUri,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                )
            }
        }

        Text(
            text = name,
            fontSize = 28.sp,
            modifier = Modifier.padding(top = 12.dp),
        )
    }

    if (description.isNotBlank()) {
        Text(
            text = description,
            modifier = Modifier.padding(top = 8.dp),
        )
    }
}
