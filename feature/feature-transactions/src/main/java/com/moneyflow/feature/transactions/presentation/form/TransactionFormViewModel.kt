package com.moneyflow.feature.transactions.presentation.form

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moneyflow.domain.model.Transaction
import com.moneyflow.domain.usecase.transaction.AddTransactionUseCase
import com.moneyflow.domain.usecase.transaction.UpdateTransactionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionFormViewModel @Inject constructor(
    private val addTransactionUseCase: AddTransactionUseCase,
    private val updateTransactionUseCase: UpdateTransactionUseCase
) : ViewModel() {

    fun addTransaction(transaction: Transaction) {
        viewModelScope.launch { addTransactionUseCase(transaction) }
    }

    fun updateTransaction(transaction: Transaction) {
        viewModelScope.launch { updateTransactionUseCase(transaction) }
    }
}