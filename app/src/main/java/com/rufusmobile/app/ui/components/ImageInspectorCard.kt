package com.rufusmobile.app.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.rufusmobile.app.model.ImageDescriptor

@Composable
fun ImageInspectorCard(image: ImageDescriptor?) {
    Text(image?.let { "${it.fileName} (${it.kind})" } ?: "Select an .iso, .img, or .dd file")
}