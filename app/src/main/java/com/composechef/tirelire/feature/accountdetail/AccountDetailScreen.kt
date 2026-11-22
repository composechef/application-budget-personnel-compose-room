package com.composechef.tirelire.feature.accountdetail

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.component.EmptyState
import com.composechef.tirelire.core.designsystem.component.LoadingState
import com.composechef.tirelire.core.designsystem.icon.TirelireIcons
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.model.Account
import com.composechef.tirelire.core.model.Transaction
import com.composechef.tirelire.core.ui.MoneyText
import com.composechef.tirelire.core.ui.TransactionRow
import com.composechef.tirelire.core.ui.preview.PreviewData
import com.composechef.tirelire.feature.accountdetail.component.DeleteAccountDialog

/** Un compte : son solde, ses transactions, et sa suppression. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountDetailScreen(
    uiState: AccountDetailUiState,
    onBack: () -> Unit,
    onTransactionClick: (transactionId: Long) -> Unit,
    onDeleteAccount: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val account = (uiState as? AccountDetailUiState.Success)?.account
    var showDeleteDialog by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = account?.name.orEmpty(),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = TirelireIcons.Back,
                            contentDescription = stringResource(R.string.back),
                        )
                    }
                },
                actions = {
                    if (account != null) {
                        IconButton(onClick = { showDeleteDialog = true }) {
                            Icon(
                                imageVector = TirelireIcons.Delete,
                                contentDescription = stringResource(R.string.delete_account),
                            )
                        }
                    }
                },
            )
        },
    ) { padding ->
        when (uiState) {
            AccountDetailUiState.Loading -> LoadingState(modifier = Modifier.padding(padding))
            is AccountDetailUiState.Success -> AccountDetailContent(
                account = uiState.account,
                transactions = uiState.transactions,
                padding = padding,
                onTransactionClick = onTransactionClick,
            )
        }
    }

    if (showDeleteDialog && account != null) {
        DeleteAccountDialog(
            accountName = account.name,
            onConfirm = {
                showDeleteDialog = false
                onDeleteAccount()
            },
            onDismiss = { showDeleteDialog = false },
        )
    }
}

@Composable
private fun AccountDetailContent(
    account: Account,
    transactions: List<Transaction>,
    padding: PaddingValues,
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
                bottom = padding.calculateBottomPadding() + 24.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item(key = "balance") {
                BalanceCard(account = account)
            }
            item(key = "title") {
                Text(
                    text = stringResource(R.string.tab_transactions),
                    modifier = Modifier.padding(top = 8.dp),
                    style = MaterialTheme.typography.titleMedium,
                )
            }
            if (transactions.isEmpty()) {
                item(key = "empty") {
                    EmptyState(
                        icon = TirelireIcons.Transactions,
                        title = stringResource(R.string.transactions_empty_title),
                        description = stringResource(R.string.account_transactions_empty_description),
                    )
                }
            } else {
                item(key = "transactions") {
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        Column {
                            transactions.forEachIndexed { index, transaction ->
                                if (index > 0) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(start = 68.dp),
                                        color = MaterialTheme.colorScheme.outlineVariant,
                                    )
                                }
                                TransactionRow(
                                    transaction = transaction,
                                    onClick = { onTransactionClick(transaction.id) },
                                    showAccountName = false,
                                    showDate = true,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BalanceCard(account: Account) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = account.type.icon,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = stringResource(account.type.labelRes),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            Text(
                text = stringResource(R.string.current_balance),
                modifier = Modifier.padding(top = 12.dp),
                style = MaterialTheme.typography.bodySmall,
            )
            MoneyText(money = account.balance, style = MaterialTheme.typography.displaySmall)
        }
    }
}

@Preview(name = "Rempli", widthDp = 393, heightDp = 852, showBackground = true)
@Preview(
    name = "Rempli, sombre",
    widthDp = 393,
    heightDp = 852,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun AccountDetailScreenPreview() {
    TirelireTheme {
        AccountDetailScreen(
            uiState = AccountDetailUiState.Success(
                account = PreviewData.cash,
                transactions = PreviewData.transactions.filter { it.accountId == PreviewData.cash.id },
            ),
            onBack = {},
            onTransactionClick = {},
            onDeleteAccount = {},
        )
    }
}

@Preview(name = "Sans transaction", widthDp = 393, heightDp = 852, showBackground = true)
@Composable
private fun AccountDetailScreenEmptyPreview() {
    TirelireTheme {
        AccountDetailScreen(
            uiState = AccountDetailUiState.Success(
                account = PreviewData.savings,
                transactions = emptyList(),
            ),
            onBack = {},
            onTransactionClick = {},
            onDeleteAccount = {},
        )
    }
}

@Preview(name = "Chargement", widthDp = 393, heightDp = 852, showBackground = true)
@Composable
private fun AccountDetailScreenLoadingPreview() {
    TirelireTheme {
        AccountDetailScreen(
            uiState = AccountDetailUiState.Loading,
            onBack = {},
            onTransactionClick = {},
            onDeleteAccount = {},
        )
    }
}
