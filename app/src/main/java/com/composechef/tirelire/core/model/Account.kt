package com.composechef.tirelire.core.model

/**
 * Un compte : une caisse, un compte en banque, un compte de mobile money…
 *
 * @param balance le solde actuel du compte.
 */
data class Account(
    val id: Long,
    val name: String,
    val type: AccountType,
    val balance: Money,
)
