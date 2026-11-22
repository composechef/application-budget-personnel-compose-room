package com.composechef.tirelire.feature.summary.component

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.icon.TirelireIcons
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.designsystem.theme.expense
import com.composechef.tirelire.core.designsystem.theme.income
import com.composechef.tirelire.core.model.Money
import com.composechef.tirelire.core.model.MonthSummary
import com.composechef.tirelire.core.ui.MoneyText
import com.composechef.tirelire.core.ui.preview.PreviewData

/** Le solde du mois en grand, avec les revenus et les dépenses en dessous. */
@Composable
fun MonthBalance(summary: MonthSummary, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Column {
            Text(
                text = stringResource(R.string.month_balance),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            MoneyText(
                money = summary.balance,
                style = MaterialTheme.typography.displaySmall,
                alwaysShowSign = true,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AmountTile(
                label = stringResource(R.string.income),
                icon = TirelireIcons.Income,
                iconColor = MaterialTheme.colorScheme.income,
                money = summary.income,
                modifier = Modifier.weight(1f),
            )
            AmountTile(
                label = stringResource(R.string.expenses),
                icon = TirelireIcons.Expense,
                iconColor = MaterialTheme.colorScheme.expense,
                money = summary.expense,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun AmountTile(
    label: String,
    icon: ImageVector,
    iconColor: Color,
    money: Money,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainer,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = iconColor,
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            MoneyText(money = money, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Preview(name = "Clair", widthDp = 393, showBackground = true)
@Preview(name = "Sombre", widthDp = 393, showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun MonthBalancePreview() {
    TirelireTheme {
        Surface {
            MonthBalance(summary = PreviewData.summary, modifier = Modifier.padding(16.dp))
        }
    }
}
