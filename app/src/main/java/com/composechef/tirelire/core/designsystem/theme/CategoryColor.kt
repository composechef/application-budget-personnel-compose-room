package com.composechef.tirelire.core.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color

/**
 * Les couleurs proposées aux catégories. Chacune a une variante claire et une variante sombre :
 * le thème choisit la bonne.
 *
 * [container] colore le fond d'une pastille, [content] l'icône et la barre de répartition.
 */
enum class CategoryColor(
    private val lightContainer: Color,
    private val lightContent: Color,
    private val darkContainer: Color,
    private val darkContent: Color,
) {
    Green(Color(0xFFDDF0E4), Color(0xFF1E6B43), Color(0xFF1F3328), Color(0xFF8FD5AE)),
    Blue(Color(0xFFDCE9F9), Color(0xFF1F5A99), Color(0xFF1E2D40), Color(0xFFA6C8F2)),
    Amber(Color(0xFFFBEBCC), Color(0xFF8A5A00), Color(0xFF3A2F17), Color(0xFFF0C677)),
    Rose(Color(0xFFF8E1E7), Color(0xFFA3365A), Color(0xFF3D2530), Color(0xFFF2A9C2)),
    Violet(Color(0xFFE9E3F7), Color(0xFF5B47A8), Color(0xFF2D2842), Color(0xFFC7B9F5)),
    Teal(Color(0xFFD7EFEE), Color(0xFF11686A), Color(0xFF173434), Color(0xFF86D6D3)),
    Orange(Color(0xFFFCE3D6), Color(0xFFA64A14), Color(0xFF3D2A1F), Color(0xFFF5B48F)),
    Slate(Color(0xFFE6E8EC), Color(0xFF4A5260), Color(0xFF2B2E34), Color(0xFFBFC5D0)),
    Olive(Color(0xFFEBF0D4), Color(0xFF5A6B14), Color(0xFF2C3218), Color(0xFFC6D98A)),
    Brown(Color(0xFFEFE4DC), Color(0xFF7A4E35), Color(0xFF36291F), Color(0xFFE0BDA6)),
    ;

    val container: Color
        @Composable
        @ReadOnlyComposable
        get() = if (LocalDarkTheme.current) darkContainer else lightContainer

    val content: Color
        @Composable
        @ReadOnlyComposable
        get() = if (LocalDarkTheme.current) darkContent else lightContent
}
