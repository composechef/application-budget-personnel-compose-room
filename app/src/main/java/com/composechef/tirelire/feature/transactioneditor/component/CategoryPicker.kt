package com.composechef.tirelire.feature.transactioneditor.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.model.Category
import com.composechef.tirelire.core.model.TransactionType

/** Les catégories du type choisi, sous forme de puces. Une seule peut être sélectionnée. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CategoryPicker(
    type: TransactionType,
    selected: Category?,
    onSelect: (Category) -> Unit,
    modifier: Modifier = Modifier,
    errorText: String? = null,
) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = stringResource(R.string.category),
            style = MaterialTheme.typography.labelLarge,
            color = if (errorText != null) {
                MaterialTheme.colorScheme.error
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
        )
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Category.entries.filter { it.type == type }.forEach { category ->
                FilterChip(
                    selected = category == selected,
                    onClick = { onSelect(category) },
                    label = { Text(text = stringResource(category.labelRes)) },
                    leadingIcon = {
                        Icon(
                            imageVector = category.icon,
                            contentDescription = null,
                            modifier = Modifier.size(FilterChipDefaults.IconSize),
                        )
                    },
                )
            }
        }
        if (errorText != null) {
            Text(
                text = errorText,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CategoryPickerPreview() {
    TirelireTheme {
        CategoryPicker(type = TransactionType.Expense, selected = Category.Food, onSelect = {})
    }
}

@Preview(name = "Revenus", showBackground = true)
@Composable
private fun CategoryPickerIncomePreview() {
    TirelireTheme {
        CategoryPicker(type = TransactionType.Income, selected = null, onSelect = {})
    }
}
