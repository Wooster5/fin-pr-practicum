package com.example.sprint3

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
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

private enum class Screen {
    MAIN,
    SEARCH,
    SETTINGS,
    DETAILS,
}

@Composable
fun PlaylistHost(navController: NavHostController) {
    fun navigateBack() {
        navController.popBackStack()
    }

    NavHost(navController, startDestination = Screen.MAIN.name) {
        composable(Screen.MAIN.name) {
            MainScreen(
                onSearchClick = { navController.navigate(Screen.SEARCH.name) },
                onSettingsClick = { navController.navigate(Screen.SETTINGS.name) },
            )
        }

        composable(Screen.SEARCH.name) {
            val searchViewModel: SearchViewModel = viewModel(factory = SearchViewModel.Factory)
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
            val trackViewModel: TrackViewModel = viewModel(factory = TrackViewModel.factory(trackId))
            DetailsScreen(trackViewModel, onBackClick = ::navigateBack)
        }

        composable(Screen.SETTINGS.name) {
            SettingsScreen(onBackClick = ::navigateBack)
        }
    }
}
