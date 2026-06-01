package com.moneyflow.data.local.entity

import androidx.room.*

@Entity(tableName = "settings")
data class SettingsEntity(
    @PrimaryKey
    val id: Int = 1,
    val currency: String = "PEN",
    @ColumnInfo(name = "monthly_budget")
    val monthlyBudget: Double = 0.0,
    @ColumnInfo(name = "monthly_saving_goal")
    val monthlySavingGoal: Double = 0.0,
    @ColumnInfo(name = "user_name")
    val userName: String = "Usuario",
    @ColumnInfo(name = "current_streak")
    val currentStreak: Int = 0,
    @ColumnInfo(name = "last_transaction_date")
    val lastTransactionDate: Long? = null,
    @ColumnInfo(name = "total_points")
    val totalPoints: Int = 0
)