package com.composechef.tirelire.feature.accountdetail.component

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme

/** Confirme la suppression d'un compte, en rappelant que ses transactions partent avec lui. */
@Composable
fun DeleteAccountDialog(
    accountName: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = stringResource(R.string.delete_account_title)) },
        text = { Text(text = stringResource(R.string.delete_account_body, accountName)) },
        confirmButton = {
            TextButton(
                onClick = onConfirm,
                colors = ButtonDefaults.textButtonColors(
                    contentColor = MaterialTheme.colorScheme.error,
                ),
            ) {
                Text(text = stringResource(R.string.delete))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(R.string.cancel))
            }
        },
    )
}

@Preview
@Composable
private fun DeleteAccountDialogPreview() {
    TirelireTheme {
        DeleteAccountDialog(accountName = "Espèces", onConfirm = {}, onDismiss = {})
    }
}
