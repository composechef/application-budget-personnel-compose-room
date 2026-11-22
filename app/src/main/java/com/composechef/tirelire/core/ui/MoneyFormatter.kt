package com.composechef.tirelire.core.ui

import com.composechef.tirelire.core.model.Money
import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale

/** Met en forme les montants en euros, à la française : `12,50 €`, `1 842,10 €`. */
object MoneyFormatter {

    /** @param alwaysShowSign ajoute un `+` devant les montants positifs. */
    fun format(money: Money, alwaysShowSign: Boolean = false): String {
        // Le format monétaire de la France utilise l'euro et deux décimales.
        val text = NumberFormat.getCurrencyInstance(Locale.FRANCE)
            .format(BigDecimal.valueOf(money.cents, 2))
        return if (alwaysShowSign && money.cents > 0) "+$text" else text
    }
}
