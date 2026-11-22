package com.composechef.tirelire.feature.transactioneditor.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme

/**
 * Le montant, tel que l'utilisateur le tape, en grand : c'est le champ principal du formulaire. Le texte n'est converti en unités mineures qu'au
 * moment d'enregistrer.
 *
 * @param errorText le message à afficher sous le champ, ou `null` s'il n'y a pas d'erreur.
 */
@Composable
fun AmountField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    errorText: String? = null,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        textStyle = MaterialTheme.typography.headlineMedium,
        label = { Text(text = stringResource(R.string.amount)) },
        suffix = { Text(text = "€") },
        supportingText = errorText?.let { { Text(text = it) } },
        isError = errorText != null,
        singleLine = true,
    )
}

@Preview(showBackground = true)
@Composable
private fun AmountFieldPreview() {
    TirelireTheme {
        AmountField(value = "12,50", onValueChange = {})
    }
}

@Preview(name = "Erreur", showBackground = true)
@Composable
private fun AmountFieldErrorPreview() {
    TirelireTheme {
        AmountField(
            value = "12,505",
            onValueChange = {},
            errorText = "Deux décimales au maximum",
        )
    }
}
