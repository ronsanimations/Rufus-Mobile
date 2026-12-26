package com.rufusmobile.app.model

enum class ImageKind {
    RAW_IMG,
    HYBRID_ISO,
    WINDOWS_ISO,
    UNKNOWN
}

data class ImageDescriptor(
    val fileName: String,
    val sizeBytes: Long,
    val kind: ImageKind,
    val requiresWimSplitOrNtfs: Boolean
)