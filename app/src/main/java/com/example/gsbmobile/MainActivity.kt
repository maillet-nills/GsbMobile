package com.example.gsbmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.gsbmobile.ui.theme.GsbMobileTheme

/**
 * Activité principale qui affiche l’application Jetpack Compose.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            GsbMobileTheme {
                GsbMobileApp()
            }
        }
    }
}