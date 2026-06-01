package com.moneyflow.domain.repository

import com.moneyflow.domain.model.Transaction
import com.moneyflow.domain.model.TransactionType
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface TransactionRepository {
    fun getAllTransactions(): Flow<List<Transaction>>
    fun getTransactionsByDateRange(start: LocalDate, end: LocalDate): Flow<List<Transaction>>
    fun getRecentTransactions(limit: Int = 5): Flow<List<Transaction>>
    fun searchTransactions(query: String): Flow<List<Transaction>>
    suspend fun getTotalIncomeForPeriod(start: LocalDate, end: LocalDate): Double
    suspend fun getTotalExpenseForPeriod(start: LocalDate, end: LocalDate): Double
    suspend fun getTransactionCount(): Int
    suspend fun addTransaction(transaction: Transaction): Long
    suspend fun updateTransaction(transaction: Transaction)
    suspend fun deleteTransaction(transaction: Transaction)
    suspend fun deleteTransactionById(id: Long)
}