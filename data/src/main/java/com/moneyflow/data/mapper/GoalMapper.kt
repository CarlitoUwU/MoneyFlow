package com.moneyflow.data.mapper

import com.moneyflow.data.local.entity.GoalEntity
import com.moneyflow.domain.model.Goal

fun GoalEntity.toDomain(): Goal = Goal(
    id = id,
    title = title,
    description = description,
    targetAmount = targetAmount,
    currentAmount = currentAmount,
    icon = icon,
    color = color,
    targetDate = targetDate,
    isCompleted = isCompleted,
    createdAt = createdAt
)

fun Goal.toEntity(): GoalEntity = GoalEntity(
    id = id,
    title = title,
    description = description,
    targetAmount = targetAmount,
    currentAmount = currentAmount,
    icon = icon,
    color = color,
    targetDate = targetDate,
    isCompleted = isCompleted,
    createdAt = createdAt
)