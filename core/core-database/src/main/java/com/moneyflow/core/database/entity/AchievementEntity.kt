package com.moneyflow.data.local.entity

import androidx.room.*

@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val icon: String,
    @ColumnInfo(name = "is_unlocked")
    val isUnlocked: Boolean = false,
    @ColumnInfo(name = "unlocked_at")
    val unlockedAt: Long? = null,
    val points: Int = 0
)