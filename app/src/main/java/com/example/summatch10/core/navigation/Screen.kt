package com.example.summatch10.core.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Game : Screen("game")
    object Result : Screen("result/{score}") {
        fun createRoute(score: Int) = "result/$score"
    }
}
