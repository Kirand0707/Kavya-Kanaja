package com.example.kavyakanaja.navigation

import com.example.kavyakanaja.ui.screens.ProfileScreen
import com.example.kavyakanaja.ui.screens.SplashScreen
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import com.example.kavyakanaja.ui.screens.FavoritesScreen
import androidx.compose.ui.platform.LocalContext
import com.example.kavyakanaja.data.local.JsonPoemReader
import com.example.kavyakanaja.viewmodel.PoemViewModel
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.kavyakanaja.ui.screens.HomeScreen
import com.example.kavyakanaja.ui.screens.PoemDetailScreen



@Composable
fun AppNavigation(
    darkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit
) {

    val navController = rememberNavController()

    val poemViewModel = remember {
        PoemViewModel()
    }

    val context = LocalContext.current

    val poems = JsonPoemReader.loadPoems(context)

    poemViewModel.loadPoems(poems)

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {

            SplashScreen(
                onNavigateToHome = {

                    navController.navigate("home") {

                        popUpTo("splash") {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable("home") {

            HomeScreen(
                navController = navController,
                poems = poemViewModel.poems
            )
        }

        composable("favorites") {

            FavoritesScreen(
                navController = navController,
                poems = poemViewModel.poems
            )
        }

        composable("profile") {

            ProfileScreen(
                navController = navController,
                darkTheme = darkTheme,
                onThemeChange = onThemeChange
            )
        }

        composable(
            route = "detail/{poemId}",

            enterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.
                    SlideDirection.Left,

                    animationSpec = tween(400)
                )
            },

            exitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.
                    SlideDirection.Right,

                    animationSpec = tween(400)
                )
            }
        ) { backStackEntry ->

            val poemId =
                backStackEntry.arguments?.getString("poemId")

            val poem =
                poemViewModel.getPoemById(poemId ?: "")

            poem?.let {

                PoemDetailScreen(
                    poem = it,
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}