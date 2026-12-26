package com.example.gsbmobile.data.vm

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.gsbmobile.data.models.User

class SessionViewModel : ViewModel() {
    var currentUser by mutableStateOf<User?>(null)
}