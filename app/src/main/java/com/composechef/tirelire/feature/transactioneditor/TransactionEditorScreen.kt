package com.composechef.tirelire.feature.transactioneditor

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.composechef.tirelire.core.designsystem.component.LoadingState
import com.composechef.tirelire.core.designsystem.icon.TirelireIcons
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.model.Account
import com.composechef.tirelire.core.model.TransactionType
import com.composechef.tirelire.core.ui.preview.PreviewData
import com.composechef.tirelire.feature.transactioneditor.component.AccountPicker
import com.composechef.tirelire.feature.transactioneditor.component.AmountField
import com.composechef.tirelire.feature.transactioneditor.component.CategoryPicker
import com.composechef.tirelire.feature.transactioneditor.component.DateField
import com.composechef.tirelire.feature.transactioneditor.component.DeleteTransactionDialog
import com.composechef.tirelire.feature.transactioneditor.component.NoteField
import com.composechef.tirelire.feature.transactioneditor.component.TransactionTypeSelector
import java.time.LocalDate

/** Le formulaire d'ajout ou de modification d'une transaction. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionEditorScreen(
    uiState: TransactionEditorUiState,
    onBack: () -> Unit,
    onSave: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val initial = (uiState as? TransactionEditorUiState.Ready)?.initial
    var showDeleteDialog by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(
                            if (initial == null) R.string.new_transaction else R.string.edit_transaction,
                        ),
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = TirelireIcons.Close,
                            contentDescription = stringResource(R.string.close),
                        )
                    }
                },
                actions = {
                    if (initial != null) {
                        IconButton(onClick = { showDeleteDialog = true }) {
                            Icon(
                                imageVector = TirelireIcons.Delete,
                                contentDescription = stringResource(R.string.delete_transaction),
                            )
                        }
                    }
                },
            )
        },
    ) { padding ->
        when (uiState) {
            TransactionEditorUiState.Loading,
            TransactionEditorUiState.Saved -> {
                LoadingState(
                    modifier = Modifier.padding(padding)
                )
            }

            is TransactionEditorUiState.Ready -> TransactionEditorForm(
                accounts = uiState.accounts,
                onSave = onSave,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .consumeWindowInsets(padding)
                    .imePadding()
            )
        }
    }

    if (showDeleteDialog) {
        DeleteTransactionDialog(
            onConfirm = {
                showDeleteDialog = false
                onDelete()
            },
            onDismiss = { showDeleteDialog = false },
        )
    }
}

@Composable
private fun TransactionEditorForm(
    accounts: List<Account>,
    onSave: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 600.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Chaque champ reçoit une valeur fixe et ignore ce qu'on tape :
            // le formulaire ne retient encore rien.
            AmountField(value = "", onValueChange = {})
            TransactionTypeSelector(selected = TransactionType.Expense, onSelect = {})
            AccountPicker(accounts = accounts, selectedAccountId = null, onSelect = {})
            CategoryPicker(type = TransactionType.Expense, selected = null, onSelect = {})
            DateField(date = LocalDate.now(), onDateChange = {})
            NoteField(value = "", onValueChange = {})
            Button(onClick = onSave, modifier = Modifier.fillMaxWidth()) {
                Text(text = stringResource(R.string.save))
            }
        }
    }
}

@Preview(name = "Nouvelle transaction", widthDp = 393, heightDp = 852, showBackground = true)
@Preview(
    name = "Nouvelle transaction, sombre",
    widthDp = 393,
    heightDp = 852,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun TransactionEditorScreenNewPreview() {
    TirelireTheme {
        TransactionEditorScreen(
            uiState = TransactionEditorUiState.Ready(
                accounts = PreviewData.accounts,
                initial = null,
            ),
            onBack = {},
            onSave = {},
            onDelete = {},
        )
    }
}

@Preview(name = "Modification", widthDp = 393, heightDp = 852, showBackground = true)
@Composable
private fun TransactionEditorScreenEditPreview() {
    TirelireTheme {
        TransactionEditorScreen(
            uiState = TransactionEditorUiState.Ready(
                accounts = PreviewData.accounts,
                initial = PreviewData.transactions.first(),
            ),
            onBack = {},
            onSave = {},
            onDelete = {},
        )
    }
}

@Preview(name = "Sans compte", widthDp = 393, heightDp = 852, showBackground = true)
@Composable
private fun TransactionEditorScreenNoAccountPreview() {
    TirelireTheme {
        TransactionEditorScreen(
            uiState = TransactionEditorUiState.Ready(accounts = emptyList(), initial = null),
            onBack = {},
            onSave = {},
            onDelete = {},
        )
    }
}

@Preview(name = "Chargement", widthDp = 393, heightDp = 852, showBackground = true)
@Composable
private fun TransactionEditorScreenLoadingPreview() {
    TirelireTheme {
        TransactionEditorScreen(
            uiState = TransactionEditorUiState.Loading,
            onBack = {},
            onSave = {},
            onDelete = {},
        )
    }
}
