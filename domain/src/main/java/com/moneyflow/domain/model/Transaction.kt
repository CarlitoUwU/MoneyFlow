package com.moneyflow.domain.model

import java.time.LocalDate

data class Transaction(
    val id: Long = 0,
    val amount: Double,
    val description: String,
    val type: TransactionType,
    val date: LocalDate,
    val categoryId: Long?,
    val categoryName: String? = null,
    val categoryIcon: String? = null,
    val categoryColor: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

enum class TransactionType { INCOME, EXPENSE }