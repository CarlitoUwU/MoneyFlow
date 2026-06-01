package com.moneyflow.feature.reports.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moneyflow.domain.usecase.reports.GetReportsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class ReportsViewModel @Inject constructor(
    getReportsUseCase: GetReportsUseCase
) : ViewModel() {

    val uiState: StateFlow<ReportsUiState> = getReportsUseCase(6)
        .map { ReportsUiState(reports = it, isLoading = false) }
        .catch { e -> emit(ReportsUiState(isLoading = false, error = e.message)) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ReportsUiState())
}