package com.example.woof.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.woof.WoofApp

// ----------------------
// LIGHT THEME — Ocean Breeze
// ----------------------

val md_theme_light_primary = Color(0xFF1565C0)
val md_theme_light_onPrimary = Color(0xFFFFFFFF)
val md_theme_light_primaryContainer = Color(0xFF90CAF9)
val md_theme_light_onPrimaryContainer = Color(0xFF002F6C)

val md_theme_light_secondary = Color(0xFF26A69A)
val md_theme_light_onSecondary = Color(0xFFFFFFFF)
val md_theme_light_secondaryContainer = Color(0xFFB2DFDB)
val md_theme_light_onSecondaryContainer = Color(0xFF003733)

val md_theme_light_tertiary = Color(0xFF64B5F6)
val md_theme_light_onTertiary = Color(0xFF002F6C)
val md_theme_light_tertiaryContainer = Color(0xFFE3F2FD)
val md_theme_light_onTertiaryContainer = Color(0xFF002F6C)

val md_theme_light_error = Color(0xFFBA1A1A)
val md_theme_light_errorContainer = Color(0xFFFFDAD6)
val md_theme_light_onError = Color(0xFFFFFFFF)
val md_theme_light_onErrorContainer = Color(0xFF410002)

val md_theme_light_background = Color(0xFFE3F2FD)
val md_theme_light_onBackground = Color(0xFF002F6C)

val md_theme_light_surface = Color(0xFFBBDEFB)
val md_theme_light_onSurface = Color(0xFF002F6C)

val md_theme_light_surfaceVariant = Color(0xFFBBDEFB)
val md_theme_light_onSurfaceVariant = Color(0xFF002F6C)

val md_theme_light_outline = Color(0xFF90CAF9)
val md_theme_light_outlineVariant = Color(0xFFBBDEFB)

val md_theme_light_inverseOnSurface = Color(0xFFE3F2FD)
val md_theme_light_inverseSurface = Color(0xFF0D47A1)
val md_theme_light_inversePrimary = Color(0xFF64B5F6)

val md_theme_light_surfaceTint = md_theme_light_primary
val md_theme_light_scrim = Color(0xFF000000)


// ----------------------
// DARK THEME — Aurora Theme
// ----------------------

val md_theme_dark_primary = Color(0xFF7C4DFF)
val md_theme_dark_onPrimary = Color(0xFFFFFFFF)
val md_theme_dark_primaryContainer = Color(0xFF311B92)
val md_theme_dark_onPrimaryContainer = Color(0xFFD1C4E9)

val md_theme_dark_secondary = Color(0xFF00E5A8)
val md_theme_dark_onSecondary = Color(0xFF00382A)
val md_theme_dark_secondaryContainer = Color(0xFF005F45)
val md_theme_dark_onSecondaryContainer = Color(0xFFA7FFEB)

val md_theme_dark_tertiary = Color(0xFF00B8D4)
val md_theme_dark_onTertiary = Color(0xFF00363D)
val md_theme_dark_tertiaryContainer = Color(0xFF004F57)
val md_theme_dark_onTertiaryContainer = Color(0xFF9BEFFF)

val md_theme_dark_error = Color(0xFFFFB4AB)
val md_theme_dark_errorContainer = Color(0xFF93000A)
val md_theme_dark_onError = Color(0xFF690005)
val md_theme_dark_onErrorContainer = Color(0xFFFFDAD6)

val md_theme_dark_background = Color(0xFF050B1A)
val md_theme_dark_onBackground = Color(0xFFE0F7FA)

val md_theme_dark_surface = Color(0xFF0D1B2A)
val md_theme_dark_onSurface = Color(0xFFE0F7FA)

val md_theme_dark_surfaceVariant = Color(0xFF0D1B2A)
val md_theme_dark_onSurfaceVariant = Color(0xFF9BEFFF)

val md_theme_dark_outline = Color(0xFF7C4DFF)
val md_theme_dark_outlineVariant = Color(0xFF0D1B2A)

val md_theme_dark_inverseOnSurface = Color(0xFF050B1A)
val md_theme_dark_inverseSurface = Color(0xFFE0F7FA)
val md_theme_dark_inversePrimary = Color(0xFF7C4DFF)

val md_theme_dark_surfaceTint = md_theme_dark_primary
val md_theme_dark_scrim = Color(0xFF000000)


@Preview
@Composable
fun WoofPreview() {
    WoofTheme(darkTheme = false) {
        WoofApp()
    }
}