package com.moneyflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.moneyflow.app.navigation.MoneyFlowBottomNavBar
import com.moneyflow.app.navigation.MoneyFlowNavHost
import com.moneyflow.core.ui.theme.MoneyFlowTheme
import com.moneyflow.feature.dashboard.presentation.DashboardScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MoneyFlowTheme {

                val navController = rememberNavController()

                Scaffold (
                    bottomBar = {
                        MoneyFlowBottomNavBar(navController)
                    }
                ) { padding ->

                    MoneyFlowNavHost(
                        navController = navController,
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }
}