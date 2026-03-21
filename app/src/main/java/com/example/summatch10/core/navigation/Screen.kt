package com.example.summatch10.core.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Game : Screen("game/{userName}") {
        fun createRoute(userName: String) = "game/$userName"
    }
    object Result : Screen("result/{userName}/{score}") {
        fun createRoute(userName: String, score: Int) = "result/$userName/$score"
    }
}
