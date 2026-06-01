package com.moneyflow.feature.transactions.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moneyflow.domain.model.Transaction
import com.moneyflow.domain.model.TransactionType
import com.moneyflow.domain.repository.CategoryRepository
import com.moneyflow.domain.usecase.transaction.DeleteTransactionUseCase
import com.moneyflow.domain.usecase.transaction.GetTransactionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionsViewModel @Inject constructor(
    private val getTransactionsUseCase: GetTransactionsUseCase,
    private val deleteTransactionUseCase: DeleteTransactionUseCase,
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _filterType = MutableStateFlow<TransactionType?>(null)

    val uiState: StateFlow<TransactionsUiState> = combine(
        _searchQuery.debounce(300).flatMapLatest { query ->
            if (query.isBlank()) getTransactionsUseCase()
            else getTransactionsUseCase.search(query)
        },
        _filterType,
        categoryRepository.getAllCategories()
    ) { transactions, filter, categories ->
        val filtered = if (filter != null) transactions.filter { it.type == filter }
                       else transactions
        TransactionsUiState(
            transactions = filtered,
            categories = categories,
            isLoading = false,
            searchQuery = _searchQuery.value,
            filterType = filter
        )
    }
    .catch { e -> emit(TransactionsUiState(isLoading = false, error = e.message)) }
    .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = TransactionsUiState()
    )

    fun onSearchQueryChange(query: String) { _searchQuery.value = query }

    fun onFilterTypeChange(type: TransactionType?) { _filterType.value = type }

    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            deleteTransactionUseCase(transaction)
        }
    }
}