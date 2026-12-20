package fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColors = lightColorScheme(
    primary = Color(0xFF5546B8),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE9E5FF),
    onPrimaryContainer = Color(0xFF21145E),
    secondary = Color(0xFF52617B),
    secondaryContainer = Color(0xFFE0E7F5),
    onSecondaryContainer = Color(0xFF1D293D),
    background = Color(0xFFF8F7FC),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1B1B22),
    onSurfaceVariant = Color(0xFF62616C),
    outlineVariant = Color(0xFFDDDBE5),
    error = Color(0xFFB3261E),
    errorContainer = Color(0xFFF9DEDC),
)

@Composable
fun KanjiDuelTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColors,
        typography = androidx.compose.material3.Typography(),
        content = content,
    )
}
