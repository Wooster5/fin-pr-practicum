package com.example.sprint3

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.sprint3.presentation.SearchViewModel
import com.example.sprint3.presentation.TrackViewModel
import com.example.sprint3.ui.main.MainScreen
import com.example.sprint3.ui.search.DetailsScreen
import com.example.sprint3.ui.search.SearchScreen
import com.example.sprint3.ui.settings.SettingsScreen

import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

private enum class Screen {
    MAIN,
    SEARCH,
    SETTINGS,
    DETAILS,
}

@Composable
fun PlaylistHost(
    navController: NavHostController,
    searchViewModel: SearchViewModel,
) {
    fun navigateBack() {
        navController.popBackStack()
    }

    NavHost(navController, startDestination = Screen.MAIN.name) {
        composable(Screen.MAIN.name) {
            MainScreen(
                onSearchClick = {
                    searchViewModel.clearSearch()
                    navController.navigate(Screen.SEARCH.name)
                },
                onSettingsClick = { navController.navigate(Screen.SETTINGS.name) },
            )
        }

        composable(Screen.SEARCH.name) {
            SearchScreen(
                searchViewModel = searchViewModel,
                onTrackClick = { track -> navController.navigate("${Screen.DETAILS.name}/${track.id}") },
                onBackClick = ::navigateBack,
            )
        }

        composable(
            route = "${Screen.DETAILS.name}/{trackId}",
            arguments = listOf(navArgument("trackId") { type = NavType.LongType }),
        ) { entry ->
            val trackId = requireNotNull(entry.arguments).getLong("trackId")
            val trackViewModel: TrackViewModel = koinViewModel { parametersOf(trackId) }
            DetailsScreen(trackViewModel, onBackClick = ::navigateBack)
        }

        composable(Screen.SETTINGS.name) {
            SettingsScreen(onBackClick = ::navigateBack)
        }
    }
}
