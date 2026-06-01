package com.moneyflow.feature.goals.presentation

import com.moneyflow.domain.model.Goal

data class GoalsUiState(
    val goals: List<Goal> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)