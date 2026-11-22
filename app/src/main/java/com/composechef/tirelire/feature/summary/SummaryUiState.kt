package com.composechef.tirelire.feature.summary

import com.composechef.tirelire.core.model.MonthSummary
import java.time.YearMonth

sealed interface SummaryUiState {
    data object Loading : SummaryUiState

    /** Aucune transaction pendant [month]. */
    data class Empty(val month: YearMonth) : SummaryUiState

    /** Le bilan de [month]. */
    data class Success(
        val month: YearMonth,
        val summary: MonthSummary,
    ) : SummaryUiState
}
