package com.moneyflow.domain.usecase.transaction

import com.moneyflow.domain.model.Transaction
import com.moneyflow.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTransactionsUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    operator fun invoke(): Flow<List<Transaction>> =
        transactionRepository.getAllTransactions()

    fun search(query: String): Flow<List<Transaction>> =
        transactionRepository.searchTransactions(query)

    fun recent(limit: Int = 5): Flow<List<Transaction>> =
        transactionRepository.getRecentTransactions(limit)
}