package com.example.movieswatcher.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.movieswatcher.data.model.TitleType
import com.example.movieswatcher.ui.screens.DetailsScreen
import com.example.movieswatcher.ui.screens.HomeScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Details : Screen("details/{titleId}/{titleType}") {
        fun createRoute(titleId: Int, titleType: TitleType): String {
            return "details/$titleId/${titleType.name}"
        }
    }
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onTitleClick = { title ->
                    navController.navigate(
                        Screen.Details.createRoute(title.id, title.type)
                    )
                }
            )
        }

        composable(
            route = Screen.Details.route,
            arguments = listOf(
                navArgument("titleId") { type = NavType.IntType },
                navArgument("titleType") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val titleId = backStackEntry.arguments?.getInt("titleId") ?: 0
            val titleTypeString = backStackEntry.arguments?.getString("titleType") ?: "MOVIE"
            val titleType = try {
                TitleType.valueOf(titleTypeString)
            } catch (e: Exception) {
                TitleType.MOVIE
            }

            DetailsScreen(
                titleId = titleId,
                titleType = titleType,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}