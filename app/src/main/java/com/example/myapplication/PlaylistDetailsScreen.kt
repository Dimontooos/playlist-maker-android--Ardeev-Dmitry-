package com.example.myapplication

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MoreVert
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.practicum.playlistmaker.domain.models.Track
import com.practicum.playlistmaker.presentation.PlaylistViewModel

@Composable
fun PlaylistDetailsRoute(
    playlistId: Long,
    onTrackClick: (Long) -> Unit,
    onBackClick: () -> Unit,
) {
    val playlistViewModel: PlaylistViewModel = viewModel(
        factory = PlaylistViewModel.getViewModelFactory(playlistId = playlistId),
    )

    PlaylistScreen(
        modifier = Modifier.fillMaxSize(),
        playlistViewModel = playlistViewModel,
        index = playlistId.toInt(),
        onClick = { trackId -> trackId?.let { onTrackClick(it.toLong()) } },
        onBackClick = onBackClick,
    )
}

@Composable
fun PlaylistScreen(
    modifier: Modifier,
    playlistViewModel: PlaylistViewModel,
    index: Int,
    onClick: (Int?) -> Unit,
) {
    PlaylistScreen(
        modifier = modifier,
        playlistViewModel = playlistViewModel,
        index = index,
        onClick = onClick,
        onBackClick = {},
    )
}

@Composable
fun PlaylistScreen(
    modifier: Modifier,
    playlistViewModel: PlaylistViewModel,
    index: Int,
    onClick: (Int?) -> Unit,
    onBackClick: () -> Unit,
) {
    val playlist by playlistViewModel.playlist.collectAsState(null)

    if (playlist == null) {
        Box(modifier = modifier, contentAlignment = Alignment.Center) {
            Text(stringResource(id = R.string.playlist_not_found))
        }
        return
    }

    val current = playlist!!
    val totalMinutes = current.tracks.sumOf { trackDurationSeconds(it.trackTime) } / 60

    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(top = 6.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                tint = Color(0xFF1A1B22),
                modifier = Modifier
                    .size(24.dp)
                    .clickable(onClick = onBackClick),
            )
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = null,
                tint = Color(0xFFB3261E),
                modifier = Modifier
                    .size(24.dp)
                    .clickable {
                        playlistViewModel.deletePlaylist()
                        onBackClick()
                    },
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 28.dp),
            contentAlignment = Alignment.Center,
        ) {
            if (current.coverImageUri.isNullOrBlank()) {
                Image(
                    painter = painterResource(id = R.drawable.ic_music),
                    contentDescription = current.name,
                    colorFilter = ColorFilter.tint(Color(0xFFAEAFB4)),
                    modifier = Modifier.size(72.dp),
                )
            } else {
                AsyncImage(
                    model = current.coverImageUri,
                    contentDescription = current.name,
                    placeholder = painterResource(id = R.drawable.ic_music),
                    error = painterResource(id = R.drawable.ic_music),
                    fallback = painterResource(id = R.drawable.ic_music),
                    modifier = Modifier.size(72.dp),
                    contentScale = ContentScale.Crop,
                )
            }
        }

        Text(
            text = current.name,
            fontSize = 18.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1A1B22),
            modifier = Modifier.padding(top = 20.dp, start = 16.dp, end = 16.dp),
        )

        Text(
            text = if (current.description.isBlank()) {
                stringResource(id = R.string.playlist_no_description)
            } else {
                current.description
            },
            fontSize = 14.sp,
            lineHeight = 16.sp,
            color = Color(0xFF1A1B22),
            modifier = Modifier.padding(top = 6.dp, start = 16.dp),
        )

        Text(
            text = stringResource(
                id = R.string.playlist_total_time_and_count,
                totalMinutes,
                current.tracks.size,
            ),
            fontSize = 14.sp,
            lineHeight = 16.sp,
            color = Color(0xFF1A1B22),
            modifier = Modifier.padding(top = 4.dp, start = 16.dp),
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, start = 20.dp, end = 16.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = null,
                tint = Color(0xFF1A1B22),
                modifier = Modifier.size(20.dp),
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 8.dp),
        ) {
            items(current.tracks) { track ->
                PlaylistTrackListItem(
                    track = track,
                    onClick = { onClick(track.id.toInt()) },
                    onLongClick = { playlistViewModel.deleteTrackFromPlaylist(track) },
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun PlaylistTrackListItem(
    track: Track,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick,
            )
            .padding(start = 12.dp, end = 8.dp, top = 6.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AsyncImage(
            model = track.image.takeIf { it.isNotBlank() },
            contentDescription = track.trackName,
            placeholder = painterResource(id = R.drawable.ic_music),
            error = painterResource(id = R.drawable.ic_music),
            fallback = painterResource(id = R.drawable.ic_music),
            modifier = Modifier.size(58.dp),
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
        ) {
            Text(
                text = track.trackName,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                color = Color(0xFF1A1B22),
            )
            Text(
                text = stringResource(id = R.string.track_artist_and_time, track.artistName, track.trackTime),
                fontSize = 11.sp,
                lineHeight = 14.sp,
                color = Color(0xFFAEAFB4),
            )
        }

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = Color(0xFFA0A2A6),
            modifier = Modifier.size(24.dp),
        )
    }
}

private fun trackDurationSeconds(time: String): Int {
    val parts = time.split(":")
    if (parts.size != 2) return 0
    val min = parts[0].toIntOrNull() ?: 0
    val sec = parts[1].toIntOrNull() ?: 0
    return min * 60 + sec
}
