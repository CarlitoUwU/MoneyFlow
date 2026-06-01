package com.moneyflow.domain.usecase.dashboard

import com.moneyflow.domain.model.FinancialHealth
import javax.inject.Inject

class CalculateFinancialHealthUseCase @Inject constructor() {

    operator fun invoke(
        income: Double,
        expenses: Double,
        budget: Double,
        savingsGoal: Double
    ): FinancialHealth {
        if (income == 0.0) return FinancialHealth.REGULAR

        val savingsRate = ((income - expenses) / income) * 100
        val budgetUsage = if (budget > 0) (expenses / budget) * 100 else -1.0

        return when {
            savingsRate >= 30 && (budgetUsage < 0 || budgetUsage <= 80) -> FinancialHealth.EXCELLENT
            savingsRate >= 15 && (budgetUsage < 0 || budgetUsage <= 90) -> FinancialHealth.GOOD
            savingsRate >= 0  && (budgetUsage < 0 || budgetUsage <= 100) -> FinancialHealth.REGULAR
            else -> FinancialHealth.CRITICAL
        }
    }
}