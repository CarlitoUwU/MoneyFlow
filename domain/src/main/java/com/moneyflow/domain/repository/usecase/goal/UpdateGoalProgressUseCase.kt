package com.moneyflow.domain.usecase.goal

import com.moneyflow.core.common.result.Result
import com.moneyflow.domain.repository.GoalRepository
import javax.inject.Inject

class UpdateGoalProgressUseCase @Inject constructor(
    private val goalRepository: GoalRepository
) {
    suspend operator fun invoke(goalId: Long, newAmount: Double): Result<Unit> = runCatching {
        val goal = goalRepository.getGoalById(goalId)
            ?: throw IllegalArgumentException("Meta no encontrada")
        val isCompleted = newAmount >= goal.targetAmount
        goalRepository.updateGoal(
            goal.copy(
                currentAmount = newAmount.coerceAtMost(goal.targetAmount),
                isCompleted = isCompleted
            )
        )
    }.fold(
        onSuccess = { Result.Success(Unit) },
        onFailure = { Result.Error(it, it.message) }
    )
}