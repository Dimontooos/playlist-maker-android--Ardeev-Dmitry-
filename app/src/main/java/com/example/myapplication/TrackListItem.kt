package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlistmaker.domain.models.Track

private val YsDisplay = FontFamily(Font(R.font.ys_display_medium_regular))

@Composable
fun TrackListItem(track: Track, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        Image(
            painter = painterResource(id = coverForTrack(track)),
            contentDescription = "Трек ${track.trackName}",
            modifier = Modifier
                .size(36.dp)
                .padding(bottom = 2.dp)
        )

        Column(modifier = Modifier.padding(start = 12.dp)) {
            Text(
                text = track.trackName,
                color = Color(0xFF1A1B22),
                style = TextStyle(
                    fontFamily = YsDisplay,
                    fontWeight = FontWeight.Medium,
                    fontSize = 22.sp,
                    lineHeight = 22.sp,
                )
            )
            Text(
                text = "${track.artistName} • ${track.trackTime}",
                color = Color(0xFFAEAFB4),
                style = TextStyle(
                    fontFamily = YsDisplay,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    lineHeight = 14.sp,
                ),
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

private fun coverForTrack(track: Track): Int {
    return R.drawable.ic_music
}

@Composable
fun TrackScreenContent(track: Track) {
    TrackListItem(track)
}

@Preview(showBackground = true)
@Composable
fun PreviewTrackListItem() {
    val track = Track(
        trackName = "Ржавые трубы",
        artistName = "Казённый Унитаз",
        trackTime = "2:55"
    )
    TrackListItem(track)
}

@Preview(showBackground = true)
@Composable
fun PreviewTrackScreenContent() {
    val track = Track(
        trackName = "Ржавые трубы",
        artistName = "Казённый Унитаз",
        trackTime = "2:55"
    )
    TrackScreenContent(track)
}
