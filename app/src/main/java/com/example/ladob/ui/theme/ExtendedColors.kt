package com.example.ladob.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Cores semânticas de estado, fora do escopo padrão do [ColorScheme].
 *
 * Use esta classe via [LocalExtendedColors] para acessar cores de sucesso,
 * aviso e erro/falha consistentes em todo o aplicativo.
 *
 * @param success  Indica operação bem-sucedida (confirmação, upload completo, etc.).
 * @param onSuccess Cor do conteúdo (texto/ícone) sobre [success].
 * @param successContainer Container com tom de sucesso menos saturado.
 * @param onSuccessContainer Conteúdo sobre [successContainer].
 *
 * @param warning  Indica atenção ou estado intermediário (carregando, pendente, etc.).
 * @param onWarning Cor do conteúdo sobre [warning].
 * @param warningContainer Container com tom de aviso menos saturado.
 * @param onWarningContainer Conteúdo sobre [warningContainer].
 *
 * @param failure  Indica falha ou estado de erro crítico.
 * @param onFailure Cor do conteúdo sobre [failure].
 * @param failureContainer Container com tom de falha menos saturado.
 * @param onFailureContainer Conteúdo sobre [failureContainer].
 */
data class ExtendedColors(
    // ── Sucesso ───────────────────────────────────────────────────────────────
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,

    // ── Aviso ─────────────────────────────────────────────────────────────────
    val warning: Color,
    val onWarning: Color,
    val warningContainer: Color,
    val onWarningContainer: Color,

    // ── Falha ─────────────────────────────────────────────────────────────────
    val failure: Color,
    val onFailure: Color,
    val failureContainer: Color,
    val onFailureContainer: Color,
)

/** Instância das cores estendidas alinhada ao tema escuro do LadoB. */
val DarkExtendedColors = ExtendedColors(
    // ── Sucesso: verde esmeralda sutil, harmônico com o azul escuro ───────────
    success = Color(0xFF4CAF82),
    onSuccess = Color(0xFF002117),
    successContainer = Color(0xFF1A3D2E),
    onSuccessContainer = Color(0xFFA8F0CE),

    // ── Aviso: âmbar/dourado coerente com PolishedGold ────────────────────────
    warning = Color(0xFFD4A843),
    onWarning = Color(0xFF3B2700),
    warningContainer = Color(0xFF3A2C00),
    onWarningContainer = Color(0xFFFFDFA0),

    // ── Falha: vermelho rosado, visível sobre fundos muito escuros ─────────────
    failure = Color(0xFFCF6679),
    onFailure = Color(0xFF5C0A1B),
    failureContainer = Color(0xFF3E0D1A),
    onFailureContainer = Color(0xFFFFB3BE),
)
