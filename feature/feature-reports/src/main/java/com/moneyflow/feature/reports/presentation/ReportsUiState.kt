package com.moneyflow.feature.reports.presentation

import com.moneyflow.domain.model.MonthlyReport

data class ReportsUiState(
    val reports: List<MonthlyReport> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)