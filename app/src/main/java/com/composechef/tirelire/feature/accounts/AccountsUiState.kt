package com.composechef.tirelire.feature.accounts

import com.composechef.tirelire.core.model.Account

sealed interface AccountsUiState {
    data object Loading : AccountsUiState

    /** L'utilisateur n'a encore créé aucun compte. */
    data object Empty : AccountsUiState

    data class Success(val accounts: List<Account>) : AccountsUiState
}
