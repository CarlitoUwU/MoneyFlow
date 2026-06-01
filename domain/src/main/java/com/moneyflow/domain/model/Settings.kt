package com.moneyflow.domain.model

data class Settings(
    val id: Int = 1,
    val currency: String = "PEN",
    val monthlyBudget: Double = 0.0,
    val monthlySavingGoal: Double = 0.0,
    val userName: String = "Usuario",
    val currentStreak: Int = 0,
    val lastTransactionDate: Long? = null,
    val totalPoints: Int = 0
)