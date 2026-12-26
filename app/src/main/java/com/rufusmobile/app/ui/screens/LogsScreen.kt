package com.rufusmobile.app.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun LogsScreen(logs: List<String>) {
    Text(logs.lastOrNull() ?: "No USB logs yet.")
}