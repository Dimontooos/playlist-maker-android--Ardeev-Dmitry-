package com.example.myapplication

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.practicum.playlistmaker.domain.models.Track

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TrackListItem(
    track: Track,
    onLongClick: (() -> Unit)? = null,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = onClick,
                onLongClick = { onLongClick?.invoke() },
            )
            .padding(start = 6.dp, end = 12.dp, top = 8.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AsyncImage(
            model = track.image.takeIf { it.isNotBlank() },
            contentDescription = stringResource(id = R.string.track_content_description, track.trackName),
            placeholder = painterResource(id = R.drawable.ic_music),
            error = painterResource(id = R.drawable.ic_music),
            fallback = painterResource(id = R.drawable.ic_music),
            modifier = Modifier.size(45.dp),
            contentScale = ContentScale.Crop,
        )

        Spacer(modifier = Modifier.size(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = track.trackName,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF1A1B22),
                maxLines = 1,
            )
            Text(
                text = stringResource(id = R.string.track_artist_and_time, track.artistName, track.trackTime),
                fontSize = 13.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xFFAEAFB4),
                maxLines = 1,
            )
        }

        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = Color(0xFFA0A2A6),
            modifier = Modifier.size(24.dp),
        )
    }
}

@Composable
fun TrackScreenContent(track: Track) {
    TrackListItem(track = track, onClick = {})
}

@Preview(showBackground = true)
@Composable
fun PreviewTrackListItem() {
    val track = Track(
        id = 1,
        trackName = "No Reply",
        artistName = "The Beatles",
        trackTime = "5:12",
        image = "",
        favorite = false,
        playlistId = 0,
    )
    TrackListItem(track = track, onClick = {})
}

@Preview(showBackground = true)
@Composable
fun PreviewTrackScreenContent() {
    val track = Track(
        id = 1,
        trackName = "No Reply",
        artistName = "The Beatles",
        trackTime = "5:12",
        image = "",
        favorite = false,
        playlistId = 0,
    )
    TrackScreenContent(track)
}
