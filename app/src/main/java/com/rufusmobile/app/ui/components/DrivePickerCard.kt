package com.rufusmobile.app.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.rufusmobile.app.model.UsbDriveInfo

@Composable
fun DrivePickerCard(drives: List<UsbDriveInfo>, selected: UsbDriveInfo?, onSelect: (UsbDriveInfo) -> Unit) {
    Text(selected?.productLabel ?: "No USB OTG drive detected (${drives.size})")
}