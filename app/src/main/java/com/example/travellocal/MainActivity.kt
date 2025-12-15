package com.example.travellocal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.travellocal.presentation.favourites.FavouritesScreen
import com.example.travellocal.presentation.home.HomeScreen
import com.example.travellocal.presentation.login.LoginScreen
import com.example.travellocal.presentation.navigation.Screen
import com.example.travellocal.presentation.profile.ProfileEditScreen
import com.example.travellocal.presentation.profile.ProfileScreen
import com.example.travellocal.presentation.register.RegisterScreen
import com.example.travellocal.presentation.root.RootViewModel
import com.example.travellocal.presentation.tripdetails.TripDetailsScreen
import com.example.travellocal.ui.theme.TravelLocalTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TravelLocalTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val rootViewModel: RootViewModel = hiltViewModel()
                    val isAuthenticated by rootViewModel.isAuthenticated.collectAsState(initial = null)
                    val navController = rememberNavController()

                    if (isAuthenticated == null) {
                        return@Surface
                    }

                    val startDestination = if (isAuthenticated == true) {
                        Screen.HomeScreen.route
                    } else {
                        Screen.LoginScreen.route
                    }

                    NavHost(
                        navController = navController,
                        startDestination = startDestination
                    ) {
                        composable(Screen.LoginScreen.route) {
                            LoginScreen(
                                onLoginSuccess = {
                                    navController.navigate(Screen.HomeScreen.route) {
                                        popUpTo(Screen.LoginScreen.route) { inclusive = true }
                                    }
                                },
                                onNavigateToRegister = {
                                    navController.navigate(Screen.RegisterScreen.route)
                                }
                            )
                        }

                        composable(Screen.RegisterScreen.route) {
                            RegisterScreen(
                                onRegistrationSuccess = {
                                    navController.navigate(Screen.HomeScreen.route) {
                                        popUpTo(Screen.RegisterScreen.route) { inclusive = true }
                                    }
                                },
                                onNavigateToLogin = {
                                    navController.navigate(Screen.LoginScreen.route)
                                }
                            )
                        }


                        composable(Screen.HomeScreen.route) {
                            HomeScreen(
                                onNavigateToDetails = { tripId ->
                                    navController.navigate(Screen.TripDetailsScreen.createRoute(tripId))
                                },
                                onNavigateToFavourites = {
                                    navController.navigate(Screen.FavouritesScreen.route) {
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                onNavigateToProfile = {
                                    navController.navigate(Screen.ProfileScreen.route) {
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }

                        composable(Screen.FavouritesScreen.route) {
                            FavouritesScreen(
                                onBackClick = { navController.popBackStack() },
                                onTripClick = { tripId ->
                                    navController.navigate(Screen.TripDetailsScreen.createRoute(tripId))
                                },
                                onNavigateToHome = {
                                    navController.navigate(Screen.HomeScreen.route) {
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                onNavigateToProfile = {
                                    navController.navigate(Screen.ProfileScreen.route) {
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }

                        composable(Screen.ProfileScreen.route) {
                            ProfileScreen(
                                onNavigateToEdit = {
                                    navController.navigate(Screen.ProfileEditScreen.route)
                                },
                                onNavigateToHome = {
                                    navController.navigate(Screen.HomeScreen.route) {
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                onNavigateToFavourites = {
                                    navController.navigate(Screen.FavouritesScreen.route) {
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }

                        composable(Screen.ProfileEditScreen.route) {
                            ProfileEditScreen(
                                onBackClick = navController::popBackStack
                            )
                        }

                        composable(
                            route = Screen.TripDetailsScreen.route,
                            arguments = listOf(
                                navArgument("tripId") { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            val tripId = backStackEntry.arguments?.getInt("tripId") ?: return@composable

                            TripDetailsScreen(
                                tripId = tripId,
                                onBackClick = navController::popBackStack
                            )
                        }
                    }
                }
            }
        }
    }
}