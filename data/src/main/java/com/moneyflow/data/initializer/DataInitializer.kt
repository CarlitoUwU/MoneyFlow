package com.moneyflow.data.initializer

import com.moneyflow.domain.repository.AchievementRepository
import com.moneyflow.domain.repository.CategoryRepository
import com.moneyflow.domain.repository.SettingsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DataInitializer @Inject constructor(
    private val categoryRepository: CategoryRepository,
    private val achievementRepository: AchievementRepository,
    private val settingsRepository: SettingsRepository
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun initialize() {
        scope.launch {
            settingsRepository.initializeSettings()
            categoryRepository.initializeDefaultCategories()
            achievementRepository.initializeAchievements()
        }
    }
}