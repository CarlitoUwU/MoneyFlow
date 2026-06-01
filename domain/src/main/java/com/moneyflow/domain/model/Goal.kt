package com.moneyflow.domain.model

import java.time.LocalDate

data class Goal(
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val targetAmount: Double,
    val currentAmount: Double = 0.0,
    val icon: String = "savings",
    val color: String = "#4CAF50",
    val targetDate: LocalDate? = null,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) {
    val progressPercentage: Float
        get() = if (targetAmount <= 0) 0f
                else (currentAmount / targetAmount).toFloat().coerceIn(0f, 1f)

    val remainingAmount: Double
        get() = (targetAmount - currentAmount).coerceAtLeast(0.0)
}