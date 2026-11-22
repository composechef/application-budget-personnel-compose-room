package com.composechef.tirelire.feature.transactions

import com.composechef.tirelire.core.model.Transaction
import java.time.LocalDate

/** Les transactions d'un même jour, affichées sous un même titre. */
data class TransactionDay(
    val date: LocalDate,
    val transactions: List<Transaction>,
)
