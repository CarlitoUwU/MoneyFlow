package com.moneyflow.domain.model

import java.time.LocalDate

data class DashboardSummary(
    val currentBalance: Double,
    val monthlyIncome: Double,
    val monthlyExpense: Double,
    val monthlySavings: Double,
    val savingsGoal: Double,
    val savingsProgress: Float,
    val recentTransactions: List<Transaction>,
    val currentStreak: Int,
    val financialHealth: FinancialHealth,
    val period: LocalDate = LocalDate.now()
)