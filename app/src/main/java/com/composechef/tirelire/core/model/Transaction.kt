package com.composechef.tirelire.core.model

import java.time.LocalDate

/**
 * Une dépense ou un revenu sur un compte.
 *
 * [amount] est toujours positif : c'est [type] qui dit si l'argent entre ou sort.
 */
data class Transaction(
    val id: Long,
    val accountId: Long,
    val accountName: String,
    val type: TransactionType,
    val category: Category,
    val amount: Money,
    val date: LocalDate,
    val note: String,
)
