package com.rufusmobile.app.flash

import com.rufusmobile.app.model.FlashConfig
import com.rufusmobile.app.model.ImageDescriptor

class HybridIsoStrategy : FlashStrategy {
    override suspend fun execute(image: ImageDescriptor, config: FlashConfig, onProgress: (Long) -> Unit) {
        onProgress(image.sizeBytes)
    }
}