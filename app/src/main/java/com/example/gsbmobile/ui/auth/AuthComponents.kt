package com.example.gsbmobile.ui.auth

import com.example.gsbmobile.ui.theme.Primary
import com.example.gsbmobile.ui.theme.Secondary
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Structure commune aux écrans de connexion et d’inscription.
 *
 * @param title titre de l’écran
 * @param primaryText texte du bouton principal
 * @param secondaryText texte du bouton secondaire
 * @param onBackClick retour à l’écran précédent
 * @param onPrimaryClick action du bouton principal
 * @param onSecondaryClick action du bouton secondaire
 * @param fields champs du formulaire
 */
@Composable
fun AuthLayout(
    title: String,
    primaryText: String,
    secondaryText: String,
    onBackClick: () -> Unit,
    onPrimaryClick: () -> Unit,
    onSecondaryClick: () -> Unit,
    fields: @Composable ColumnScope.() -> Unit
) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(Primary)
            .safeDrawingPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .heightIn(min = maxHeight)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                IconButton(onClick = onBackClick) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Retour", tint = Secondary)
                }
                Spacer(Modifier.height(64.dp))
                Text(
                    text = title,
                    color = Secondary,
                    fontSize = 36.sp,
                    lineHeight = 42.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(48.dp))
                Column(
                    modifier = Modifier.padding(horizontal = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    content = fields
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Button(
                    onClick = onPrimaryClick,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Secondary,
                        contentColor = Primary
                    )
                ) {
                    Text(primaryText)
                }
                Text("ou", color = Secondary)
                OutlinedButton(
                    onClick = onSecondaryClick,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Secondary),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Secondary)
                ) {
                    Text(secondaryText)
                }
            }
        }
    }
}

/**
 * Champ de saisie des formulaires d’authentification.
 *
 * @param value texte saisi
 * @param onValueChange action à chaque modification
 * @param label libellé du champ
 * @param icon icône à gauche
 * @param keyboardType type de clavier
 * @param visualTransformation transformation d’affichage
 * @param trailingIcon élément facultatif à droite
 */
@Composable
fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    trailingIcon: (@Composable () -> Unit)? = null
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(label) },
        leadingIcon = { Icon(icon, null) },
        trailingIcon = trailingIcon,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        visualTransformation = visualTransformation,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedTextColor = Secondary,
            unfocusedTextColor = Secondary,
            cursorColor = Secondary,
            focusedIndicatorColor = Secondary,
            unfocusedIndicatorColor = Secondary,
            focusedLeadingIconColor = Secondary,
            unfocusedLeadingIconColor = Secondary,
            focusedTrailingIconColor = Secondary,
            unfocusedTrailingIconColor = Secondary,
            focusedPlaceholderColor = Secondary,
            unfocusedPlaceholderColor = Secondary
        )
    )
}

/**
 * Champ de mot de passe avec affichage ou masquage.
 *
 * @param value mot de passe saisi
 * @param onValueChange action à chaque modification
 * @param label libellé du champ
 */
@Composable
fun AuthPasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String
) {
    var visible by remember { mutableStateOf(false) }

    AuthTextField(
        value = value,
        onValueChange = onValueChange,
        label = label,
        icon = Icons.Filled.Lock,
        keyboardType = KeyboardType.Password,
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            IconButton(onClick = { visible = !visible }) {
                Icon(
                    imageVector = if (visible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                    contentDescription = if (visible) "Masquer le mot de passe" else "Afficher le mot de passe"
                )
            }
        }
    )
}