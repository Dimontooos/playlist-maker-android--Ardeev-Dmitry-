package com.example.myapplication

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.practicum.playlistmaker.presentation.SearchViewModel

@Composable
fun PlaylistHost(
    navController: NavController,
    searchViewModel: SearchViewModel,
    modifier: Modifier = Modifier
) {
    val hostController = navController as NavHostController

    fun navigateToSearch() {
        navController.navigate(PlaylistScreen.Search.route)
    }

    fun navigateToSettings() {
        navController.navigate(PlaylistScreen.Settings.route)
    }

    fun navigateBack() {
        navController.popBackStack()
    }

    NavHost(
        navController = hostController,
        startDestination = PlaylistScreen.Main.route,
        modifier = modifier
    ) {
        composable(route = PlaylistScreen.Main.route) {
            MainScreen(
                onSearchClick = { navigateToSearch() },
                onSettingsClick = { navigateToSettings() }
            )
        }
        composable(route = PlaylistScreen.Search.route) {
            SearchScreen(
                onBackClick = { navigateBack() },
                viewModel = searchViewModel
            )
        }
        composable(route = PlaylistScreen.Settings.route) {
            SettingsScreen(onBackClick = { navigateBack() })
        }
    }
}
