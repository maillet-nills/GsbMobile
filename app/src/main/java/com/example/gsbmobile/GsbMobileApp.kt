package com.example.gsbmobile

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import com.example.gsbmobile.ui.navigation.AppNavigationBar

@PreviewScreenSizes
@Composable
fun GsbMobileApp() {
    AppNavigationBar(modifier = Modifier.fillMaxSize())
}