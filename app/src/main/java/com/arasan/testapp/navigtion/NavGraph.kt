package com.arasan.testapp.navigtion

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.arasan.testapp.ui.daily_recommendation.DailyRecommendationScreen
import com.arasan.testapp.ui.home.HomeScreen
import com.arasan.testapp.ui.profile.ProfileScreen

@Composable
fun NavGraph (navController: NavHostController){
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController)
        }
        composable("daily_recommendation") {
            DailyRecommendationScreen(navController)
        }
        composable("profile") {
            ProfileScreen(navController)
        }
    }
}