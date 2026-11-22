package com.composechef.tirelire.core.model

/**
 * Ce qu'on a dépensé dans une catégorie pendant un mois.
 *
 * @param percent la part de ces dépenses dans le total du mois, de 0 à 100.
 */
data class CategorySpending(
    val category: Category,
    val amount: Money,
    val percent: Int,
)
