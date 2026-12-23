package com.example.gsbmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import com.example.gsbmobile.data.AppDatabase
import com.example.gsbmobile.data.models.ProfessionalDao
import com.example.gsbmobile.data.models.UserDao
import com.example.gsbmobile.ui.navigation.AppDestinations
import com.example.gsbmobile.ui.theme.GsbMobileTheme
import com.example.gsbmobile.ui.theme.Info

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val userDao = AppDatabase.getInstance(applicationContext).userDao()
        val professionalDao = AppDatabase.getInstance(applicationContext).professionalDao()
        val appointmentDao = AppDatabase.getInstance(applicationContext).appointmentDao()

        enableEdgeToEdge()
        setContent {
            GsbMobileTheme {
                GsbMobileApp()
            }
        }
    }
}