package com.moneyflow.domain.usecase.goal

import com.moneyflow.core.common.result.Result
import com.moneyflow.domain.model.Goal
import com.moneyflow.domain.repository.GoalRepository
import javax.inject.Inject

class CreateGoalUseCase @Inject constructor(
    private val goalRepository: GoalRepository
) {
    suspend operator fun invoke(goal: Goal): Result<Long> = runCatching {
        require(goal.title.isNotBlank()) { "El título no puede estar vacío" }
        require(goal.targetAmount > 0) { "El objetivo debe ser mayor a 0" }
        goalRepository.createGoal(goal)
    }.fold(
        onSuccess = { Result.Success(it) },
        onFailure = { Result.Error(it, it.message) }
    )
}