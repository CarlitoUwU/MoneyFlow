package com.moneyflow.data.mapper

import com.moneyflow.data.local.entity.CategoryEntity
import com.moneyflow.domain.model.Category
import com.moneyflow.domain.model.CategoryType

fun CategoryEntity.toDomain(): Category = Category(
    id = id,
    name = name,
    icon = icon,
    color = color,
    type = CategoryType.valueOf(type),
    isDefault = isDefault
)

fun Category.toEntity(): CategoryEntity = CategoryEntity(
    id = id,
    name = name,
    icon = icon,
    color = color,
    type = type.name,
    isDefault = isDefault
)