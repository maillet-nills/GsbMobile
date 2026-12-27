package com.example.gsbmobile.ui.screens

import com.example.gsbmobile.ui.theme.Primary
import com.example.gsbmobile.ui.theme.Secondary
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Écran de démarrage.
 *
 * @param onLoginClick ouvre la connexion
 * @param onRegisterClick ouvre l’inscription
 */
@Composable
fun OnStartupScreen(
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Primary)
            .safeDrawingPadding()
            .padding(24.dp)
    ) {
        Text(
            text = "GSB-Mobile",
            modifier = Modifier.align(Alignment.TopStart),
            color = Secondary,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Prendre ses rendez-vous sur mobile",
            modifier = Modifier.align(Alignment.CenterStart),
            color = Secondary,
            fontSize = 36.sp,
            lineHeight = 42.sp,
            fontWeight = FontWeight.Bold
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Button(
                onClick = onLoginClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Secondary,
                    contentColor = Primary
                )
            ) {
                Text("Se connecter")
            }
            OutlinedButton(
                onClick = onRegisterClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, Secondary),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Secondary)
            ) {
                Text("S’inscrire")
            }
        }
    }
}

@Preview
@Composable
private fun OnStartupScreenPreview() {
    OnStartupScreen(onLoginClick = {}, onRegisterClick = {})
}