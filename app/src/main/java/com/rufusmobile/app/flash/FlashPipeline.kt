package com.rufusmobile.app.flash

import com.rufusmobile.app.model.FlashConfig
import com.rufusmobile.app.model.ImageDescriptor

interface FlashStrategy {
    suspend fun execute(image: ImageDescriptor, config: FlashConfig, onProgress: (Long) -> Unit)
}

class FlashPipeline(private val raw: FlashStrategy, private val hybrid: FlashStrategy, private val windows: FlashStrategy) {
    fun select(image: ImageDescriptor): FlashStrategy = when (image.kind.name) {
        "WINDOWS_ISO" -> windows
        "HYBRID_ISO" -> hybrid
        else -> raw
    }
}