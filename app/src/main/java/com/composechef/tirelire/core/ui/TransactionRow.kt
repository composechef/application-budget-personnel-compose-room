package com.composechef.tirelire.core.ui

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.designsystem.theme.income
import com.composechef.tirelire.core.model.Money
import com.composechef.tirelire.core.model.Transaction
import com.composechef.tirelire.core.model.TransactionType
import com.composechef.tirelire.core.ui.preview.PreviewData
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Une transaction dans une liste : sa catégorie, sa note et son compte, et son montant signé.
 * Une dépense s'affiche avec un `-`, un revenu avec un `+` et la couleur des revenus.
 *
 * @param showAccountName `false` quand la liste ne montre qu'un seul compte.
 * @param showDate `true` quand la liste n'est pas déjà groupée par jour.
 */
@Composable
fun TransactionRow(
    transaction: Transaction,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showAccountName: Boolean = true,
    showDate: Boolean = false,
) {
    val details = listOfNotNull(
        transaction.note.takeIf { it.isNotBlank() },
        transaction.accountName.takeIf { showAccountName },
        transaction.date.format(DateTimeFormatter.ofPattern("d MMM", Locale.FRANCE)).takeIf { showDate },
    ).joinToString(separator = " · ")
    val isIncome = transaction.type == TransactionType.Income
    val signedAmount = if (isIncome) {
        transaction.amount
    } else {
        Money(cents = -transaction.amount.cents)
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        CategoryIcon(category = transaction.category)
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(transaction.category.labelRes),
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (details.isNotEmpty()) {
                Text(
                    text = details,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        MoneyText(
            money = signedAmount,
            style = MaterialTheme.typography.titleSmall,
            color = if (isIncome) MaterialTheme.colorScheme.income else MaterialTheme.colorScheme.onSurface,
            alwaysShowSign = true,
        )
    }
}

@Preview(name = "Clair", showBackground = true)
@Preview(name = "Sombre", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun TransactionRowPreview() {
    TirelireTheme {
        Surface {
            Column {
                TransactionRow(transaction = PreviewData.transactions[0], onClick = {})
                TransactionRow(transaction = PreviewData.transactions[3], onClick = {})
                TransactionRow(transaction = PreviewData.transactions[8], onClick = {})
            }
        }
    }
}
