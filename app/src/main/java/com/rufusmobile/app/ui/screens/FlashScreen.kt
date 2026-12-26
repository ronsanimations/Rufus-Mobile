package com.rufusmobile.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rufusmobile.app.ui.components.DrivePickerCard
import com.rufusmobile.app.ui.components.ImageInspectorCard
import com.rufusmobile.app.ui.components.RufusDropdownBox
import com.rufusmobile.app.ui.theme.RufusBg
import com.rufusmobile.app.ui.theme.RufusBlue
import com.rufusmobile.app.ui.theme.RufusBorder
import com.rufusmobile.app.ui.theme.RufusBorderSubtle
import com.rufusmobile.app.ui.theme.RufusDisabledSurface
import com.rufusmobile.app.ui.theme.RufusProgressFill
import com.rufusmobile.app.ui.theme.RufusProgressTrack
import com.rufusmobile.app.ui.theme.RufusSurface
import com.rufusmobile.app.ui.theme.RufusTextMuted
import com.rufusmobile.app.ui.theme.RufusTextPrimary

@Composable
fun FlashScreen(
    devices: List<String> = listOf("USB Drive [64 GB]"),
    selectedDevice: String = devices.firstOrNull().orEmpty(),
    onDeviceSelected: (String) -> Unit = {},
    bootSelectionLabel: String = "Disk or ISO image (Please select)",
    onSelectImageClick: () -> Unit = {},
    onVerifyChecksumClick: () -> Unit = {},
    onSaveImageClick: () -> Unit = {},
    hasValidChecksum: Boolean = false,
    volumeLabel: String = "RUFUS_MOBILE",
    onVolumeLabelChange: (String) -> Unit = {},
    partitionScheme: String = "MBR",
    onPartitionSchemeChange: (String) -> Unit = {},
    targetSystem: String = "BIOS (or UEFI-CSM)",
    onTargetSystemChange: (String) -> Unit = {},
    fileSystem: String = "Large FAT32 (Default)",
    onFileSystemChange: (String) -> Unit = {},
    clusterSize: String = "32 kilobytes (Default)",
    onClusterSizeChange: (String) -> Unit = {},
    progressFraction: Float = 0f,
    statusText: String = "READY",
    footerMessage: String = "device found",
    isFlashing: Boolean = false,
    onStartClick: () -> Unit = {},
    onCloseClick: () -> Unit = {},
    onOpenAbout: () -> Unit = {},
    onOpenLogs: () -> Unit = {},
    onOpenOptions: () -> Unit = {}
) {
    var showAdvancedDrive by remember { mutableStateOf(true) }
    var showAdvancedFormat by remember { mutableStateOf(true) }

    var listUsbHardDrives by remember { mutableStateOf(false) }
    var addBiosFixes by remember { mutableStateOf(false) }
    var uefiValidation by remember { mutableStateOf(false) }

    var quickFormat by remember { mutableStateOf(true) }
    var extendedLabelAndIcon by remember { mutableStateOf(true) }
    var checkBadBlocks by remember { mutableStateOf(false) }
    var badBlockPasses by remember { mutableStateOf("1 pass") }

    val imageSelected = bootSelectionLabel != "Disk or ISO image (Please select)"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(RufusBg)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            // === DRIVE PROPERTIES ===
            RufusSectionHeader(title = "Drive Properties")
            Spacer(modifier = Modifier.height(8.dp))

            DrivePickerCard(
                devices = devices,
                selectedDevice = selectedDevice,
                onDeviceSelected = onDeviceSelected,
                onSaveImageClick = onSaveImageClick,
                enabled = !isFlashing
            )

            Spacer(modifier = Modifier.height(10.dp))

            ImageInspectorCard(
                bootSelectionLabel = bootSelectionLabel,
                bootOptions = listOf("Disk or ISO image (Please select)", "Non bootable", "FreeDOS"),
                onBootOptionSelected = {},
                onSelectImageClick = onSelectImageClick,
                onVerifyChecksumClick = onVerifyChecksumClick,
                hasValidChecksum = hasValidChecksum,
                enabled = !isFlashing
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 2-column row: Partition scheme / Target system
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Partition scheme", style = MaterialTheme.typography.labelMedium, color = RufusTextPrimary)
                    Spacer(modifier = Modifier.height(4.dp))
                    RufusDropdownBox(
                        label = partitionScheme,
                        options = listOf("MBR", "GPT"),
                        onOptionSelected = onPartitionSchemeChange,
                        enabled = imageSelected && !isFlashing
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Target system", style = MaterialTheme.typography.labelMedium, color = RufusTextPrimary)
                    Spacer(modifier = Modifier.height(4.dp))
                    RufusDropdownBox(
                        label = targetSystem,
                        options = listOf("BIOS (or UEFI-CSM)", "UEFI (non CSM)"),
                        onOptionSelected = onTargetSystemChange,
                        enabled = imageSelected && !isFlashing
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            RufusExpanderToggle(
                expanded = showAdvancedDrive,
                expandedText = "Hide advanced drive properties",
                collapsedText = "Show advanced drive properties",
                onToggle = { showAdvancedDrive = !showAdvancedDrive }
            )

            if (showAdvancedDrive) {
                RufusCheckboxRow(
                    text = "List USB Hard Drives",
                    checked = listUsbHardDrives,
                    enabled = !isFlashing,
                    onCheckedChange = { listUsbHardDrives = it }
                )
                RufusCheckboxRow(
                    text = "Add fixes for old BIOSes (extra partition, align, etc.)",
                    checked = addBiosFixes,
                    enabled = imageSelected && !isFlashing,
                    onCheckedChange = { addBiosFixes = it }
                )
                RufusCheckboxRow(
                    text = "Enable runtime UEFI media validation",
                    checked = uefiValidation,
                    enabled = imageSelected && !isFlashing,
                    onCheckedChange = { uefiValidation = it }
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // === FORMAT OPTIONS ===
            RufusSectionHeader(title = "Format Options")
            Spacer(modifier = Modifier.height(8.dp))

            Text("Volume label", style = MaterialTheme.typography.labelMedium, color = RufusTextPrimary)
            Spacer(modifier = Modifier.height(4.dp))
            RufusTextField(
                value = volumeLabel,
                onValueChange = onVolumeLabelChange,
                enabled = !isFlashing
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 2-column row: File system / Cluster size
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("File system", style = MaterialTheme.typography.labelMedium, color = RufusTextPrimary)
                    Spacer(modifier = Modifier.height(4.dp))
                    RufusDropdownBox(
                        label = fileSystem,
                        options = listOf("Large FAT32 (Default)", "FAT32", "NTFS", "exFAT"),
                        onOptionSelected = onFileSystemChange,
                        enabled = imageSelected && !isFlashing
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Cluster size", style = MaterialTheme.typography.labelMedium, color = RufusTextPrimary)
                    Spacer(modifier = Modifier.height(4.dp))
                    RufusDropdownBox(
                        label = clusterSize,
                        options = listOf("16 kilobytes", "32 kilobytes (Default)", "64 kilobytes"),
                        onOptionSelected = onClusterSizeChange,
                        enabled = imageSelected && !isFlashing
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            RufusExpanderToggle(
                expanded = showAdvancedFormat,
                expandedText = "Hide advanced format options",
                collapsedText = "Show advanced format options",
                onToggle = { showAdvancedFormat = !showAdvancedFormat }
            )

            if (showAdvancedFormat) {
                RufusCheckboxRow(
                    text = "Quick format",
                    checked = quickFormat,
                    enabled = !isFlashing,
                    onCheckedChange = { quickFormat = it }
                )
                RufusCheckboxRow(
                    text = "Create extended label and icon files",
                    checked = extendedLabelAndIcon,
                    enabled = !isFlashing,
                    onCheckedChange = { extendedLabelAndIcon = it }
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RufusCheckboxRow(
                        text = "Check device for bad blocks",
                        checked = checkBadBlocks,
                        enabled = !isFlashing,
                        onCheckedChange = { checkBadBlocks = it },
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    RufusDropdownBox(
                        label = badBlockPasses,
                        options = listOf("1 pass", "2 passes", "4 passes"),
                        onOptionSelected = { badBlockPasses = it },
                        enabled = checkBadBlocks && !isFlashing,
                        modifier = Modifier.width(120.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // === STATUS ===
            RufusSectionHeader(title = "Status")
            Spacer(modifier = Modifier.height(8.dp))

            // Full-width READY / progress bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(34.dp)
                    .background(RufusProgressTrack, RoundedCornerShape(2.dp))
                    .border(1.dp, RufusBorder, RoundedCornerShape(2.dp))
            ) {
                if (progressFraction > 0f) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(progressFraction.coerceIn(0f, 1f))
                            .background(RufusProgressFill)
                    )
                }
                Text(
                    text = statusText,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Medium),
                    color = RufusTextPrimary,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Bottom utility icons + START / CLOSE buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    IconButton(onClick = onOpenAbout, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Outlined.Language, contentDescription = "Language / Web", tint = RufusBlue, modifier = Modifier.size(20.dp))
                    }
                    IconButton(onClick = onOpenAbout, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Outlined.Info, contentDescription = "About", tint = RufusBlue, modifier = Modifier.size(20.dp))
                    }
                    IconButton(onClick = onOpenOptions, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Outlined.Tune, contentDescription = "Options", tint = RufusBlue, modifier = Modifier.size(20.dp))
                    }
                    IconButton(onClick = onOpenLogs, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Outlined.Description, contentDescription = "Logs", tint = RufusBlue, modifier = Modifier.size(20.dp))
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    RufusActionButton(
                        text = if (isFlashing) "STOP" else "START",
                        enabled = devices.isNotEmpty(),
                        onClick = onStartClick,
                        modifier = Modifier.width(88.dp)
                    )
                    RufusActionButton(
                        text = "CLOSE",
                        enabled = true,
                        onClick = onCloseClick,
                        modifier = Modifier.width(88.dp)
                    )
                }
            }
        }

        // Bottom status strip ("device found")
        HorizontalDivider(thickness = 1.dp, color = RufusBorderSubtle)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(RufusBg)
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Text(
                text = footerMessage,
                style = MaterialTheme.typography.bodySmall,
                color = RufusTextPrimary
            )
        }
    }
}

@Composable
private fun RufusSectionHeader(title: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = RufusTextPrimary
        )
        Spacer(modifier = Modifier.width(10.dp))
        HorizontalDivider(
            thickness = 1.dp,
            color = RufusBorder,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun RufusExpanderToggle(
    expanded: Boolean,
    expandedText: String,
    collapsedText: String,
    onToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle() }
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
            contentDescription = null,
            tint = RufusTextPrimary,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = if (expanded) expandedText else collapsedText,
            style = MaterialTheme.typography.bodyMedium,
            color = RufusTextPrimary
        )
    }
}

@Composable
private fun RufusCheckboxRow(
    text: String,
    checked: Boolean,
    enabled: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(enabled = enabled) { onCheckedChange(!checked) }
            .padding(vertical = 1.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            enabled = enabled,
            colors = CheckboxDefaults.colors(
                checkedColor = RufusSurface,
                uncheckedColor = RufusBorder,
                checkmarkColor = RufusTextPrimary,
                disabledCheckedColor = RufusDisabledSurface,
                disabledUncheckedColor = RufusBorderSubtle
            ),
            modifier = Modifier.size(32.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = if (enabled) RufusTextPrimary else RufusTextMuted
        )
    }
}

@Composable
private fun RufusTextField(
    value: String,
    onValueChange: (String) -> Unit,
    enabled: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        color = if (enabled) RufusSurface else RufusDisabledSurface,
        shape = RoundedCornerShape(2.dp),
        border = BorderStroke(1.dp, RufusBorder),
        modifier = modifier
            .fillMaxWidth()
            .height(38.dp)
    ) {
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier.padding(horizontal = 10.dp)
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                enabled = enabled,
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyMedium.copy(
                    color = if (enabled) RufusTextPrimary else RufusTextMuted
                ),
                cursorBrush = SolidColor(RufusBlue),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun RufusActionButton(
    text: String,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = if (enabled) RufusSurface else RufusDisabledSurface,
        shape = RoundedCornerShape(2.dp),
        border = BorderStroke(1.dp, if (enabled) RufusBorder else RufusBorderSubtle),
        modifier = modifier
            .height(38.dp)
            .clickable(enabled = enabled) { onClick() }
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                color = if (enabled) RufusTextPrimary else RufusTextMuted
            )
        }
    }
}