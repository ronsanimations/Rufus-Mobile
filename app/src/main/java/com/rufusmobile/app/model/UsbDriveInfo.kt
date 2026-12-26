package com.rufusmobile.app.model

data class UsbDriveInfo(
    val deviceName: String,
    val vendorId: Int,
    val productId: Int,
    val productLabel: String,
    val capacityBytes: Long
)