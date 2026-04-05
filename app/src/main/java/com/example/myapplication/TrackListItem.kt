package com.example.myapplication

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
            .padding(horizontal = 2.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(id = coverForTrack(track)),
            contentDescription = "Трек ${track.trackName}",
            modifier = Modifier.size(45.dp),
        )

        Spacer(modifier = Modifier.size(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = track.trackName,
                fontSize = 18.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xFF1A1B22),
                maxLines = 1,
            )
            Text(
                text = "${track.artistName} • ${track.trackTime}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xFFAEAFB4),
                maxLines = 1,
            )
        }

        Spacer(modifier = Modifier.width(8.dp))
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = Color(0xFFAEAFB4),
            modifier = Modifier.size(24.dp),
        )
    }
}

private fun coverForTrack(track: Track): Int {
    return R.drawable.ic_music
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
