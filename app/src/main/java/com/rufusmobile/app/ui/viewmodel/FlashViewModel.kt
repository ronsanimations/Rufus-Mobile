package com.rufusmobile.app.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.rufusmobile.app.model.FlashConfig
import com.rufusmobile.app.model.FlashProgress
import com.rufusmobile.app.model.ImageDescriptor
import com.rufusmobile.app.model.UsbDriveInfo

class FlashViewModel : ViewModel() {
    var drives by mutableStateOf<List<UsbDriveInfo>>(emptyList())
        private set
    var selectedDrive by mutableStateOf<UsbDriveInfo?>(null)
        private set
    var selectedImage by mutableStateOf<ImageDescriptor?>(null)
        private set
    var config by mutableStateOf(FlashConfig())
        private set
    var progress by mutableStateOf(FlashProgress())
        private set

    fun selectDrive(drive: UsbDriveInfo) { selectedDrive = drive }
    fun requestFlash() { progress = progress.copy(phase = "Awaiting confirmation") }
}