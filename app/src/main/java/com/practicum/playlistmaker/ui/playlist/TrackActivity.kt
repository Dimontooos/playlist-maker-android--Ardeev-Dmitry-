package com.practicum.playlistmaker.ui.playlist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.collectAsState
import com.practicum.playlistmaker.presentation.TrackScreenState
import com.practicum.playlistmaker.presentation.TrackViewModel

class TrackActivity : ComponentActivity() {
    private val viewModel by viewModels<TrackViewModel> { TrackViewModel.getViewModelFactory("123") }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TrackScreen(viewModel)
        }
    }
}

@Composable
fun TrackScreen(viewModel: TrackViewModel) {
    val screenState by viewModel.trackScreenState.collectAsState()

    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
        when (screenState) {
            is TrackScreenState.Content -> {
                TrackScreenContent(viewModel, screenState as TrackScreenState.Content)
            }

            is TrackScreenState.Loading -> {
                CircularProgressIndicator()
            }
        }
    }
}

@Composable
fun TrackScreenContent(viewModel: TrackViewModel, screenState: TrackScreenState.Content) {
    val playerStatus by viewModel.playerStatusState.collectAsState()

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(screenState.trackModel.author)
        Text(screenState.trackModel.name)

        val icon = if (playerStatus.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow
        Button(
            onClick = {
                if (playerStatus.isPlaying) viewModel.pause() else viewModel.play()
            }
        ) {
            Icon(imageVector = icon, contentDescription = null)
        }

        Slider(
            value = playerStatus.progress,
            onValueChange = { viewModel.seek(it) },
            valueRange = 0f..1f,
        )
    }
}
