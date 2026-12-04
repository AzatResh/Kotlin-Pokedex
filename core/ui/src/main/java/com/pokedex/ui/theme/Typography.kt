package com.pokedex.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.pokedex.ui.R

val Pixelmix = FontFamily(
    Font(R.font.pixelmix, FontWeight.Normal),
    Font(R.font.pixelmix, FontWeight.Bold),
)

private val defaults = Typography()

val PokedexTypography = Typography(
    displayLarge = defaults.displayLarge.copy(fontFamily = Pixelmix),
    displayMedium = defaults.displayMedium.copy(fontFamily = Pixelmix),
    displaySmall = defaults.displaySmall.copy(fontFamily = Pixelmix),

    headlineLarge = defaults.headlineLarge.copy(fontFamily = Pixelmix),
    headlineMedium = defaults.headlineMedium.copy(fontFamily = Pixelmix),
    headlineSmall = defaults.headlineSmall.copy(fontFamily = Pixelmix),

    titleLarge = defaults.titleLarge.copy(fontFamily = Pixelmix),
    titleMedium = defaults.titleMedium.copy(fontFamily = Pixelmix),
    titleSmall = defaults.titleSmall.copy(fontFamily = Pixelmix),

    bodyLarge = defaults.bodyLarge.copy(fontFamily = Pixelmix),
    bodyMedium = defaults.bodyMedium.copy(fontFamily = Pixelmix),
    bodySmall = defaults.bodySmall.copy(fontFamily = Pixelmix),

    labelLarge = defaults.labelLarge.copy(fontFamily = Pixelmix),
    labelMedium = defaults.labelMedium.copy(fontFamily = Pixelmix),
    labelSmall = defaults.labelSmall.copy(fontFamily = Pixelmix),
)