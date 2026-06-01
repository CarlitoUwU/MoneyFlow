package com.moneyflow.domain.model

import java.time.LocalDate

data class MonthlyReport(
    val month: LocalDate,
    val income: Double,
    val expenses: Double,
    val savings: Double,
    val expensesByCategory: Map<String, Double>
)