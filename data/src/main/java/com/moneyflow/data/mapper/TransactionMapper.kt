package com.moneyflow.data.mapper

import com.moneyflow.data.local.entity.TransactionEntity
import com.moneyflow.domain.model.Transaction
import com.moneyflow.domain.model.TransactionType

fun TransactionEntity.toDomain(
    categoryName: String? = null,
    categoryIcon: String? = null,
    categoryColor: String? = null
): Transaction = Transaction(
    id = id,
    amount = amount,
    description = description,
    type = TransactionType.valueOf(type),
    date = date,
    categoryId = categoryId,
    categoryName = categoryName,
    categoryIcon = categoryIcon,
    categoryColor = categoryColor,
    createdAt = createdAt
)

fun Transaction.toEntity(): TransactionEntity = TransactionEntity(
    id = id,
    amount = amount,
    description = description,
    type = type.name,
    date = date,
    categoryId = categoryId,
    createdAt = createdAt
)