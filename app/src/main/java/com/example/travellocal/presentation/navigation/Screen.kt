package com.example.travellocal.presentation.navigation

sealed class Screen(val route: String) {
    object RegisterScreen : Screen("register_screen")
    object LoginScreen : Screen("login_screen")
    object HomeScreen : Screen("home_screen")
    object FavouritesScreen : Screen("favourites_screen")
    object ProfileScreen : Screen("profile_screen")
    object ProfileEditScreen : Screen("profile_edit_screen")
    object TripDetailsScreen : Screen("trip_details_screen/{tripId}") {
        fun createRoute(tripId: Int) = "trip_details_screen/$tripId"
    }
    object RootScreen : Screen("root_screen")
}