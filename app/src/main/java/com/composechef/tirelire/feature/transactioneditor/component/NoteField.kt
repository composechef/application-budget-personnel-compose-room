package com.composechef.tirelire.feature.transactioneditor.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme

/** Une note facultative : « Déjeuner », « Loyer de novembre »… */
@Composable
fun NoteField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        label = { Text(text = stringResource(R.string.note)) },
        singleLine = true,
    )
}

@Preview(showBackground = true)
@Composable
private fun NoteFieldPreview() {
    TirelireTheme {
        NoteField(value = "Déjeuner", onValueChange = {})
    }
}
