package com.moneyflow.domain.model

data class Category(
    val id: Long = 0,
    val name: String,
    val icon: String,
    val color: String,
    val type: CategoryType,
    val isDefault: Boolean = false
)

enum class CategoryType { NEED, WANT, INCOME }