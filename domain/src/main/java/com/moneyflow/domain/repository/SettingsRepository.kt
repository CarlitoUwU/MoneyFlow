package com.moneyflow.domain.repository

import com.moneyflow.domain.model.Settings
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun getSettings(): Flow<Settings>
    suspend fun getSettingsOnce(): Settings
    suspend fun updateSettings(settings: Settings)
    suspend fun initializeSettings()
    suspend fun updateStreak(streak: Int, lastDate: Long)
}