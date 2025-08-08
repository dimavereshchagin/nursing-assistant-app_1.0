package com.nursingassistant.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.nursingassistant.ui.screens.HomeScreen
import com.nursingassistant.ui.screens.OnboardingScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    var showOnboarding = true // В реальном приложении проверяй SharedPreferences

    if (showOnboarding) {
        OnboardingScreen(onFinish = { /* Перейти к основному экрану */ })
    } else {
        NavHost(navController, startDestination = "home") {
            composable("home") { HomeScreen() }
        }
    }
}