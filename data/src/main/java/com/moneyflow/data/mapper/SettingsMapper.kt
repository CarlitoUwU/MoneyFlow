package com.moneyflow.data.mapper

import com.moneyflow.data.local.entity.SettingsEntity
import com.moneyflow.domain.model.Settings

fun SettingsEntity.toDomain(): Settings = Settings(
    id = id,
    currency = currency,
    monthlyBudget = monthlyBudget,
    monthlySavingGoal = monthlySavingGoal,
    userName = userName,
    currentStreak = currentStreak,
    lastTransactionDate = lastTransactionDate,
    totalPoints = totalPoints
)

fun Settings.toEntity(): SettingsEntity = SettingsEntity(
    id = id,
    currency = currency,
    monthlyBudget = monthlyBudget,
    monthlySavingGoal = monthlySavingGoal,
    userName = userName,
    currentStreak = currentStreak,
    lastTransactionDate = lastTransactionDate,
    totalPoints = totalPoints
)