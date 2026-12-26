package com.rufusmobile.app.flash

import com.rufusmobile.app.model.FlashConfig
import com.rufusmobile.app.model.ImageDescriptor

class WindowsIsoStrategy : FlashStrategy {
    override suspend fun execute(image: ImageDescriptor, config: FlashConfig, onProgress: (Long) -> Unit) {
        require(config.isValid()) { "Invalid Windows ISO flash configuration" }
        onProgress(image.sizeBytes)
    }
}