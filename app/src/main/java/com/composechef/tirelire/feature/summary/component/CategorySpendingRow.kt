package com.composechef.tirelire.feature.summary.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.model.CategorySpending
import com.composechef.tirelire.core.ui.CategoryIcon
import com.composechef.tirelire.core.ui.MoneyText
import com.composechef.tirelire.core.ui.preview.PreviewData

/** Une catégorie dans le bilan : son montant, et sa part des dépenses du mois. */
@Composable
fun CategorySpendingRow(spending: CategorySpending, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        CategoryIcon(category = spending.category, size = 36.dp)
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(spending.category.labelRes),
                style = MaterialTheme.typography.bodyLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = stringResource(R.string.percent, spending.percent),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        MoneyText(money = spending.amount, style = MaterialTheme.typography.bodyLarge)
    }
}

@Preview(showBackground = true)
@Composable
private fun CategorySpendingRowPreview() {
    TirelireTheme {
        Surface {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                PreviewData.summary.categories.forEach { spending -> CategorySpendingRow(spending = spending) }
            }
        }
    }
}
