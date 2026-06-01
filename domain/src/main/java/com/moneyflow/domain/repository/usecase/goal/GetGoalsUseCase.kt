package com.moneyflow.domain.usecase.goal

import com.moneyflow.domain.model.Goal
import com.moneyflow.domain.repository.GoalRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetGoalsUseCase @Inject constructor(
    private val goalRepository: GoalRepository
) {
    operator fun invoke(): Flow<List<Goal>> = goalRepository.getAllGoals()
    fun active(): Flow<List<Goal>> = goalRepository.getActiveGoals()
}