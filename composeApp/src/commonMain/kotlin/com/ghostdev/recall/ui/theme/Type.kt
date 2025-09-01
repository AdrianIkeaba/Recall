package com.ghostdev.recall.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import recall.composeapp.generated.resources.DMSans_Italic_Variable
import recall.composeapp.generated.resources.DMSans_Variable
import recall.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.Font
import recall.composeapp.generated.resources.optima_bold
import recall.composeapp.generated.resources.optima_italic
import recall.composeapp.generated.resources.optima_medium
import recall.composeapp.generated.resources.optima_regular

@Composable
fun dmSansFontFamily() = FontFamily(
    // Regular
    Font(Res.font.DMSans_Variable, weight = FontWeight.W100),
    Font(Res.font.DMSans_Variable, weight = FontWeight.W200),
    Font(Res.font.DMSans_Variable, weight = FontWeight.W300),
    Font(Res.font.DMSans_Variable, weight = FontWeight.W400),
    Font(Res.font.DMSans_Variable, weight = FontWeight.W500),
    Font(Res.font.DMSans_Variable, weight = FontWeight.W600),
    Font(Res.font.DMSans_Variable, weight = FontWeight.W700),
    Font(Res.font.DMSans_Variable, weight = FontWeight.W800),
    Font(Res.font.DMSans_Variable, weight = FontWeight.W900),

    //Italic
    Font(Res.font.DMSans_Italic_Variable, weight = FontWeight.W100, style = FontStyle.Italic),
    Font(Res.font.DMSans_Italic_Variable, weight = FontWeight.W200, style = FontStyle.Italic),
    Font(Res.font.DMSans_Italic_Variable, weight = FontWeight.W300, style = FontStyle.Italic),
    Font(Res.font.DMSans_Italic_Variable, weight = FontWeight.W400, style = FontStyle.Italic),
    Font(Res.font.DMSans_Italic_Variable, weight = FontWeight.W500, style = FontStyle.Italic),
    Font(Res.font.DMSans_Italic_Variable, weight = FontWeight.W600, style = FontStyle.Italic),
    Font(Res.font.DMSans_Italic_Variable, weight = FontWeight.W700, style = FontStyle.Italic),
    Font(Res.font.DMSans_Italic_Variable, weight = FontWeight.W800, style = FontStyle.Italic),
    Font(Res.font.DMSans_Italic_Variable, weight = FontWeight.W900, style = FontStyle.Italic)
)

@Composable
fun optimaFontFamily() = FontFamily(
    Font(Res.font.optima_regular, weight = FontWeight.Normal),
    Font(Res.font.optima_medium, weight = FontWeight.Medium),
    Font(Res.font.optima_bold, weight = FontWeight.Bold),
    Font(Res.font.optima_italic, weight = FontWeight.Normal, style = FontStyle.Italic)
)


@Composable
fun dmSansTypography() = Typography().run {
    val fontFamily = dmSansFontFamily()
    copy(
        displayLarge = displayLarge.copy(fontFamily = fontFamily),
        displayMedium = displayMedium.copy(fontFamily = fontFamily),
        displaySmall = displaySmall.copy(fontFamily = fontFamily),
        headlineLarge = headlineLarge.copy(fontFamily = fontFamily),
        headlineMedium = headlineMedium.copy(fontFamily = fontFamily),
        headlineSmall = headlineSmall.copy(fontFamily = fontFamily),
        titleLarge = titleLarge.copy(fontFamily = fontFamily),
        titleMedium = titleMedium.copy(fontFamily = fontFamily),
        titleSmall = titleSmall.copy(fontFamily = fontFamily),
        bodyLarge = bodyLarge.copy(fontFamily =  fontFamily),
        bodyMedium = bodyMedium.copy(fontFamily = fontFamily),
        bodySmall = bodySmall.copy(fontFamily = fontFamily),
        labelLarge = labelLarge.copy(fontFamily = fontFamily),
        labelMedium = labelMedium.copy(fontFamily = fontFamily),
        labelSmall = labelSmall.copy(fontFamily = fontFamily)
    )
}

@Composable
fun optimaTypography() = Typography().run {
    val fontFamily = optimaFontFamily()
    copy(
        displayLarge = displayLarge.copy(fontFamily = fontFamily),
        displayMedium = displayMedium.copy(fontFamily = fontFamily),
        displaySmall = displaySmall.copy(fontFamily = fontFamily),
        headlineLarge = headlineLarge.copy(fontFamily = fontFamily),
        headlineMedium = headlineMedium.copy(fontFamily = fontFamily),
        headlineSmall = headlineSmall.copy(fontFamily = fontFamily),
        titleLarge = titleLarge.copy(fontFamily = fontFamily),
        titleMedium = titleMedium.copy(fontFamily = fontFamily),
        titleSmall = titleSmall.copy(fontFamily = fontFamily),
        bodyLarge = bodyLarge.copy(fontFamily =  fontFamily),
        bodyMedium = bodyMedium.copy(fontFamily = fontFamily),
        bodySmall = bodySmall.copy(fontFamily = fontFamily),
        labelLarge = labelLarge.copy(fontFamily = fontFamily),
        labelMedium = labelMedium.copy(fontFamily = fontFamily),
        labelSmall = labelSmall.copy(fontFamily = fontFamily)
    )
}

