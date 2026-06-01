package com.moneyflow.data.repository

import com.moneyflow.data.local.dao.CategoryDao
import com.moneyflow.data.local.dao.TransactionDao
import com.moneyflow.data.mapper.toDomain
import com.moneyflow.data.mapper.toEntity
import com.moneyflow.domain.model.Transaction
import com.moneyflow.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

class TransactionRepositoryImpl @Inject constructor(
    private val transactionDao: TransactionDao,
    private val categoryDao: CategoryDao
) : TransactionRepository {

    private val dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE

    override fun getAllTransactions(): Flow<List<Transaction>> =
        transactionDao.getAllTransactions().map { entities ->
            entities.map { entity ->
                val category = entity.categoryId?.let { categoryDao.getCategoryById(it) }
                entity.toDomain(
                    categoryName = category?.name,
                    categoryIcon = category?.icon,
                    categoryColor = category?.color
                )
            }
        }

    override fun getTransactionsByDateRange(start: LocalDate, end: LocalDate): Flow<List<Transaction>> =
        transactionDao.getTransactionsByDateRange(
            startDate = start.format(dateFormatter),
            endDate = end.format(dateFormatter)
        ).map { entities ->
            entities.map { entity ->
                val category = entity.categoryId?.let { categoryDao.getCategoryById(it) }
                entity.toDomain(
                    categoryName = category?.name,
                    categoryIcon = category?.icon,
                    categoryColor = category?.color
                )
            }
        }

    override fun getRecentTransactions(limit: Int): Flow<List<Transaction>> =
        transactionDao.getRecentTransactions(limit).map { entities ->
            entities.map { entity ->
                val category = entity.categoryId?.let { categoryDao.getCategoryById(it) }
                entity.toDomain(
                    categoryName = category?.name,
                    categoryIcon = category?.icon,
                    categoryColor = category?.color
                )
            }
        }

    override fun searchTransactions(query: String): Flow<List<Transaction>> =
        transactionDao.searchTransactions(query).map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun getTotalIncomeForPeriod(start: LocalDate, end: LocalDate): Double =
        transactionDao.getTotalIncomeForPeriod(
            startDate = start.format(dateFormatter),
            endDate = end.format(dateFormatter)
        )

    override suspend fun getTotalExpenseForPeriod(start: LocalDate, end: LocalDate): Double =
        transactionDao.getTotalExpenseForPeriod(
            startDate = start.format(dateFormatter),
            endDate = end.format(dateFormatter)
        )

    override suspend fun getTransactionCount(): Int =
        transactionDao.getTransactionCount()

    override suspend fun addTransaction(transaction: Transaction): Long =
        transactionDao.insertTransaction(transaction.toEntity())

    override suspend fun updateTransaction(transaction: Transaction) =
        transactionDao.updateTransaction(transaction.toEntity())

    override suspend fun deleteTransaction(transaction: Transaction) =
        transactionDao.deleteTransaction(transaction.toEntity())

    override suspend fun deleteTransactionById(id: Long) =
        transactionDao.deleteTransactionById(id)
}