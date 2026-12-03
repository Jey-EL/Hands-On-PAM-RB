package com.itera.pam.p1.tugas

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "P1 - Pengenalan MK dan Setup Environment - Tugas",
    ) {
        App()
    }
}
