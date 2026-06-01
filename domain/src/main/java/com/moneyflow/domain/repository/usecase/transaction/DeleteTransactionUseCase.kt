package com.moneyflow.domain.usecase.transaction

import com.moneyflow.core.common.result.Result
import com.moneyflow.domain.model.Transaction
import com.moneyflow.domain.repository.TransactionRepository
import javax.inject.Inject

class DeleteTransactionUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction): Result<Unit> = runCatching {
        transactionRepository.deleteTransaction(transaction)
    }.fold(
        onSuccess = { Result.Success(Unit) },
        onFailure = { Result.Error(it, it.message) }
    )
}