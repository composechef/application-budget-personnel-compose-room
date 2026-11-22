package com.composechef.tirelire.feature.accountdetail

import com.composechef.tirelire.core.model.Account
import com.composechef.tirelire.core.model.Transaction

sealed interface AccountDetailUiState {
    data object Loading : AccountDetailUiState

    /** Le compte et ses transactions, de la plus récente à la plus ancienne. */
    data class Success(
        val account: Account,
        val transactions: List<Transaction>,
    ) : AccountDetailUiState
}
