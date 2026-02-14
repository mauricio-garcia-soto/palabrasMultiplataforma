package com.example.palabrasmultiplaforma

import App
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "PalabrasMultiPlaforma",
    ) {
        App()
    }
}