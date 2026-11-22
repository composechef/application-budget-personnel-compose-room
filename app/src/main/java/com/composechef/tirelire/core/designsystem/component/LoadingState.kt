package com.composechef.tirelire.core.designsystem.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme

/** Un indicateur de chargement centré, affiché tant que l'écran attend ses données. */
@Composable
fun LoadingState(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Preview(showBackground = true, widthDp = 393, heightDp = 300)
@Composable
private fun LoadingStatePreview() {
    TirelireTheme {
        LoadingState()
    }
}
