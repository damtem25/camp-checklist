package com.example.todolist.ui.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Material Theme Builder · #30468C · light scheme, standard contrast
private val onPrimaryLight = Color(0xFFFFFFFF)
private val primaryContainerLight = Color(0xFFDCE1FF)
private val secondaryLight = Color(0xFF595E72)
private val onSecondaryLight = Color(0xFFFFFFFF)
private val tertiaryLight = Color(0xFF755470)
private val onTertiaryLight = Color(0xFFFFFFFF)
private val tertiaryContainerLight = Color(0xFFFFD7F6)
private val errorLight = Color(0xFFBA1A1A)
private val onErrorLight = Color(0xFFFFFFFF)
private val errorContainerLight = Color(0xFFFFDAD6)
private val surfaceVariantLight = Color(0xFFE2E1EC)
private val onSurfaceVariantLight = Color(0xFF45464F)
private val outlineLight = Color(0xFF767680)
private val outlineVariantLight = Color(0xFFC6C6D0)
private val scrimLight = Color(0xFF000000)
private val inversePrimaryLight = Color(0xFFB6C4FF)

val TrailColors = lightColorScheme(
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inversePrimary = inversePrimaryLight,
    // Custom trail accents, text and surfaces
    onPrimaryContainer = Color(0xFF00164E),
    onTertiaryContainer = Color(0xFF2C122A),
    onErrorContainer = Color(0xFF410002),
    onBackground = Color(0xFF1B1B1F),
    inverseSurface = Color(0xFF303034),
    inverseOnSurface = Color(0xFFF2F0F4),
    primary = Color(0xFF243665),
    secondaryContainer = Color(0xFFFFB284),
    onSecondaryContainer = Color(0xFF38200F),
    background = Color(0xFFF6F4EE),
    surface = Color(0xFFFFFEFA),
    onSurface = Color(0xFF1F2A47),
)
