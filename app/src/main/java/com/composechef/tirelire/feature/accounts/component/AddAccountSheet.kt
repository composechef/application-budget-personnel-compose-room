package com.composechef.tirelire.feature.accounts.component

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.model.AccountType

/**
 * La feuille de création d'un compte : son nom, son type et son solde initial.
 *
 * [onSave] reçoit des valeurs déjà validées, avec le solde initial en centimes.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddAccountSheet(
    onDismiss: () -> Unit,
    onSave: (name: String, type: AccountType, initialBalanceCents: Long) -> Unit,
) {
    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
    )
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState) {
        AddAccountForm(
            onSave = onSave,
            modifier = Modifier
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(start = 24.dp, end = 24.dp, bottom = 32.dp),
        )
    }
}

@Composable
private fun AddAccountForm(
    onSave: (name: String, type: AccountType, initialBalanceCents: Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            text = stringResource(R.string.new_account),
            style = MaterialTheme.typography.titleLarge,
        )
        // Chaque champ reçoit une valeur fixe et ignore ce qu'on tape :
        // le formulaire ne retient encore rien, et « Enregistrer » n'appelle pas encore onSave.
        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = stringResource(R.string.account_name)) },
            singleLine = true,
        )
        AccountTypeSelector(selected = AccountType.Cash, onSelect = {})
        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = stringResource(R.string.initial_balance)) },
            suffix = { Text(text = "€") },
            singleLine = true,
        )
        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text(text = stringResource(R.string.save))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AccountTypeSelector(
    selected: AccountType,
    onSelect: (AccountType) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = stringResource(R.string.account_type),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AccountType.entries.forEach { type ->
                FilterChip(
                    selected = type == selected,
                    onClick = { onSelect(type) },
                    label = { Text(text = stringResource(type.labelRes)) },
                    leadingIcon = {
                        Icon(
                            imageVector = type.icon,
                            contentDescription = null,
                            modifier = Modifier.size(FilterChipDefaults.IconSize),
                        )
                    },
                )
            }
        }
    }
}

@Preview(name = "Clair", widthDp = 393)
@Preview(name = "Sombre", widthDp = 393, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AddAccountFormPreview() {
    TirelireTheme {
        Surface {
            Column(modifier = Modifier.padding(24.dp)) {
                AddAccountForm(onSave = { _, _, _ -> })
            }
        }
    }
}
