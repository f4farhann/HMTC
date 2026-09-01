package com.hmtc.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = MedicalBluePrimary,
    onPrimary = MedicalBlueOnPrimary,
    primaryContainer = MedicalBlueContainer,
    onPrimaryContainer = MedicalBlueOnContainer,
    secondary = SoftTealSecondary,
    onSecondary = SoftTealOnSecondary,
    secondaryContainer = SoftTealContainer,
    onSecondaryContainer = SoftTealOnContainer,
    tertiary = MintGreenAccent,
    background = HealthcareBackground,
    surface = HealthcareSurface,
    surfaceVariant = HealthcareSurfaceVariant,
    onBackground = HealthcareOnSurface,
    onSurface = HealthcareOnSurface,
    onSurfaceVariant = HealthcareOnSurfaceVariant,
    error = AlertRed,
    errorContainer = AlertRedContainer
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkMedicalBluePrimary,
    onPrimary = DarkMedicalBlueOnPrimary,
    primaryContainer = DarkMedicalBlueContainer,
    onPrimaryContainer = DarkMedicalBlueOnContainer,
    secondary = DarkSoftTealSecondary,
    onSecondary = DarkSoftTealOnSecondary,
    secondaryContainer = DarkSoftTealContainer,
    tertiary = MintGreenAccent,
    background = DarkHealthcareBackground,
    surface = DarkHealthcareSurface,
    surfaceVariant = DarkHealthcareSurfaceVariant,
    onBackground = DarkHealthcareOnSurface,
    onSurface = DarkHealthcareOnSurface,
    onSurfaceVariant = DarkHealthcareOnSurfaceVariant,
    error = AlertRed,
    errorContainer = AlertRedContainer
)

@Composable
fun HmtcTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
