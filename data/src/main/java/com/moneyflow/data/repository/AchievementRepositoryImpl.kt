package com.moneyflow.data.repository

import com.moneyflow.data.local.dao.AchievementDao
import com.moneyflow.data.local.entity.AchievementEntity
import com.moneyflow.data.mapper.toDomain
import com.moneyflow.domain.model.Achievement
import com.moneyflow.domain.repository.AchievementRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AchievementRepositoryImpl @Inject constructor(
    private val achievementDao: AchievementDao
) : AchievementRepository {

    override fun getAllAchievements(): Flow<List<Achievement>> =
        achievementDao.getAllAchievements().map { it.map { e -> e.toDomain() } }

    override fun getUnlockedAchievements(): Flow<List<Achievement>> =
        achievementDao.getUnlockedAchievements().map { it.map { e -> e.toDomain() } }

    override suspend fun unlockAchievement(achievementId: String) {
        val achievement = achievementDao.getAchievementById(achievementId)
        if (achievement != null && !achievement.isUnlocked) {
            achievementDao.updateAchievement(
                achievement.copy(isUnlocked = true, unlockedAt = System.currentTimeMillis())
            )
        }
    }

    override suspend fun initializeAchievements() {
        defaultAchievements().forEach { achievementDao.insertAchievement(it) }
    }

    private fun defaultAchievements(): List<AchievementEntity> = listOf(
        AchievementEntity(
            id = "FIRST_TRANSACTION",
            title = "Primer Paso",
            description = "Registra tu primer movimiento",
            icon = "emoji_events",
            points = 10
        ),
        AchievementEntity(
            id = "TEN_TRANSACTIONS",
            title = "Tomando el Ritmo",
            description = "Registra 10 movimientos",
            icon = "star",
            points = 25
        ),
        AchievementEntity(
            id = "FIFTY_TRANSACTIONS",
            title = "Maestro del Registro",
            description = "Registra 50 movimientos",
            icon = "military_tech",
            points = 100
        ),
        AchievementEntity(
            id = "FIRST_GOAL",
            title = "Soñador",
            description = "Crea tu primera meta de ahorro",
            icon = "flag",
            points = 20
        ),
        AchievementEntity(
            id = "FIRST_GOAL_COMPLETED",
            title = "¡Meta Cumplida!",
            description = "Completa tu primera meta de ahorro",
            icon = "workspace_premium",
            points = 150
        ),
        AchievementEntity(
            id = "STREAK_7",
            title = "Semana Perfecta",
            description = "Registra movimientos 7 días seguidos",
            icon = "local_fire_department",
            points = 50
        ),
        AchievementEntity(
            id = "STREAK_30",
            title = "Mes Impecable",
            description = "Registra movimientos 30 días seguidos",
            icon = "whatshot",
            points = 300
        ),
        AchievementEntity(
            id = "SAVER",
            title = "Ahorrador",
            description = "Ahorra más del 20% de tus ingresos en un mes",
            icon = "savings",
            points = 75
        ),
        AchievementEntity(
            id = "BUDGET_KEEPER",
            title = "Disciplinado",
            description = "Mantente dentro del presupuesto un mes completo",
            icon = "verified",
            points = 100
        ),
    )
}