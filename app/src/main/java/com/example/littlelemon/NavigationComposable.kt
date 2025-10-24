package com.example.littlelemon

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun Navigation(navController: NavHostController, isUserLoggedIn: Boolean) {
    val startDestination = if (isUserLoggedIn) {
        "home"
    } else {
        "onboarding"
    }

    NavHost(navController, startDestination) {
        composable("onboarding") {
            Onboarding(navController)
        }
        composable("home") {
            Home(navController)
        }
        composable("profile") {
            Profile(navController)
        }
    }
}