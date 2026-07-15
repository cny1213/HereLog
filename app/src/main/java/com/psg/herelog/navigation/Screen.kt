package com.psg.herelog.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Main : Screen("main")
}