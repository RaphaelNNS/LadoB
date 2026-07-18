package com.example.ladob.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

// ─── ColorScheme escuro ───────────────────────────────────────────────────────

/**
 * Esquema de cores escuro único do LadoB, mapeado sobre a paleta do projeto.
 *
 * Roles do Material 3 → paleta LadoB:
 *  primary           → PolishedGold       (ação principal, botões, FAB)
 *  onPrimary         → Midnight           (conteúdo sobre primary)
 *  primaryContainer  → DeepNavyLight      (container de destaque primário)
 *  onPrimaryContainer→ PolishedGold       (conteúdo sobre primaryContainer)
 *
 *  secondary         → DeepNavy           (ação secundária)
 *  onSecondary       → OffWhite
 *  secondaryContainer→ CoolMidnightDark
 *  onSecondaryContainer → OffWhite
 *
 *  tertiary          → MidGray            (informação de suporte)
 *  onTertiary        → Midnight
 *
 *  background        → Midnight           (fundo base da tela)
 *  onBackground      → OffWhite
 *
 *  surface           → CoolMidnight       (cards, bottom sheets, dialogs)
 *  onSurface         → OffWhite
 *  surfaceVariant    → CoolMidnightDark
 *  onSurfaceVariant  → MidGray
 *
 *  outline           → DarkGray
 *  outlineVariant    → CoolMidnightDark
 *
 *  error             → gerenciado por [DarkExtendedColors].failure
 *  onError           → gerenciado por [DarkExtendedColors].onFailure
 */
private val LadoBDarkColorScheme = darkColorScheme(
    primary = PolishedGold,
    onPrimary = Midnight,
    primaryContainer = DeepNavyLight,
    onPrimaryContainer = PolishedGold,

    secondary = DeepNavy,
    onSecondary = OffWhite,
    secondaryContainer = CoolMidnightDark,
    onSecondaryContainer = OffWhite,

    tertiary = MidGray,
    onTertiary = Midnight,
    tertiaryContainer = CoolMidnight,
    onTertiaryContainer = OffWhite,

    background = Midnight,
    onBackground = OffWhite,

    surface = CoolMidnight,
    onSurface = OffWhite,
    surfaceVariant = CoolMidnightDark,
    onSurfaceVariant = MidGray,

    outline = DarkGray,
    outlineVariant = CoolMidnightDark,

    error = Color(0xFFCF6679),
    onError = Color(0xFF5C0A1B),
    errorContainer = Color(0xFF3E0D1A),
    onErrorContainer = Color(0xFFFFB3BE),
)

// ─── CompositionLocal para ExtendedColors ─────────────────────────────────────

private val LocalExtendedColors = staticCompositionLocalOf {
    DarkExtendedColors
}

// ─── Accessor no MaterialTheme ────────────────────────────────────────────────

/**
 * Extensão de [MaterialTheme] que expõe as [ExtendedColors] do projeto.
 *
 * Uso:
 * ```kotlin
 * val successColor = MaterialTheme.extendedColors.success
 * val warningContainer = MaterialTheme.extendedColors.warningContainer
 * ```
 */
val MaterialTheme.extendedColors: ExtendedColors
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedColors.current

// ─── Tema principal ───────────────────────────────────────────────────────────

/**
 * Tema único do aplicativo LadoB.
 *
 * Força o modo escuro; não há suporte a modo claro nem a Dynamic Color.
 * As cores estendidas são fornecidas via [LocalExtendedColors].
 */
@Composable
fun LadoBTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalExtendedColors provides DarkExtendedColors
    ) {
        MaterialTheme(
            colorScheme = LadoBDarkColorScheme,
            typography = Typography,
            content = content
        )
    }
}