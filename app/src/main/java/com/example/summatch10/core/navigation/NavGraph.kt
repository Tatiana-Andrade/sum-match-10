package com.example.summatch10.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.summatch10.features.home.HomeScreen
import com.example.summatch10.features.game.GameScreen
import com.example.summatch10.features.result.ResultScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // Pantalla de Inicio
        composable(Screen.Home.route) {
            HomeScreen(onNavigateToGame = { name ->
                navController.navigate(Screen.Game.createRoute(name))
            })
        }

        // Pantalla de Juego
        composable(
            route = Screen.Game.route,
            arguments = listOf(navArgument("userName") { type = NavType.StringType })
        ) { backStackEntry ->
            val userName = backStackEntry.arguments?.getString("userName") ?: ""
            GameScreen(
                userName = userName,
                onNavigateToResult = { score ->
                    navController.navigate(Screen.Result.createRoute(userName, score))
                }
            )
        }

        // Pantalla de Resultados
        composable(
            route = Screen.Result.route,
            arguments = listOf(
                navArgument("userName") { type = NavType.StringType },
                navArgument("score") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val userName = backStackEntry.arguments?.getString("userName") ?: ""
            val score = backStackEntry.arguments?.getInt("score") ?: 0
            ResultScreen(
                userName = userName, 
                score = score,
                onPlayAgain = {
                    navController.navigate(Screen.Game.createRoute(userName)) {
                        popUpTo(Screen.Home.route) { inclusive = false }
                    }
                },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
