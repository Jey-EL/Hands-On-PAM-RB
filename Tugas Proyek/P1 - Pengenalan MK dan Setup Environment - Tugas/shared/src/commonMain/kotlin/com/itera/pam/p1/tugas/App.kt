package com.itera.pam.p1.tugas

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.painterResource

import p1_pengenalanmkdansetupenvironment_tugas.shared.generated.resources.Res
import p1_pengenalanmkdansetupenvironment_tugas.shared.generated.resources.compose_multiplatform

@Composable
fun App() {
    MaterialTheme {
        val platform = getPlatform()

        Column {
            Text("Halo, Jundi Lamtara!")
            Text("NIM: 124140190")
            Text("Platform: ${platform.name}")
        }
    }
}
