package com.moneyflow.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class MoneyFlowDestination(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    data object Dashboard : MoneyFlowDestination(
        route = "dashboard",
        title = "Inicio",
        icon = Icons.Default.Home
    )
    data object Transactions : MoneyFlowDestination(
        route = "transactions",
        title = "Movs.",
        icon = Icons.Default.SwapHoriz
    )
    data object Goals : MoneyFlowDestination(
        route = "goals",
        title = "Metas",
        icon = Icons.Default.TrackChanges
    )
    data object Reports : MoneyFlowDestination(
        route = "reports",
        title = "Reportes",
        icon = Icons.Default.BarChart
    )
    data object Profile : MoneyFlowDestination(
        route = "profile",
        title = "Perfil",
        icon = Icons.Default.Person
    )

    companion object {
        val bottomNavItems = listOf(Dashboard, Transactions, Goals, Reports, Profile)
    }
}