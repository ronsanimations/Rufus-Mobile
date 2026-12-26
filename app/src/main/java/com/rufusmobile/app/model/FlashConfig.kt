package com.rufusmobile.app.model

enum class PartitionScheme { MBR, GPT }
enum class FilesystemType { FAT32, EXFAT, NTFS, RAW }

data class FlashConfig(
    val partitionScheme: PartitionScheme = PartitionScheme.GPT,
    val filesystem: FilesystemType = FilesystemType.FAT32,
    val splitWimEnabled: Boolean = false,
    val largestPayloadFileBytes: Long = 0L,
    val verifyAfterWrite: Boolean = true
) {
    fun isValid(): Boolean {
        val fat32Limit = 4L * 1024L * 1024L * 1024L
        if (filesystem == FilesystemType.FAT32 && largestPayloadFileBytes > fat32Limit && !splitWimEnabled) {
            return false
        }
        return true
    }
}