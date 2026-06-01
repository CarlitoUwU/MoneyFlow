package com.moneyflow.data.repository

import com.moneyflow.data.local.dao.GoalDao
import com.moneyflow.data.mapper.toDomain
import com.moneyflow.data.mapper.toEntity
import com.moneyflow.domain.model.Goal
import com.moneyflow.domain.repository.GoalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GoalRepositoryImpl @Inject constructor(
    private val goalDao: GoalDao
) : GoalRepository {

    override fun getAllGoals(): Flow<List<Goal>> =
        goalDao.getAllGoals().map { it.map { entity -> entity.toDomain() } }

    override fun getActiveGoals(): Flow<List<Goal>> =
        goalDao.getActiveGoals().map { it.map { entity -> entity.toDomain() } }

    override suspend fun getGoalById(id: Long): Goal? =
        goalDao.getGoalById(id)?.toDomain()

    override suspend fun createGoal(goal: Goal): Long =
        goalDao.insertGoal(goal.toEntity())

    override suspend fun updateGoal(goal: Goal) =
        goalDao.updateGoal(goal.toEntity())

    override suspend fun deleteGoal(goal: Goal) =
        goalDao.deleteGoal(goal.toEntity())
}