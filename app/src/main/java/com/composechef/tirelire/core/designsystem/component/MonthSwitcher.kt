package com.composechef.tirelire.core.designsystem.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.icon.TirelireIcons
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme

/** Le mois affiché, entre une flèche vers le mois précédent et une flèche vers le suivant. */
@Composable
fun MonthSwitcher(
    label: String,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onPreviousMonth) {
            Icon(
                imageVector = TirelireIcons.PreviousMonth,
                contentDescription = stringResource(R.string.previous_month),
            )
        }
        Text(
            text = label,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
        )
        IconButton(onClick = onNextMonth) {
            Icon(
                imageVector = TirelireIcons.NextMonth,
                contentDescription = stringResource(R.string.next_month),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MonthSwitcherPreview() {
    TirelireTheme {
        MonthSwitcher(label = "Novembre 2026", onPreviousMonth = {}, onNextMonth = {})
    }
}
