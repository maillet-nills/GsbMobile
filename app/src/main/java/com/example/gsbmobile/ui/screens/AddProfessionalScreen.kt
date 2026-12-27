package com.example.gsbmobile.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gsbmobile.data.AppDatabase
import com.example.gsbmobile.data.models.Professional
import com.example.gsbmobile.ui.theme.Primary
import com.example.gsbmobile.ui.theme.Secondary
import kotlinx.coroutines.launch

private val BorderGray = Color(0xFFE0E0E0)

/**
 * Formulaire d’enregistrement d’un professionnel.
 *
 * @param onBackClick retour à l’écran précédent
 * @param onSaveClick action après l’enregistrement
 */
@Composable
fun AddProfessionalScreen(
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit
) {
    var lastName by rememberSaveable { mutableStateOf("") }
    var firstName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var city by rememberSaveable { mutableStateOf("") }
    var postalCode by rememberSaveable { mutableStateOf("") }
    var profession by rememberSaveable { mutableStateOf("") }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val professionalDao = AppDatabase.getInstance(context).professionalDao()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Secondary)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        IconButton(onClick = onBackClick) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Retour", tint = Primary)
        }
        Text(
            text = "Inscrire un professionnel",
            color = Primary,
            fontSize = 30.sp,
            lineHeight = 36.sp,
            fontWeight = FontWeight.Bold
        )
        FormCard {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FormField(lastName, { lastName = it }, "Nom", "Nom", Modifier.weight(1f))
                FormField(firstName, { firstName = it }, "Prénom", "Prénom", Modifier.weight(1f))
            }
            FormField(email, { email = it }, "Email", "Adresse email", keyboardType = KeyboardType.Email)
            FormField(phone, { phone = it }, "Téléphone", "Numéro de téléphone", keyboardType = KeyboardType.Phone)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FormField(city, { city = it }, "Ville", "Ville", Modifier.weight(1f))
                FormField(postalCode, { postalCode = it }, "Code Postal", "Code postal", Modifier.weight(1f), KeyboardType.Number)
            }
        }
        FormCard {
            FormField(profession, { profession = it }, "Profession", "Profession")
        }
        Button(
            onClick = {
                scope.launch {
                    val exists = professionalDao.findByMail(email)

                    if ( lastName.isNotBlank() && firstName.isNotBlank()
                        && email.isNotBlank() && phone.isNotBlank()
                        && city.isNotBlank() && postalCode.isNotBlank()
                        && profession.isNotBlank() && exists == null ) {

                        professionalDao.insertProfessional(
                            Professional(
                                0,
                                lastName,
                                firstName,
                                email,
                                phone,
                                city,
                                postalCode,
                                profession
                            )
                        )
                        Toast.makeText(context, "Professionnel ajouté avec succès", Toast.LENGTH_LONG).show()
                        onSaveClick()
                    } else if (exists != null){
                        Toast.makeText(context, "Professionnel déjà inscrit", Toast.LENGTH_LONG).show()
                    } else {
                        Toast.makeText(context, "Champs vides ou manquants", Toast.LENGTH_LONG).show()
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Primary, contentColor = Secondary)
        ) {
            Text("Enregistrer")
        }
    }
}

/**
 * Carte encadrant un groupe de champs.
 *
 * @param content contenu de la carte
 */
@Composable
private fun FormCard(content: @Composable ColumnScope.() -> Unit) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        border = BorderStroke(1.dp, BorderGray),
        colors = CardDefaults.outlinedCardColors(containerColor = Secondary)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content
        )
    }
}

/**
 * Champ de formulaire avec libellé.
 *
 * @param value texte saisi
 * @param onValueChange action à chaque modification
 * @param label libellé
 * @param placeholder indication du champ vide
 * @param modifier mise en page
 * @param keyboardType type de clavier
 */
@Composable
private fun FormField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, color = Color.Black, fontSize = 14.sp)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(placeholder, fontSize = 14.sp, maxLines = 1) },
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = formFieldColors()
        )
    }
}

/**
 * @return les couleurs communes aux champs
 */
@Composable
private fun formFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = Color.Black,
    unfocusedTextColor = Color.Black,
    focusedBorderColor = Primary,
    unfocusedBorderColor = BorderGray,
    focusedPlaceholderColor = Color.Gray,
    unfocusedPlaceholderColor = Color.Gray
)

@Preview
@Composable
private fun AddProfessionalScreenPreview() {
    AddProfessionalScreen(onBackClick = {}, onSaveClick = {})
}