package com.example.myapplication

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.practicum.playlistmaker.presentation.FavoritesViewModel
import com.practicum.playlistmaker.presentation.NewPlaylistViewModel
import com.practicum.playlistmaker.presentation.PlaylistsViewModel
import com.practicum.playlistmaker.presentation.SearchViewModel

@Composable
fun PlaylistHost(
    navController: NavController,
    searchViewModel: SearchViewModel,
    playlistsViewModel: PlaylistsViewModel,
    favoritesViewModel: FavoritesViewModel,
    newPlaylistViewModel: NewPlaylistViewModel,
    modifier: Modifier = Modifier,
) {
    val hostController = navController as NavHostController

    fun navigateToSongs() {
        navController.navigate(PlaylistScreen.Songs.route)
    }

    fun navigateToPlaylists() {
        navController.navigate(PlaylistScreen.Playlists.route)
    }

    fun navigateToFavorites() {
        navController.navigate(PlaylistScreen.Favorites.route)
    }

    fun navigateToSettings() {
        navController.navigate(PlaylistScreen.Settings.route)
    }

    fun navigateToTrackDetails(trackId: Long) {
        navController.navigate(PlaylistScreen.trackDetailsRoute(trackId))
    }

    fun navigateToNewPlaylist() {
        navController.navigate(PlaylistScreen.NewPlaylist.route)
    }

    fun navigateToPlaylist(playlistId: Long) {
        navController.navigate(PlaylistScreen.playlistDetailsRoute(playlistId))
    }

    fun navigateBack() {
        navController.popBackStack()
    }

    NavHost(
        navController = hostController,
        startDestination = PlaylistScreen.Main.route,
        modifier = modifier,
    ) {
        composable(route = PlaylistScreen.Main.route) {
            MainScreen(
                onSongsClick = { navigateToSongs() },
                onPlaylistsClick = { navigateToPlaylists() },
                onFavoritesClick = { navigateToFavorites() },
                onSettingsClick = { navigateToSettings() },
            )
        }

        composable(route = PlaylistScreen.Songs.route) {
            SearchScreen(
                onBackClick = { navigateBack() },
                viewModel = searchViewModel,
                onTrackClick = { trackId -> navigateToTrackDetails(trackId) },
            )
        }

        composable(route = PlaylistScreen.Playlists.route) {
            PlaylistsScreen(
                playlistsViewModel = playlistsViewModel,
                addNewPlaylist = { navigateToNewPlaylist() },
                navigateToPlaylist = { id -> navigateToPlaylist(id) },
                navigateBack = { navigateBack() },
            )
        }

        composable(route = PlaylistScreen.Favorites.route) {
            FavoritesScreen(
                favoritesViewModel = favoritesViewModel,
                onTrackClick = { trackId -> navigateToTrackDetails(trackId) },
                onBackClick = { navigateBack() },
            )
        }

        composable(route = PlaylistScreen.NewPlaylist.route) {
            NewPlaylistScreen(
                newPlaylistViewModel = newPlaylistViewModel,
                onSaved = { navigateBack() },
                onBackClick = { navigateBack() },
            )
        }

        composable(
            route = PlaylistScreen.PlaylistDetails.route,
            arguments = listOf(navArgument("playlistId") { type = NavType.LongType }),
        ) { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getLong("playlistId") ?: 0L
            PlaylistDetailsRoute(
                playlistId = playlistId,
                onTrackClick = { trackId -> navigateToTrackDetails(trackId) },
                onBackClick = { navigateBack() },
            )
        }

        composable(
            route = PlaylistScreen.TrackDetails.route,
            arguments = listOf(navArgument("trackId") { type = NavType.LongType }),
        ) { backStackEntry ->
            val trackId = backStackEntry.arguments?.getLong("trackId") ?: 0L
            TrackDetailsRoute(trackId = trackId, onBackClick = { navigateBack() })
        }

        composable(route = PlaylistScreen.Settings.route) {
            SettingsScreen(onBackClick = { navigateBack() })
        }
    }
}
