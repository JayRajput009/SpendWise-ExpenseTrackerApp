package com.example.spendwise_expensetrackerapp

import AddExpenseScreen
import AddMoneyScreen
import HomeScreen
import SeeAllScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Navigation()
        }
    }
}

@Composable
fun Navigation() {
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController, startDestination = "SplashScreen"
    ) {

        // Splash Screen
        composable("SplashScreen") {
            SplashScreen(navController)
        }

        // Home Screen
        composable("HomeScreen") {
            HomeScreen(navController)
        }

        // See All Screen
        composable("SeeAllScreen") {
            SeeAllScreen(navController)
        }

        // Add money screen
        composable("AddMoneyScreen") {
            AddMoneyScreen(navController)
        }

        // Add expense screen
        composable("AddExpenseScreen") {
            AddExpenseScreen(navController)
        }

    }
}



