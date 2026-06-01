package com.moneyflow.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.moneyflow.core.database.converter.DateConverter
import com.moneyflow.core.database.converter.StringListConverter
import com.moneyflow.data.local.dao.AchievementDao
import com.moneyflow.data.local.dao.CategoryDao
import com.moneyflow.data.local.dao.GoalDao
import com.moneyflow.data.local.dao.SettingsDao
import com.moneyflow.data.local.dao.TransactionDao
import com.moneyflow.data.local.entity.AchievementEntity
import com.moneyflow.data.local.entity.CategoryEntity
import com.moneyflow.data.local.entity.GoalEntity
import com.moneyflow.data.local.entity.SettingsEntity
import com.moneyflow.data.local.entity.TransactionEntity

@Database(
    entities = [
        TransactionEntity::class,
        GoalEntity::class,
        CategoryEntity::class,
        AchievementEntity::class,
        SettingsEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(DateConverter::class, StringListConverter::class)
abstract class MoneyFlowDatabase : RoomDatabase() {

    abstract fun transactionDao(): TransactionDao
    abstract fun goalDao(): GoalDao
    abstract fun categoryDao(): CategoryDao
    abstract fun achievementDao(): AchievementDao
    abstract fun settingsDao(): SettingsDao

    companion object {
        const val DATABASE_NAME = "moneyflow_db"
    }
}