package com.composechef.tirelire.feature.accounts

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.component.EmptyState
import com.composechef.tirelire.core.designsystem.component.LoadingState
import com.composechef.tirelire.core.designsystem.icon.TirelireIcons
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.model.Account
import com.composechef.tirelire.core.model.AccountType
import com.composechef.tirelire.core.ui.preview.PreviewData
import com.composechef.tirelire.feature.accounts.component.AccountCard
import com.composechef.tirelire.feature.accounts.component.AddAccountSheet

/** La liste des comptes avec leur solde, et la création d'un compte. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountsScreen(
    uiState: AccountsUiState,
    onAccountClick: (accountId: Long) -> Unit,
    onAddAccount: (name: String, type: AccountType, initialBalanceCents: Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    var showEditor by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text(text = stringResource(R.string.tab_accounts)) }) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                text = { Text(text = stringResource(R.string.new_account)) },
                icon = { Icon(imageVector = TirelireIcons.Add, contentDescription = null) },
                onClick = { showEditor = true },
            )
        },
    ) { padding ->
        when (uiState) {
            AccountsUiState.Loading -> LoadingState(modifier = Modifier.padding(padding))
            AccountsUiState.Empty -> AccountsContent(
                accounts = emptyList(),
                padding = padding,
                onAccountClick = onAccountClick,
            )
            is AccountsUiState.Success -> AccountsContent(
                accounts = uiState.accounts,
                padding = padding,
                onAccountClick = onAccountClick,
            )
        }
    }

    if (showEditor) {
        AddAccountSheet(
            onDismiss = { showEditor = false },
            onSave = { name, type, initialBalanceCents ->
                onAddAccount(name, type, initialBalanceCents)
                showEditor = false
            },
        )
    }
}

@Composable
private fun AccountsContent(
    accounts: List<Account>,
    padding: PaddingValues,
    onAccountClick: (accountId: Long) -> Unit,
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
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (accounts.isEmpty()) {
                item(key = "empty") {
                    EmptyState(
                        icon = TirelireIcons.Accounts,
                        title = stringResource(R.string.accounts_empty_title),
                        description = stringResource(R.string.accounts_empty_description),
                    )
                }
            }
            items(items = accounts, key = { it.id }) { account ->
                AccountCard(account = account, onClick = { onAccountClick(account.id) })
            }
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
private fun AccountsScreenPreview() {
    TirelireTheme {
        AccountsScreen(
            uiState = AccountsUiState.Success(accounts = PreviewData.accounts),
            onAccountClick = {},
            onAddAccount = { _, _, _ -> },
        )
    }
}

@Preview(name = "Vide", widthDp = 393, heightDp = 852, showBackground = true)
@Composable
private fun AccountsScreenEmptyPreview() {
    TirelireTheme {
        AccountsScreen(
            uiState = AccountsUiState.Empty,
            onAccountClick = {},
            onAddAccount = { _, _, _ -> },
        )
    }
}

@Preview(name = "Chargement", widthDp = 393, heightDp = 852, showBackground = true)
@Composable
private fun AccountsScreenLoadingPreview() {
    TirelireTheme {
        AccountsScreen(
            uiState = AccountsUiState.Loading,
            onAccountClick = {},
            onAddAccount = { _, _, _ -> },
        )
    }
}
