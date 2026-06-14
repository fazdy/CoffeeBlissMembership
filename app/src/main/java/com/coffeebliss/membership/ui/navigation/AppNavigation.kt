package com.coffeebliss.membership.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.coffeebliss.membership.ui.screens.AddMemberScreen
import com.coffeebliss.membership.ui.screens.HomeScreen
import com.coffeebliss.membership.ui.screens.MemberCardScreen
import com.coffeebliss.membership.ui.screens.RewardScreen
import com.coffeebliss.membership.ui.screens.SplashScreen
import com.coffeebliss.membership.ui.screens.TransactionScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.AddMember.route) {
            AddMemberScreen(navController)
        }
        composable(
            route = Screen.MemberCard.route,
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: 0
            MemberCardScreen(navController, memberId)
        }
        composable(
            route = Screen.Transaction.route,
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: 0
            TransactionScreen(navController, memberId)
        }
        composable(
            route = Screen.Reward.route,
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: 0
            RewardScreen(navController, memberId)
        }
    }
}