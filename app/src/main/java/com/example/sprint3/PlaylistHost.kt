package com.example.sprint3

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

enum class Screen {
    MAIN,
    SEARCH,
    SETTINGS
}

@Composable
fun PlaylistHost(navController: NavHostController) {

    fun navigateToSearch() {
        navController.navigate(Screen.SEARCH.name)
    }

    fun navigateToSettings() {
        navController.navigate(Screen.SETTINGS.name)
    }

    fun navigateBack() {
        navController.popBackStack()
    }

    NavHost(
        navController = navController,
        startDestination = Screen.MAIN.name
    ) {
        composable(route = Screen.MAIN.name) {
            MainScreen(
                onSearchClick = ::navigateToSearch,
                onSettingsClick = ::navigateToSettings
            )
        }

        composable(route = Screen.SEARCH.name) {
            SearchScreen(
                onBackClick = ::navigateBack
            )
        }

        composable(route = Screen.SETTINGS.name) {
            SettingsScreen(
                onBackClick = ::navigateBack
            )
        }
    }
}
