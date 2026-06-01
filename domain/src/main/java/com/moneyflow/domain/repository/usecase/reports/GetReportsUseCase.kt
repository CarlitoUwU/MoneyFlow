package com.moneyflow.domain.usecase.reports

import com.moneyflow.domain.model.MonthlyReport
import com.moneyflow.domain.model.Transaction
import com.moneyflow.domain.model.TransactionType
import com.moneyflow.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject

class GetReportsUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    operator fun invoke(monthsBack: Int = 6): Flow<List<MonthlyReport>> {
        val now = LocalDate.now()
        val start = now.minusMonths(monthsBack.toLong()).withDayOfMonth(1)
        val end = now.withDayOfMonth(now.lengthOfMonth())

        return transactionRepository.getTransactionsByDateRange(start, end).map { transactions ->
            (0 until monthsBack).map { monthOffset ->
                val targetDate = now.minusMonths(monthOffset.toLong())
                val monthStart = targetDate.withDayOfMonth(1)
                val monthEnd = targetDate.withDayOfMonth(targetDate.lengthOfMonth())

                val monthTransactions = transactions.filter {
                    !it.date.isBefore(monthStart) && !it.date.isAfter(monthEnd)
                }

                val income = monthTransactions.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
                val expenses = monthTransactions.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
                val expensesByCategory = monthTransactions
                    .filter { it.type == TransactionType.EXPENSE }
                    .groupBy { it.categoryName ?: "Sin categoría" }
                    .mapValues { (_, txs) -> txs.sumOf { it.amount } }

                MonthlyReport(
                    month = monthStart,
                    income = income,
                    expenses = expenses,
                    savings = income - expenses,
                    expensesByCategory = expensesByCategory
                )
            }.reversed()
        }
    }
}