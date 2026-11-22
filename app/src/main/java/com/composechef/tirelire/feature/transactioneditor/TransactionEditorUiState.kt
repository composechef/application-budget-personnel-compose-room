package com.composechef.tirelire.feature.transactioneditor

import com.composechef.tirelire.core.model.Account
import com.composechef.tirelire.core.model.Transaction

sealed interface TransactionEditorUiState {
    data object Loading : TransactionEditorUiState

    /**
     * Le formulaire peut s'afficher.
     *
     * @param accounts les comptes proposés dans le formulaire.
     * @param initial la transaction à modifier, ou `null` pour une nouvelle transaction.
     */
    data class Ready(
        val accounts: List<Account>,
        val initial: Transaction?,
    ) : TransactionEditorUiState

    /** La transaction est enregistrée ou supprimée : l'éditeur peut se fermer. */
    data object Saved : TransactionEditorUiState
}
