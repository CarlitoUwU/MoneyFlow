package com.moneyflow.domain.usecase.transaction

import com.moneyflow.core.common.result.Result
import com.moneyflow.domain.model.Transaction
import com.moneyflow.domain.repository.TransactionRepository
import javax.inject.Inject

class AddTransactionUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction): Result<Long> = runCatching {
        require(transaction.amount > 0) { "El monto debe ser mayor a 0" }
        require(transaction.description.isNotBlank()) { "La descripción no puede estar vacía" }
        transactionRepository.addTransaction(transaction)
    }.fold(
        onSuccess = { Result.Success(it) },
        onFailure = { Result.Error(it, it.message) }
    )
}