package com.composechef.tirelire.core.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.model.Money

/**
 * Affiche un montant dans sa devise. Les chiffres ont tous la même largeur, pour que les montants
 * restent alignés d'une ligne à l'autre.
 *
 * Quand la place manque, le texte rétrécit au lieu d'être coupé : un montant tronqué
 * (`1 200,0` au lieu de `1 200,00 €`) afficherait un chiffre faux.
 */
@Composable
fun MoneyText(
    money: Money,
    modifier: Modifier = Modifier,
    style: TextStyle = LocalTextStyle.current,
    color: Color = Color.Unspecified,
    alwaysShowSign: Boolean = false,
) {
    val text = remember(money, alwaysShowSign) {
        MoneyFormatter.format(money = money, alwaysShowSign = alwaysShowSign)
    }
    val autoSize = if (style.fontSize.isSp && style.fontSize > MinFontSize) {
        TextAutoSize.StepBased(minFontSize = MinFontSize, maxFontSize = style.fontSize)
    } else {
        null
    }
    Text(
        text = text,
        modifier = modifier,
        color = color,
        autoSize = autoSize,
        maxLines = 1,
        style = style.copy(fontFeatureSettings = "tnum"),
    )
}

private val MinFontSize = 10.sp

@Preview(showBackground = true)
@Composable
private fun MoneyTextPreview() {
    TirelireTheme {
        Column {
            MoneyText(
                money = Money(cents = 450),
                style = MaterialTheme.typography.titleLarge,
            )
            MoneyText(
                money = Money(cents = 125_000),
                style = MaterialTheme.typography.titleLarge,
                alwaysShowSign = true,
            )
            MoneyText(
                money = Money(cents = -2_590),
                style = MaterialTheme.typography.titleLarge,
            )
        }
    }
}
