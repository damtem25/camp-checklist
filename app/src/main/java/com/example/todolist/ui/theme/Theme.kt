package com.example.todolist.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun TrailTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TrailColors,
        typography = TrailType,
        shapes = TrailShapes,
        content = content
    )
}
