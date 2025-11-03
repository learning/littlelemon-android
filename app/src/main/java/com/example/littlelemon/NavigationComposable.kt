package com.example.littlelemon

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun Navigation(navController: NavHostController, isUserLoggedIn: Boolean, innerPadding: PaddingValues) {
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
            Home(navController, modifier = Modifier.padding(innerPadding))
        }
        composable("profile") {
            Profile(navController)
        }
    }
}