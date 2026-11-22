package com.composechef.tirelire.core.ui

import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

/** Le nom d'un mois et son année : « Novembre 2026 ». */
fun monthLabel(month: YearMonth): String =
    month.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.FRANCE))
        .replaceFirstChar { it.titlecase(Locale.FRANCE) }
