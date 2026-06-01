package com.moneyflow.core.database.di

import android.content.Context
import androidx.room.Room
import com.moneyflow.core.database.MoneyFlowDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideMoneyFlowDatabase(
        @ApplicationContext context: Context
    ): MoneyFlowDatabase = Room.databaseBuilder(
        context,
        MoneyFlowDatabase::class.java,
        MoneyFlowDatabase.DATABASE_NAME
    )
        .fallbackToDestructiveMigrationFrom()
        .build()
}