package com.example.smart_notes.ui.theme

import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

// Professional Note Colors
val NoteYellow = Color(0xFFFFF59D)
val NoteBlue = Color(0xFF90CAF9)
val NoteRed = Color(0xFFEF9A9A)
val NoteGreen = Color(0xFFA5D6A7)
val NotePurple = Color(0xFFCE93D8)

// Helper to pick a color based on ID
fun getNoteColor(id: Int): Color {
    val colors = listOf(NoteYellow, NoteBlue, NoteRed, NoteGreen, NotePurple)
    return colors[id % colors.size]
}