package com.rufusmobile.app.image

import com.rufusmobile.app.model.ImageDescriptor
import com.rufusmobile.app.model.ImageKind

class ImageClassifier {
    fun classify(
        fileName: String,
        sizeBytes: Long,
        hasIso9660Pvd: Boolean,
        hasUdfVolume: Boolean,
        largestWimEntryBytes: Long
    ): ImageDescriptor {
        val lower = fileName.lowercase()
        val fat32Limit = 4L * 1024L * 1024L * 1024L
        return when {
            lower.endsWith(".img") || lower.endsWith(".dd") ->
                ImageDescriptor(fileName, sizeBytes, ImageKind.RAW_IMG, false)
            hasUdfVolume && lower.endsWith(".iso") ->
                ImageDescriptor(fileName, sizeBytes, ImageKind.WINDOWS_ISO, largestWimEntryBytes > fat32Limit)
            hasIso9660Pvd && lower.endsWith(".iso") ->
                ImageDescriptor(fileName, sizeBytes, ImageKind.HYBRID_ISO, false)
            else ->
                ImageDescriptor(fileName, sizeBytes, ImageKind.UNKNOWN, false)
        }
    }
}