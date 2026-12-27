package com.example.gsbmobile.ui.auth

import android.widget.Toast
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import at.favre.lib.crypto.bcrypt.BCrypt
import com.example.gsbmobile.data.AppDatabase
import com.example.gsbmobile.data.models.User
import kotlinx.coroutines.launch

/**
 * Écran de connexion, avec vérification BCrypt.
 *
 * @param onBackClick retour à l’écran précédent
 * @param onLoginClick action après connexion, avec l’utilisateur
 * @param onRegisterClick ouvre l’inscription
 */
@Composable
fun LoginScreen(
    onBackClick: () -> Unit,
    onLoginClick: (User?) -> Unit,
    onRegisterClick: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val userDao = AppDatabase.getInstance(context).userDao()

    AuthLayout(
        title = "Bon retour parmi nous",
        primaryText = "Se connecter",
        secondaryText = "Inscrivez-vous",
        onBackClick = onBackClick,
        onPrimaryClick = {
            scope.launch {

                if (email.isNotBlank() && password.isNotBlank()) {

                    if (userDao.findPwdByMail(email) == null) {
                        Toast.makeText(context, "Mot de passe ou email incorrect", Toast.LENGTH_LONG).show()
                        return@launch
                    }
                    val isValid = BCrypt.verifyer().verify(password.toCharArray(), userDao.findPwdByMail(email)).verified

                    if (isValid){
                        onLoginClick(userDao.findByMail(email))
                        Toast.makeText(context, "Connexion réussie", Toast.LENGTH_LONG).show()
                    } else {
                        Toast.makeText(context, "Mot de passe ou email incorrect", Toast.LENGTH_LONG).show()
                    }
                } else {
                    Toast.makeText(context, "Champs vides ou manquants", Toast.LENGTH_LONG).show()
                }
            }
        },
        onSecondaryClick = onRegisterClick
    ) {
        AuthTextField(email, { email = it }, "Email", Icons.Filled.Email, KeyboardType.Email)
        AuthPasswordField(password, { password = it }, "Mot de passe")
    }
}

@Preview
@Composable
private fun LoginScreenPreview() {
    LoginScreen(onBackClick = {}, onLoginClick = {}, onRegisterClick = {})
}