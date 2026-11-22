package com.composechef.tirelire.feature.transactions.component

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

/** Le titre d'un jour dans la liste : « Aujourd'hui », « Hier » ou « Samedi 21 novembre ». */
@Composable
fun DayHeader(date: LocalDate, modifier: Modifier = Modifier) {
    val today = remember { LocalDate.now() }
    val label = when (date) {
        today -> stringResource(R.string.today)
        today.minusDays(1) -> stringResource(R.string.yesterday)
        else -> date.format(DateTimeFormatter.ofPattern("EEEE d MMMM", Locale.FRANCE))
            .replaceFirstChar { it.titlecase(Locale.FRANCE) }
    }
    Text(
        text = label,
        modifier = modifier.padding(start = 4.dp),
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

@Preview(showBackground = true)
@Composable
private fun DayHeaderPreview() {
    TirelireTheme {
        DayHeader(date = LocalDate.of(2026, 11, 21))
    }
}
