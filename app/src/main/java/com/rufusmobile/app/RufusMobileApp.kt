package com.rufusmobile.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.rufusmobile.app.ui.screens.FlashScreen
import com.rufusmobile.app.ui.theme.RufusMobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RufusMobileTheme {
                FlashScreen()
            }
        }
    }
}