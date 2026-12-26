package com.rufusmobile.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rufusmobile.app.ui.components.DrivePickerCard
import com.rufusmobile.app.ui.components.ImageInspectorCard
import com.rufusmobile.app.ui.viewmodel.FlashViewModel

@Composable
fun FlashScreen(vm: FlashViewModel = viewModel()) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Rufus Mobile")
        DrivePickerCard(vm.drives, vm.selectedDrive) { vm.selectDrive(it) }
        ImageInspectorCard(vm.selectedImage)
        Button(onClick = { vm.requestFlash() }) { Text("START") }
    }
}