package com.composechef.tirelire.core.model

/**
 * Le bilan d'un mois.
 *
 * @param balance les revenus moins les dépenses du mois.
 * @param categories la répartition des dépenses, de la plus grosse à la plus petite.
 */
data class MonthSummary(
    val income: Money,
    val expense: Money,
    val balance: Money,
    val categories: List<CategorySpending>,
)
