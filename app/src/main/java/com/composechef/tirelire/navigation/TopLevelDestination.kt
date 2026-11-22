package com.composechef.tirelire.navigation

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.icon.TirelireIcons

/** Les trois onglets de l'app, affichés dans la barre de navigation. */
enum class TopLevelDestination(
    @StringRes val label: Int,
    val icon: ImageVector,
) {
    Summary(label = R.string.tab_summary, icon = TirelireIcons.Summary),
    Transactions(label = R.string.tab_transactions, icon = TirelireIcons.Transactions),
    Accounts(label = R.string.tab_accounts, icon = TirelireIcons.Accounts),
}
