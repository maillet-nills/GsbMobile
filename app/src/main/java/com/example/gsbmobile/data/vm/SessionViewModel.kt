package com.example.gsbmobile.data.vm

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.gsbmobile.data.models.User

/**
 * Conserve l’utilisateur connecté pendant la session.
 */
class SessionViewModel : ViewModel() {
    var currentUser by mutableStateOf<User?>(null)
}