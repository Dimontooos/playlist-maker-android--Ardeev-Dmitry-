package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.practicum.playlistmaker.presentation.FavoritesViewModel
import com.practicum.playlistmaker.presentation.NewPlaylistViewModel
import com.practicum.playlistmaker.presentation.PlaylistsViewModel
import com.practicum.playlistmaker.presentation.SearchViewModel

class MainActivity : ComponentActivity() {
    private val searchViewModel by viewModels<SearchViewModel> { SearchViewModel.getViewModelFactory() }
    private val playlistsViewModel by viewModels<PlaylistsViewModel> { PlaylistsViewModel.getViewModelFactory() }
    private val favoritesViewModel by viewModels<FavoritesViewModel> { FavoritesViewModel.getViewModelFactory() }
    private val newPlaylistViewModel by viewModels<NewPlaylistViewModel> { NewPlaylistViewModel.getViewModelFactory() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()
                PlaylistHost(
                    navController = navController,
                    searchViewModel = searchViewModel,
                    playlistsViewModel = playlistsViewModel,
                    favoritesViewModel = favoritesViewModel,
                    newPlaylistViewModel = newPlaylistViewModel,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
fun MainScreen(
    onSongsClick: () -> Unit,
    onPlaylistsClick: () -> Unit,
    onFavoritesClick: () -> Unit,
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.background(color = Color(0xFF3772D8))
    ) {
        Text(
            text = stringResource(id = R.string.app_name),
            color = Color.White,
            fontFamily = FontFamily(Font(R.font.ys_display_medium_regular)),
            fontWeight = FontWeight.Medium,
            fontSize = 22.sp,
            lineHeight = 22.sp,
            letterSpacing = 0.sp,
            modifier = Modifier
                .statusBarsPadding()
                .padding(start = 20.dp, top = 16.dp, bottom = 30.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp)
                )
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MainMenuItem(
                title = stringResource(id = R.string.search_button_title),
                icon = Icons.Outlined.Search,
                onClick = onSongsClick
            )
            MainMenuItem(
                title = stringResource(id = R.string.playlists_button_title),
                icon = Icons.Filled.LibraryMusic,
                onClick = onPlaylistsClick
            )
            MainMenuItem(
                title = stringResource(id = R.string.favorites_button_title),
                icon = Icons.Outlined.FavoriteBorder,
                onClick = onFavoritesClick
            )
            MainMenuItem(
                title = stringResource(id = R.string.settings_button_title),
                icon = Icons.Filled.Settings,
                onClick = onSettingsClick
            )
        }
    }
}

@Composable
private fun MainMenuItem(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .clickable(onClick = onClick)
            .padding(top = 18.dp, end = 1.dp, bottom = 18.dp, start = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFF202124)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = title,
                fontFamily = FontFamily(Font(R.font.ys_display_medium_regular)),
                fontWeight = FontWeight.Medium,
                color = Color(0xFF202124),
                fontSize = 22.sp,
                lineHeight = 22.sp,
                letterSpacing = 0.sp,
                textAlign = TextAlign.Center
            )
        }
        Box(contentAlignment = Alignment.CenterEnd) {
            Icon(
                imageVector = Icons.Rounded.KeyboardArrowRight,
                contentDescription = null,
                tint = Color(0xFF9E9E9E),
                modifier = Modifier.offset(x = (-20).dp)
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 780)
@Composable
fun MainScreenPreview() {
    MyApplicationTheme {
        MainScreen(onSongsClick = {}, onPlaylistsClick = {}, onFavoritesClick = {}, onSettingsClick = {})
    }
}
