package com.example.todolist.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.sp
import com.example.todolist.R

private val manrope = FontFamily(
    Font(R.font.manrope_450, FontWeight.Normal),
    Font(R.font.manrope_750, FontWeight.Bold)
)
private fun face(size: Int, weight: FontWeight = FontWeight.Normal) =
    TextStyle(fontFamily = manrope, fontSize = size.sp,
        lineHeight = (size + 6).sp, fontWeight = weight)

val TrailType = Typography(
    headlineLarge = face(31, FontWeight.Bold),
    titleLarge = face(22, FontWeight.Bold),
    titleMedium = face(17, FontWeight.Bold),
    bodyLarge = face(16), bodyMedium = face(14),
    labelLarge = face(14, FontWeight.Bold),
    labelSmall = face(12, FontWeight.Bold)
)
