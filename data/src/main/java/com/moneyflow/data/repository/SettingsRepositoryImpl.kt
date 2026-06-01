package com.moneyflow.data.repository

import com.moneyflow.data.local.dao.SettingsDao
import com.moneyflow.data.local.entity.SettingsEntity
import com.moneyflow.data.mapper.toDomain
import com.moneyflow.data.mapper.toEntity
import com.moneyflow.domain.model.Settings
import com.moneyflow.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val settingsDao: SettingsDao
) : SettingsRepository {

    override fun getSettings(): Flow<Settings> =
        settingsDao.getSettings().map { it?.toDomain() ?: Settings() }

    override suspend fun getSettingsOnce(): Settings =
        settingsDao.getSettingsOnce()?.toDomain() ?: Settings()

    override suspend fun updateSettings(settings: Settings) =
        settingsDao.updateSettings(settings.toEntity())

    override suspend fun initializeSettings() {
        val existing = settingsDao.getSettingsOnce()
        if (existing == null) {
            settingsDao.insertSettings(SettingsEntity())
        }
    }

    override suspend fun updateStreak(streak: Int, lastDate: Long) {
        val current = settingsDao.getSettingsOnce() ?: SettingsEntity()
        settingsDao.updateSettings(
            current.copy(currentStreak = streak, lastTransactionDate = lastDate)
        )
    }
}