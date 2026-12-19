package com.example.gsbmobile.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import com.example.gsbmobile.ui.navigation.AppNavigationBar

@PreviewScreenSizes
@Composable
fun ScheduleScreen () {
    Box(modifier = Modifier.fillMaxSize()){
        Text("This is Schedule Screen")
    }
}