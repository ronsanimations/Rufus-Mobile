package com.rufusmobile.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rufusmobile.app.ui.theme.RufusBlue
import com.rufusmobile.app.ui.theme.RufusBorder
import com.rufusmobile.app.ui.theme.RufusSurface
import com.rufusmobile.app.ui.theme.RufusTextMuted
import com.rufusmobile.app.ui.theme.RufusTextPrimary

@Composable
fun ImageInspectorCard(
    bootSelectionLabel: String,
    bootOptions: List<String>,
    onBootOptionSelected: (String) -> Unit,
    onSelectImageClick: () -> Unit,
    onVerifyChecksumClick: () -> Unit,
    hasValidChecksum: Boolean,
    enabled: Boolean = true,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Boot selection",
            style = MaterialTheme.typography.labelMedium,
            color = RufusTextPrimary
        )
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RufusDropdownBox(
                label = bootSelectionLabel,
                options = bootOptions,
                onOptionSelected = onBootOptionSelected,
                enabled = enabled,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(6.dp))

            // Checksum / verification circle icon
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(28.dp)
                    .border(
                        width = 1.dp,
                        color = if (hasValidChecksum) RufusBlue else RufusBorder,
                        shape = CircleShape
                    )
                    .clickable(enabled = enabled) { onVerifyChecksumClick() }
            ) {
                Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = "Verify checksum",
                    tint = if (hasValidChecksum) RufusBlue else RufusTextMuted,
                    modifier = Modifier.size(16.dp)
                )
            }
            Spacer(modifier = Modifier.width(6.dp))

            // Rufus-style SELECT split button
            Surface(
                color = RufusSurface,
                shape = RoundedCornerShape(2.dp),
                border = BorderStroke(1.dp, RufusBorder),
                modifier = Modifier.height(38.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxHeight()
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxHeight()
                            .clickable(enabled = enabled) { onSelectImageClick() }
                            .padding(horizontal = 14.dp)
                    ) {
                        Text(
                            text = "SELECT",
                            style = MaterialTheme.typography.labelLarge,
                            color = RufusTextPrimary
                        )
                    }
                    VerticalDivider(
                        thickness = 1.dp,
                        color = RufusBorder,
                        modifier = Modifier.fillMaxHeight()
                    )
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxHeight()
                            .clickable(enabled = enabled) { onSelectImageClick() }
                            .padding(horizontal = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowDown,
                            contentDescription = "More selection options",
                            tint = RufusTextPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}