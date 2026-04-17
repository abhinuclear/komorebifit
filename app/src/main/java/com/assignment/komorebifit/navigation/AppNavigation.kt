package com.assignment.komorebifit.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.assignment.komorebifit.data.model.Screen
import com.assignment.komorebifit.ui.screens.DetailScreen
import com.assignment.komorebifit.ui.screens.MoviesShowsScreen
import com.assignment.komorebifit.viewmodel.MoviesViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: MoviesViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.MoviesShows.route
    ) {
        composable(Screen.MoviesShows.route) {
            MoviesShowsScreen(
                viewModel = viewModel,
                onMovieClick = { movieId ->
                    navController.navigate(Screen.Detail.createRoute(movieId))
                }
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("movieId") { type = NavType.IntType })
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt("movieId") ?: 0
            DetailScreen(
                movieId = movieId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}