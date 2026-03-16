package com.example.woof.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.woof.R
import com.example.woof.WoofApp

val Caveat = FontFamily(
    Font(R.font.caveat_regular, FontWeight.Normal),
    Font(R.font.caveat_bold, FontWeight.Bold)
)

val ShadowsIntoLight = FontFamily(
    Font(R.font.shadowsintolight_regular)
)

val LightTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = Caveat,
        fontWeight = FontWeight.Bold,
        fontSize = 50.sp
    ),
    displayMedium = TextStyle(
        fontFamily = Caveat,
        fontWeight = FontWeight.Bold,
        fontSize = 30.sp
    ),
    labelSmall = TextStyle(
        fontFamily = Caveat,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = Caveat,
        fontWeight = FontWeight.Normal,
        fontSize = 25.sp
    )
)

val DarkTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = ShadowsIntoLight,
        fontWeight = FontWeight.Normal,
        fontSize = 50.sp
    ),
    displayMedium = TextStyle(
        fontFamily = ShadowsIntoLight,
        fontWeight = FontWeight.Normal,
        fontSize = 30.sp
    ),
    labelSmall = TextStyle(
        fontFamily = ShadowsIntoLight,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = ShadowsIntoLight,
        fontWeight = FontWeight.Normal,
        fontSize = 25.sp
    )
)

@Preview
@Composable
fun WoofDarkThemePreview() {
    WoofTheme(darkTheme = false) {
        WoofApp()
    }
}
