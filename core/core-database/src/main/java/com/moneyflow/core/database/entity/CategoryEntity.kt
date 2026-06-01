package com.moneyflow.data.local.entity

import androidx.room.*

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val icon: String,
    val color: String,
    val type: String,
    @ColumnInfo(name = "is_default")
    val isDefault: Boolean = false
)