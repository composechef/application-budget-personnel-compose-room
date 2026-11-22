package com.composechef.tirelire.feature.transactions

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.component.EmptyState
import com.composechef.tirelire.core.designsystem.component.LoadingState
import com.composechef.tirelire.core.designsystem.component.MonthSwitcher
import com.composechef.tirelire.core.designsystem.icon.TirelireIcons
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.ui.TransactionRow
import com.composechef.tirelire.core.ui.monthLabel
import com.composechef.tirelire.core.ui.preview.PreviewData
import com.composechef.tirelire.feature.transactions.component.DayHeader
import java.time.YearMonth

/** Les transactions du mois choisi, regroupées par jour. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionsScreen(
    uiState: TransactionsUiState,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onTransactionClick: (transactionId: Long) -> Unit,
    onAddTransaction: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text(text = stringResource(R.string.tab_transactions)) }) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                text = { Text(text = stringResource(R.string.add)) },
                icon = { Icon(imageVector = TirelireIcons.Add, contentDescription = null) },
                onClick = onAddTransaction,
            )
        },
    ) { padding ->
        when (uiState) {
            TransactionsUiState.Loading -> LoadingState(modifier = Modifier.padding(padding))
            is TransactionsUiState.Empty -> TransactionsContent(
                month = uiState.month,
                days = emptyList(),
                padding = padding,
                onPreviousMonth = onPreviousMonth,
                onNextMonth = onNextMonth,
                onTransactionClick = onTransactionClick,
            )
            is TransactionsUiState.Success -> TransactionsContent(
                month = uiState.month,
                days = uiState.days,
                padding = padding,
                onPreviousMonth = onPreviousMonth,
                onNextMonth = onNextMonth,
                onTransactionClick = onTransactionClick,
            )
        }
    }
}

@Composable
private fun TransactionsContent(
    month: YearMonth,
    days: List<TransactionDay>,
    padding: PaddingValues,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onTransactionClick: (transactionId: Long) -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = padding.calculateTopPadding() + 8.dp,
                bottom = padding.calculateBottomPadding() + 96.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item(key = "month") {
                MonthSwitcher(
                    label = monthLabel(month),
                    onPreviousMonth = onPreviousMonth,
                    onNextMonth = onNextMonth,
                )
            }
            if (days.isEmpty()) {
                item(key = "empty") {
                    EmptyState(
                        icon = TirelireIcons.Transactions,
                        title = stringResource(R.string.transactions_empty_title),
                        description = stringResource(R.string.transactions_empty_description),
                    )
                }
            }
            items(items = days, key = { it.date.toEpochDay() }) { day ->
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    DayHeader(date = day.date)
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        Column {
                            day.transactions.forEachIndexed { index, transaction ->
                                if (index > 0) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(start = 68.dp),
                                        color = MaterialTheme.colorScheme.outlineVariant,
                                    )
                                }
                                TransactionRow(
                                    transaction = transaction,
                                    onClick = { onTransactionClick(transaction.id) },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(name = "Rempli", widthDp = 393, heightDp = 1200, showBackground = true)
@Preview(
    name = "Rempli, sombre",
    widthDp = 393,
    heightDp = 1200,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun TransactionsScreenPreview() {
    val days = PreviewData.transactions
        .groupBy { it.date }
        .map { (date, transactions) -> TransactionDay(date = date, transactions = transactions) }
    TirelireTheme {
        TransactionsScreen(
            uiState = TransactionsUiState.Success(month = PreviewData.month, days = days),
            onPreviousMonth = {},
            onNextMonth = {},
            onTransactionClick = {},
            onAddTransaction = {},
        )
    }
}

@Preview(name = "Vide", widthDp = 393, heightDp = 852, showBackground = true)
@Composable
private fun TransactionsScreenEmptyPreview() {
    TirelireTheme {
        TransactionsScreen(
            uiState = TransactionsUiState.Empty(month = PreviewData.month),
            onPreviousMonth = {},
            onNextMonth = {},
            onTransactionClick = {},
            onAddTransaction = {},
        )
    }
}

@Preview(name = "Chargement", widthDp = 393, heightDp = 852, showBackground = true)
@Composable
private fun TransactionsScreenLoadingPreview() {
    TirelireTheme {
        TransactionsScreen(
            uiState = TransactionsUiState.Loading,
            onPreviousMonth = {},
            onNextMonth = {},
            onTransactionClick = {},
            onAddTransaction = {},
        )
    }
}
