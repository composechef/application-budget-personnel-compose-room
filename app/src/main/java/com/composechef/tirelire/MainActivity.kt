package com.composechef.tirelire

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.ui.res.stringResource
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.ui.preview.PreviewData
import com.composechef.tirelire.feature.summary.SummaryScreen
import com.composechef.tirelire.feature.summary.SummaryUiState
import com.composechef.tirelire.navigation.TopLevelDestination

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TirelireTheme {
                // Pour l'instant, l'app n'affiche que le bilan, avec des données d'exemple.
                // Les onglets et les boutons ne font rien : tu relieras les écrans avec
                // Navigation 3, puis tu brancheras la base de données.
                // NavigationSuiteScaffold affiche une barre d'onglets sur un téléphone, et un rail
                // sur une fenêtre large.
                NavigationSuiteScaffold(
                    navigationSuiteItems = {
                        TopLevelDestination.entries.forEach { destination ->
                            item(
                                selected = destination == TopLevelDestination.Summary,
                                onClick = {},
                                icon = { Icon(imageVector = destination.icon, contentDescription = null) },
                                label = { Text(text = stringResource(destination.label)) },
                            )
                        }
                    },
                ) {
                    SummaryScreen(
                        uiState = SummaryUiState.Success(
                            month = PreviewData.month,
                            summary = PreviewData.summary,
                        ),
                        onPreviousMonth = {},
                        onNextMonth = {},
                        onAddTransaction = {},
                    )
                }
            }
        }
    }
}
