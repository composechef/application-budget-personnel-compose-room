package com.composechef.tirelire.core.model

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.icon.TirelireIcons

/** Le type d'un compte, avec son libellé traduit et son icône. */
enum class AccountType(
    @StringRes val labelRes: Int,
    val icon: ImageVector,
) {
    Cash(labelRes = R.string.account_type_cash, icon = TirelireIcons.Cash),
    Bank(labelRes = R.string.account_type_bank, icon = TirelireIcons.Bank),
    MobileMoney(labelRes = R.string.account_type_mobile_money, icon = TirelireIcons.MobileMoney),
    Savings(labelRes = R.string.account_type_savings, icon = TirelireIcons.Savings),
}
