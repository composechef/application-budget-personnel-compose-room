package com.composechef.tirelire.feature.transactioneditor.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.icon.TirelireIcons
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.model.Account
import com.composechef.tirelire.core.ui.preview.PreviewData

/**
 * Le choix du compte, dans un menu déroulant.
 *
 * Sans compte, le champ est désactivé et invite à en créer un.
 */
@Composable
fun AccountPicker(
    accounts: List<Account>,
    selectedAccountId: Long?,
    onSelect: (accountId: Long) -> Unit,
    modifier: Modifier = Modifier,
    errorText: String? = null,
) {
    var expanded by remember { mutableStateOf(false) }
    val selected = accounts.firstOrNull { it.id == selectedAccountId }
    val enabled = accounts.isNotEmpty()
    val supportingText = if (enabled) errorText else stringResource(R.string.no_accounts)

    Box(modifier = modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = selected?.name.orEmpty(),
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            readOnly = true,
            label = { Text(text = stringResource(R.string.account)) },
            placeholder = { Text(text = stringResource(R.string.choose_account)) },
            leadingIcon = selected?.let { { Icon(imageVector = it.type.icon, contentDescription = null) } },
            trailingIcon = { Icon(imageVector = TirelireIcons.DropDown, contentDescription = null) },
            supportingText = supportingText?.let { { Text(text = it) } },
            isError = errorText != null,
            singleLine = true,
        )
        if (enabled) {
            // Le champ est en lecture seule : cette surface transparente reçoit le clic.
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clickable { expanded = true },
            )
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            accounts.forEach { account ->
                DropdownMenuItem(
                    text = { Text(text = account.name) },
                    onClick = {
                        onSelect(account.id)
                        expanded = false
                    },
                    leadingIcon = { Icon(imageVector = account.type.icon, contentDescription = null) },
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AccountPickerPreview() {
    TirelireTheme {
        AccountPicker(
            accounts = PreviewData.accounts,
            selectedAccountId = PreviewData.bank.id,
            onSelect = {},
        )
    }
}

@Preview(name = "Sans compte", showBackground = true)
@Composable
private fun AccountPickerEmptyPreview() {
    TirelireTheme {
        AccountPicker(accounts = emptyList(), selectedAccountId = null, onSelect = {})
    }
}
