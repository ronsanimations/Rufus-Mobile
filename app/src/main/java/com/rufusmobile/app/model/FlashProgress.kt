package com.rufusmobile.app.model

data class FlashProgress(
    val phase: String = "Idle",
    val bytesWritten: Long = 0L,
    val totalBytes: Long = 0L,
    val isRunning: Boolean = false,
    val error: String? = null
)