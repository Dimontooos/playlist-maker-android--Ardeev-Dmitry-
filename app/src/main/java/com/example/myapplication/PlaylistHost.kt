package com.example.myapplication

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun PlaylistHost(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    val hostController = navController as NavHostController

    fun navigateToMain() {
        navController.navigate(PlaylistScreen.Main.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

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
            SearchScreen(onBackClick = { navigateBack() })
        }
        composable(route = PlaylistScreen.Settings.route) {
            SettingsScreen(onBackClick = { navigateBack() })
        }
    }
}
