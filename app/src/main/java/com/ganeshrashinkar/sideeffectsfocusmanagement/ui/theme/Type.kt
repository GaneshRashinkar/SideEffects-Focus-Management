package com.ganeshrashinkar.sideeffectsfocusmanagement.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.ganeshrashinkar.sideeffectsfocusmanagement.R

// Set of Material typography styles to start with

val HostGroteskLight = FontFamily(Font(R.font.host_grotesk_light))
val HostGroteskRegular = FontFamily(Font(R.font.host_grotesk_regular))
val HostGroteskSemibold = FontFamily(Font(R.font.host_grotesk_semibold))
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = HostGroteskLight,
        fontWeight = FontWeight.Light,
        fontSize = 32.sp,
        textAlign = TextAlign.Center,
        color = TextPrimary
    ),
    titleLarge = TextStyle(
        fontFamily = HostGroteskSemibold,
        fontWeight = FontWeight.SemiBold,
        fontSize = 32.sp,
        color = TextPrimary
    ),
    bodySmall = TextStyle(
        fontFamily = HostGroteskRegular,
        fontSize = 16.sp,
        color = TextPrimary
    ),
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)