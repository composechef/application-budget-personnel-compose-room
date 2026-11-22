package com.composechef.tirelire.feature.transactions

import java.time.YearMonth

sealed interface TransactionsUiState {
    data object Loading : TransactionsUiState

    /** Aucune transaction pendant [month]. */
    data class Empty(val month: YearMonth) : TransactionsUiState

    /** Les transactions de [month], du jour le plus récent au plus ancien. */
    data class Success(
        val month: YearMonth,
        val days: List<TransactionDay>,
    ) : TransactionsUiState
}
