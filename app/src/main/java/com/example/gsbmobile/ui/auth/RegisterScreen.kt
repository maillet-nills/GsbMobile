package com.example.gsbmobile.ui.auth

import android.widget.Toast
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Text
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
 * Écran d’inscription.
 *
 * @param onBackClick retour à l’écran précédent
 * @param onRegisterClick action après l’inscription
 * @param onLoginClick ouvre la connexion
 */
@Composable
fun RegisterScreen(
    onBackClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onLoginClick: () -> Unit
) {
    var lastName by rememberSaveable { mutableStateOf("") }
    var firstName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmation by remember { mutableStateOf("") }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val userDao = AppDatabase.getInstance(context).userDao()

    AuthLayout(
        title = "Inscrivez-vous",
        primaryText = "S’inscrire",
        secondaryText = "Connectez-vous",
        onBackClick = onBackClick,
        onPrimaryClick = {
            scope.launch {

                val exists = userDao.findByMail(email)

                if (email.isNotBlank() && password.isNotBlank() && password == confirmation && exists == null) {

                    userDao.insertUser(
                        User(
                            id = 0,
                            lastName = lastName,
                            firstName = firstName,
                            email = email,
                            hashedPassword = BCrypt.withDefaults().hashToString(12, password.toCharArray())
                        )
                    )
                    onRegisterClick()

                } else if (exists !=null) {
                    Toast.makeText(context, "Compte déjà existant", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(context, "Champs vides ou manquants", Toast.LENGTH_LONG).show()
                }
            }
        },
        onSecondaryClick = onLoginClick
    ) {
        AuthTextField(lastName, { lastName = it }, "Nom", Icons.Filled.Badge)
        AuthTextField(firstName, { firstName = it }, "Prénom", Icons.Filled.Person)
        AuthTextField(email, { email = it }, "Email", Icons.Filled.Email, KeyboardType.Email)
        AuthPasswordField(password, { password = it }, "Mot de passe")
        AuthPasswordField(confirmation, { confirmation = it }, "Confirmer")
    }
}

@Preview
@Composable
private fun RegisterScreenPreview() {
    RegisterScreen(onBackClick = {}, onRegisterClick = {}, onLoginClick = {})
}