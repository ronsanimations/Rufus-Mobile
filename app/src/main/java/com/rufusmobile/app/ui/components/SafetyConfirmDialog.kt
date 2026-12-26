package com.rufusmobile.app.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.rufusmobile.app.model.UsbDriveInfo

@Composable
fun SafetyConfirmDialog(drive: UsbDriveInfo, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = { Button(onClick = onConfirm) { Text("Wipe & Flash") } },
        title = { Text("Overwrite USB Drive?") },
        text = { Text("All data on ${drive.productLabel} (${drive.vendorId}:${drive.productId}) will be erased.") }
    )
}