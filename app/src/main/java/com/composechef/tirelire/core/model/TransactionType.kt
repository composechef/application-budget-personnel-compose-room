package com.composechef.tirelire.core.model

import androidx.annotation.StringRes
import com.composechef.tirelire.R

/** Le type d'une transaction : de l'argent qui sort, ou de l'argent qui entre. */
enum class TransactionType(@StringRes val labelRes: Int) {
    Expense(labelRes = R.string.type_expense),
    Income(labelRes = R.string.type_income),
}
