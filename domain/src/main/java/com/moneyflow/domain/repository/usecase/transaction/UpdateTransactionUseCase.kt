package com.moneyflow.domain.usecase.transaction

import com.moneyflow.core.common.result.Result
import com.moneyflow.domain.model.Transaction
import com.moneyflow.domain.repository.TransactionRepository
import javax.inject.Inject

class UpdateTransactionUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction): Result<Unit> = runCatching {
        require(transaction.id > 0) { "ID de transacción inválido" }
        require(transaction.amount > 0) { "El monto debe ser mayor a 0" }
        transactionRepository.updateTransaction(transaction)
    }.fold(
        onSuccess = { Result.Success(Unit) },
        onFailure = { Result.Error(it, it.message) }
    )
}