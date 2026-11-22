package com.composechef.tirelire.core.model

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.icon.TirelireIcons
import com.composechef.tirelire.core.designsystem.theme.CategoryColor

/**
 * Les catégories d'une transaction. Chacune appartient à un type : une catégorie de dépense ne
 * s'utilise que pour une dépense.
 *
 * @param labelRes le libellé traduit de la catégorie.
 * @param color sa couleur, dont le thème fournit la variante claire ou sombre.
 */
enum class Category(
    val type: TransactionType,
    @StringRes val labelRes: Int,
    val icon: ImageVector,
    val color: CategoryColor,
) {
    Food(
        type = TransactionType.Expense,
        labelRes = R.string.category_food,
        icon = TirelireIcons.Food,
        color = CategoryColor.Amber,
    ),
    Transport(
        type = TransactionType.Expense,
        labelRes = R.string.category_transport,
        icon = TirelireIcons.Transport,
        color = CategoryColor.Blue,
    ),
    Housing(
        type = TransactionType.Expense,
        labelRes = R.string.category_housing,
        icon = TirelireIcons.Housing,
        color = CategoryColor.Orange,
    ),
    Bills(
        type = TransactionType.Expense,
        labelRes = R.string.category_bills,
        icon = TirelireIcons.Bills,
        color = CategoryColor.Violet,
    ),
    Health(
        type = TransactionType.Expense,
        labelRes = R.string.category_health,
        icon = TirelireIcons.Health,
        color = CategoryColor.Rose,
    ),
    Leisure(
        type = TransactionType.Expense,
        labelRes = R.string.category_leisure,
        icon = TirelireIcons.Leisure,
        color = CategoryColor.Teal,
    ),
    Shopping(
        type = TransactionType.Expense,
        labelRes = R.string.category_shopping,
        icon = TirelireIcons.Shopping,
        color = CategoryColor.Olive,
    ),
    Education(
        type = TransactionType.Expense,
        labelRes = R.string.category_education,
        icon = TirelireIcons.Education,
        color = CategoryColor.Brown,
    ),
    Family(
        type = TransactionType.Expense,
        labelRes = R.string.category_family,
        icon = TirelireIcons.Family,
        color = CategoryColor.Green,
    ),
    OtherExpense(
        type = TransactionType.Expense,
        labelRes = R.string.category_other_expense,
        icon = TirelireIcons.Other,
        color = CategoryColor.Slate,
    ),
    Salary(
        type = TransactionType.Income,
        labelRes = R.string.category_salary,
        icon = TirelireIcons.Salary,
        color = CategoryColor.Green,
    ),
    Business(
        type = TransactionType.Income,
        labelRes = R.string.category_business,
        icon = TirelireIcons.Business,
        color = CategoryColor.Teal,
    ),
    Gift(
        type = TransactionType.Income,
        labelRes = R.string.category_gift,
        icon = TirelireIcons.Gift,
        color = CategoryColor.Rose,
    ),
    OtherIncome(
        type = TransactionType.Income,
        labelRes = R.string.category_other_income,
        icon = TirelireIcons.Money,
        color = CategoryColor.Slate,
    ),
}
