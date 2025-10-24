package com.example.littlelemon

interface Destinations {
    val route: String
}

object Home: Destinations {
    override val route: String = "home"
}

object Menu: Destinations {
    override val route: String = "menu"
}

object Profile: Destinations {
    override val route: String = "profile"
}