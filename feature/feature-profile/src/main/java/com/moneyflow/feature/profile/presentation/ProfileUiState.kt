package com.moneyflow.feature.profile.presentation

import com.moneyflow.domain.model.Achievement
import com.moneyflow.domain.model.Settings

data class ProfileUiState(
    val settings: Settings = Settings(),
    val achievements: List<Achievement> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)