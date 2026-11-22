package com.composechef.tirelire.feature.summary

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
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
import com.composechef.tirelire.core.model.MonthSummary
import com.composechef.tirelire.core.ui.monthLabel
import com.composechef.tirelire.core.ui.preview.PreviewData
import com.composechef.tirelire.feature.summary.component.CategorySpendingCard
import com.composechef.tirelire.feature.summary.component.MonthBalance
import java.time.YearMonth

/** Le bilan du mois : le solde, les revenus, les dépenses et leur répartition par catégorie. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SummaryScreen(
    uiState: SummaryUiState,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onAddTransaction: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text(text = stringResource(R.string.tab_summary)) }) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                text = { Text(text = stringResource(R.string.add)) },
                icon = { Icon(imageVector = TirelireIcons.Add, contentDescription = null) },
                onClick = onAddTransaction,
            )
        },
    ) { padding ->
        when (uiState) {
            SummaryUiState.Loading -> LoadingState(modifier = Modifier.padding(padding))
            is SummaryUiState.Empty -> SummaryContent(
                month = uiState.month,
                summary = null,
                padding = padding,
                onPreviousMonth = onPreviousMonth,
                onNextMonth = onNextMonth,
            )
            is SummaryUiState.Success -> SummaryContent(
                month = uiState.month,
                summary = uiState.summary,
                padding = padding,
                onPreviousMonth = onPreviousMonth,
                onNextMonth = onNextMonth,
            )
        }
    }
}

@Composable
private fun SummaryContent(
    month: YearMonth,
    summary: MonthSummary?,
    padding: PaddingValues,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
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
            if (summary == null) {
                item(key = "empty") {
                    EmptyState(
                        icon = TirelireIcons.Savings,
                        title = stringResource(R.string.summary_empty_title),
                        description = stringResource(R.string.summary_empty_description),
                    )
                }
            } else {
                item(key = "balance") {
                    MonthBalance(summary = summary)
                }
                item(key = "categories") {
                    CategorySpendingCard(categories = summary.categories, total = summary.expense)
                }
            }
        }
    }
}

@Preview(name = "Rempli", widthDp = 393, heightDp = 1000, showBackground = true)
@Preview(
    name = "Rempli, sombre",
    widthDp = 393,
    heightDp = 1000,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun SummaryScreenPreview() {
    TirelireTheme {
        SummaryScreen(
            uiState = SummaryUiState.Success(month = PreviewData.month, summary = PreviewData.summary),
            onPreviousMonth = {},
            onNextMonth = {},
            onAddTransaction = {},
        )
    }
}

@Preview(name = "Vide", widthDp = 393, heightDp = 852, showBackground = true)
@Composable
private fun SummaryScreenEmptyPreview() {
    TirelireTheme {
        SummaryScreen(
            uiState = SummaryUiState.Empty(month = PreviewData.month),
            onPreviousMonth = {},
            onNextMonth = {},
            onAddTransaction = {},
        )
    }
}

@Preview(name = "Chargement", widthDp = 393, heightDp = 852, showBackground = true)
@Composable
private fun SummaryScreenLoadingPreview() {
    TirelireTheme {
        SummaryScreen(
            uiState = SummaryUiState.Loading,
            onPreviousMonth = {},
            onNextMonth = {},
            onAddTransaction = {},
        )
    }
}
