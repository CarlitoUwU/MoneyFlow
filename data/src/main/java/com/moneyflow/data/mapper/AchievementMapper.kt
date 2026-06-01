package com.moneyflow.data.mapper

import com.moneyflow.data.local.entity.AchievementEntity
import com.moneyflow.domain.model.Achievement

fun AchievementEntity.toDomain(): Achievement = Achievement(
    id = id,
    title = title,
    description = description,
    icon = icon,
    isUnlocked = isUnlocked,
    unlockedAt = unlockedAt,
    points = points
)

fun Achievement.toEntity(): AchievementEntity = AchievementEntity(
    id = id,
    title = title,
    description = description,
    icon = icon,
    isUnlocked = isUnlocked,
    unlockedAt = unlockedAt,
    points = points
)