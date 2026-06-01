package com.moneyflow.feature.profile.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moneyflow.domain.model.Settings
import com.moneyflow.domain.repository.AchievementRepository
import com.moneyflow.domain.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
    private val achievementRepository: AchievementRepository
) : ViewModel() {

    val uiState: StateFlow<ProfileUiState> = combine(
        settingsRepository.getSettings(),
        achievementRepository.getAllAchievements()
    ) { settings, achievements ->
        ProfileUiState(settings = settings, achievements = achievements, isLoading = false)
    }
    .catch { e -> emit(ProfileUiState(isLoading = false, error = e.message)) }
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProfileUiState())

    fun updateSettings(settings: Settings) {
        viewModelScope.launch { settingsRepository.updateSettings(settings) }
    }
}