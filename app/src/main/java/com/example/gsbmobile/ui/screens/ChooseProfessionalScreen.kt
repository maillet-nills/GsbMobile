package com.example.gsbmobile.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gsbmobile.data.models.Professional
import com.example.gsbmobile.ui.theme.Primary
import com.example.gsbmobile.ui.theme.Secondary

/**
 * Liste des professionnels avec recherche et sélection.
 *
 * @param professionals professionnels affichés
 * @param onBackClick retour à l’écran précédent
 * @param onFilterChange reçoit la ville et le code postal
 * @param onDeleteClick supprime le professionnel désigné
 * @param onConfirmClick valide le professionnel choisi
 */
@Composable
fun ChooseProfessionalScreen(
    professionals: List<Professional>,
    onBackClick: () -> Unit,
    onFilterChange: (String, String) -> Unit,
    onDeleteClick: (Int) -> Unit,
    onConfirmClick: (Int) -> Unit
) {
    var city by rememberSaveable { mutableStateOf("") }
    var postalCode by rememberSaveable { mutableStateOf("") }
    var selectedId by rememberSaveable { mutableStateOf<Int?>(null) }

    LaunchedEffect(city, postalCode) {
        onFilterChange(city.trim(), postalCode.trim())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Secondary)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        IconButton(onClick = onBackClick) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Retour", tint = Primary)
        }
        Text(
            text = "Trouver un professionnel",
            color = Primary,
            fontSize = 30.sp,
            lineHeight = 36.sp,
            fontWeight = FontWeight.Bold
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(
                value = city,
                onValueChange = { city = it },
                label = { Text("Ville") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = postalCode,
                onValueChange = { postalCode = it },
                label = { Text("Code Postal") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
        }
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(4.dp)
        ) {
            items(professionals, key = { it.id }) { professional ->
                ProfessionalCard(
                    professional = professional,
                    selected = professional.id == selectedId,
                    onClick = { selectedId = professional.id },
                    onDeleteClick = { onDeleteClick(professional.id) }
                )
            }
        }
        Button(
            onClick = { selectedId?.let(onConfirmClick) },
            enabled = selectedId != null,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Primary, contentColor = Secondary)
        ) {
            Text("Valider")
        }
    }
}

/**
 * Carte d’un professionnel.
 *
 * @param professional professionnel affiché
 * @param selected indique s’il est choisi
 * @param onClick action de sélection
 * @param onDeleteClick action de suppression
 */
@Composable
private fun ProfessionalCard(
    professional: Professional,
    selected: Boolean,
    onClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    ElevatedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(containerColor = Secondary),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 6.dp)
    ) {
        Surface(
            color = Secondary,
            shape = CardDefaults.elevatedShape,
            border = if (selected) BorderStroke(2.dp, Primary) else null
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Icon(Icons.Filled.Person, null, tint = Primary, modifier = Modifier.size(40.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("${professional.lastName.uppercase()} ${professional.firstName}", color = Color.Black, fontWeight = FontWeight.Bold)
                    Text(professional.profession, color = Color.Gray, fontSize = 13.sp)
                    Text(professional.email, color = Color.DarkGray, fontSize = 12.sp)
                    Text(professional.phone, color = Color.DarkGray, fontSize = 12.sp)
                }
                IconButton(onClick = onDeleteClick) {
                    Icon(Icons.Filled.Delete, "Supprimer", tint = Primary)
                }
            }
        }
    }
}

@Preview
@Composable
private fun ChooseProfessionalScreenPreview() {
    ChooseProfessionalScreen(
        professionals = listOf(
            Professional(1, "Nom", "Prénom", "mail@exemple.fr", "0600000000", "Ville", "33000", "Profession"),
            Professional(2, "Nom", "Prénom", "mail@exemple.fr", "0600000000", "Ville", "33000", "Profession")
        ),
        onBackClick = {},
        onFilterChange = { _, _ -> },
        onDeleteClick = {},
        onConfirmClick = {}
    )
}