package com.moneyflow.data.di

import com.moneyflow.core.database.MoneyFlowDatabase
import com.moneyflow.data.repository.*
import com.moneyflow.domain.repository.*
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    @Singleton
    abstract fun bindTransactionRepository(
        impl: TransactionRepositoryImpl
    ): TransactionRepository

    @Binds
    @Singleton
    abstract fun bindGoalRepository(
        impl: GoalRepositoryImpl
    ): GoalRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(
        impl: CategoryRepositoryImpl
    ): CategoryRepository

    @Binds
    @Singleton
    abstract fun bindAchievementRepository(
        impl: AchievementRepositoryImpl
    ): AchievementRepository

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(
        impl: SettingsRepositoryImpl
    ): SettingsRepository
}

@Module
@InstallIn(SingletonComponent::class)
object DaoModule {

    @Provides
    fun provideTransactionDao(db: MoneyFlowDatabase) = db.transactionDao()

    @Provides
    fun provideGoalDao(db: MoneyFlowDatabase) = db.goalDao()

    @Provides
    fun provideCategoryDao(db: MoneyFlowDatabase) = db.categoryDao()

    @Provides
    fun provideAchievementDao(db: MoneyFlowDatabase) = db.achievementDao()

    @Provides
    fun provideSettingsDao(db: MoneyFlowDatabase) = db.settingsDao()
}