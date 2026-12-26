package com.rufusmobile.app.usb

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager
import com.rufusmobile.app.model.UsbDriveInfo

class UsbHostController(private val context: Context) {
    private val manager = context.getSystemService(Context.USB_SERVICE) as UsbManager

    fun listMassStorageDevices(): List<UsbDriveInfo> =
        manager.deviceList.values
            .filter { dev -> (0 until dev.interfaceCount).any { dev.getInterface(it).interfaceClass == 8 } }
            .map { dev ->
                UsbDriveInfo(
                    deviceName = dev.deviceName,
                    vendorId = dev.vendorId,
                    productId = dev.productId,
                    productLabel = dev.productName ?: "USB Flash Drive",
                    capacityBytes = 0L
                )
            }

    fun requestPermission(device: UsbDevice) {
        val pi = PendingIntent.getBroadcast(
            context, 0,
            Intent(ACTION_USB_PERMISSION).setPackage(context.packageName),
            PendingIntent.FLAG_IMMUTABLE
        )
        manager.requestPermission(device, pi)
    }

    companion object {
        const val ACTION_USB_PERMISSION = "com.rufusmobile.app.USB_PERMISSION"
    }
}