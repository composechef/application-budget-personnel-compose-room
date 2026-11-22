package com.composechef.tirelire.feature.summary.component

import android.content.res.Configuration
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.tirelire.R
import com.composechef.tirelire.core.designsystem.theme.TirelireTheme
import com.composechef.tirelire.core.model.CategorySpending
import com.composechef.tirelire.core.model.Money
import com.composechef.tirelire.core.ui.MoneyText
import com.composechef.tirelire.core.ui.preview.PreviewData

/**
 * Les dépenses du mois par catégorie : un anneau de répartition avec le total au centre, puis une
 * ligne par catégorie.
 */
@Composable
fun CategorySpendingCard(
    categories: List<CategorySpending>,
    total: Money,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = stringResource(R.string.expenses_by_category),
                style = MaterialTheme.typography.titleMedium,
            )
            if (categories.isEmpty()) {
                Text(
                    text = stringResource(R.string.no_expenses),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            } else {
                CategoryDonut(
                    categories = categories,
                    total = total,
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                )
                categories.forEach { spending -> CategorySpendingRow(spending = spending) }
            }
        }
    }
}

/**
 * Un anneau découpé en arcs, un par catégorie, dans sa couleur. Chaque arc couvre un angle
 * proportionnel au montant de sa catégorie. Le total des dépenses s'affiche au centre.
 */
@Composable
private fun CategoryDonut(
    categories: List<CategorySpending>,
    total: Money,
    modifier: Modifier = Modifier,
) {
    // Les couleurs viennent du thème : on les lit ici, car on ne peut pas le faire dans le Canvas.
    val colors = categories.map { it.category.color.content }
    Box(modifier = modifier.size(180.dp), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 24.dp.toPx()
            val totalCents = categories.sumOf { it.amount.cents }.toFloat()
            var startAngle = -90f // On commence en haut de l'anneau.
            categories.forEachIndexed { index, spending ->
                val sweepAngle = 360f * spending.amount.cents / totalCents
                drawArc(
                    color = colors[index],
                    startAngle = startAngle,
                    // On retire un peu de chaque arc pour laisser un espace entre deux catégories.
                    sweepAngle = (sweepAngle - GapDegrees).coerceAtLeast(1f),
                    useCenter = false,
                    topLeft = Offset(strokeWidth / 2, strokeWidth / 2),
                    size = Size(size.width - strokeWidth, size.height - strokeWidth),
                    style = Stroke(width = strokeWidth),
                )
                startAngle += sweepAngle
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(R.string.expenses),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            MoneyText(money = total, style = MaterialTheme.typography.titleLarge)
        }
    }
}

private const val GapDegrees = 2f

@Preview(name = "Clair", widthDp = 393)
@Preview(name = "Sombre", widthDp = 393, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun CategorySpendingCardPreview() {
    TirelireTheme {
        CategorySpendingCard(
            categories = PreviewData.summary.categories,
            total = PreviewData.summary.expense,
        )
    }
}

@Preview(name = "Sans dépense", widthDp = 393)
@Composable
private fun CategorySpendingCardEmptyPreview() {
    TirelireTheme {
        CategorySpendingCard(categories = emptyList(), total = Money(cents = 0))
    }
}
