package com.rufusmobile.app.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.rufusmobile.app.model.FlashConfig

@Composable
fun FlashOptionsSheet(config: FlashConfig, onChange: (FlashConfig) -> Unit) {
    Text("Scheme: ${config.partitionScheme} | FS: ${config.filesystem}")
}