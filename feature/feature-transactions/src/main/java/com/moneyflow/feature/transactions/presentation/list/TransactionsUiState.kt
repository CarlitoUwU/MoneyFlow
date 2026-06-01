package com.moneyflow.feature.transactions.presentation.list

import com.moneyflow.domain.model.Category
import com.moneyflow.domain.model.Transaction
import com.moneyflow.domain.model.TransactionType

data class TransactionsUiState(
    val transactions: List<Transaction> = emptyList(),
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = true,
    val searchQuery: String = "",
    val filterType: TransactionType? = null,
    val error: String? = null
)