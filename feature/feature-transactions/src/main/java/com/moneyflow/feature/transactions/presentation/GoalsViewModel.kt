package com.moneyflow.feature.goals.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moneyflow.domain.model.Goal
import com.moneyflow.domain.usecase.goal.CreateGoalUseCase
import com.moneyflow.domain.usecase.goal.GetGoalsUseCase
import com.moneyflow.domain.usecase.goal.UpdateGoalProgressUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GoalsViewModel @Inject constructor(
    private val getGoalsUseCase: GetGoalsUseCase,
    private val createGoalUseCase: CreateGoalUseCase,
    private val updateGoalProgressUseCase: UpdateGoalProgressUseCase
) : ViewModel() {

    val uiState: StateFlow<GoalsUiState> = getGoalsUseCase()
        .map { GoalsUiState(goals = it, isLoading = false) }
        .catch { e -> emit(GoalsUiState(isLoading = false, error = e.message)) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), GoalsUiState())

    fun createGoal(goal: Goal) {
        viewModelScope.launch { createGoalUseCase(goal) }
    }

    fun updateProgress(goalId: Long, amount: Double) {
        viewModelScope.launch { updateGoalProgressUseCase(goalId, amount) }
    }
}