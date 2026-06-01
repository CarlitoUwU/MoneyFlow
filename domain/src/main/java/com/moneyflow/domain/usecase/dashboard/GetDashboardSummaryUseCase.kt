package com.moneyflow.domain.usecase.dashboard

import com.moneyflow.domain.model.DashboardSummary
import com.moneyflow.domain.repository.SettingsRepository
import com.moneyflow.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import java.time.LocalDate
import javax.inject.Inject

class GetDashboardSummaryUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository,
    private val settingsRepository: SettingsRepository,
    private val calculateFinancialHealthUseCase: CalculateFinancialHealthUseCase,
    private val calculateCurrentStreakUseCase: CalculateCurrentStreakUseCase
) {
    operator fun invoke(): Flow<DashboardSummary> {
        val now = LocalDate.now()
        val startOfMonth = now.withDayOfMonth(1)
        val endOfMonth = now.withDayOfMonth(now.lengthOfMonth())

        return combine(
            transactionRepository.getTransactionsByDateRange(startOfMonth, endOfMonth),
            transactionRepository.getRecentTransactions(5),
            settingsRepository.getSettings()
        ) { monthTransactions, recentTransactions, settings ->

            val monthlyIncome = monthTransactions
                .filter { it.type.name == "INCOME" }
                .sumOf { it.amount }

            val monthlyExpense = monthTransactions
                .filter { it.type.name == "EXPENSE" }
                .sumOf { it.amount }

            val monthlySavings = monthlyIncome - monthlyExpense
            val savingsGoal = settings.monthlySavingGoal

            val savingsProgress = if (savingsGoal > 0)
                (monthlySavings / savingsGoal).toFloat().coerceIn(0f, 1f)
            else 0f

            val financialHealth = calculateFinancialHealthUseCase(
                income = monthlyIncome,
                expenses = monthlyExpense,
                budget = settings.monthlyBudget,
                savingsGoal = savingsGoal
            )

            val streak = calculateCurrentStreakUseCase(settings.lastTransactionDate)

            DashboardSummary(
                currentBalance = monthlySavings,
                monthlyIncome = monthlyIncome,
                monthlyExpense = monthlyExpense,
                monthlySavings = monthlySavings,
                savingsGoal = savingsGoal,
                savingsProgress = savingsProgress,
                recentTransactions = recentTransactions,
                currentStreak = settings.currentStreak,
                financialHealth = financialHealth,
                period = now
            )
        }
    }
}