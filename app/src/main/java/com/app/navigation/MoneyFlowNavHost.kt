package com.moneyflow.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.moneyflow.feature.dashboard.presentation.DashboardScreen
import com.moneyflow.feature.goals.presentation.GoalsScreen
import com.moneyflow.feature.profile.presentation.ProfileScreen
import com.moneyflow.feature.reports.presentation.ReportsScreen
import com.moneyflow.feature.transactions.presentation.list.TransactionsScreen

@Composable
fun MoneyFlowNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = MoneyFlowDestination.Dashboard.route,
        modifier = modifier
    ) {
        composable(MoneyFlowDestination.Dashboard.route) {
            DashboardScreen(navController = navController)
        }
        composable(MoneyFlowDestination.Transactions.route) {
            TransactionsScreen(navController = navController)
        }
        composable(MoneyFlowDestination.Goals.route) {
            GoalsScreen(navController = navController)
        }
        composable(MoneyFlowDestination.Reports.route) {
            ReportsScreen(navController = navController)
        }
        composable(MoneyFlowDestination.Profile.route) {
            ProfileScreen(navController = navController)
        }
    }
}