package com.example.gsbmobile.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gsbmobile.R
import com.example.gsbmobile.data.AppDatabase
import com.example.gsbmobile.data.models.Appointment
import com.example.gsbmobile.data.models.Professional
import com.example.gsbmobile.data.models.ProfessionalDao
import com.example.gsbmobile.data.models.User
import com.example.gsbmobile.ui.components.CalendarCard
import com.example.gsbmobile.ui.theme.GsbMobileTheme
import com.example.gsbmobile.ui.theme.Primary
import com.example.gsbmobile.ui.theme.Secondary
import java.time.LocalDate

private val weekDays = listOf("LUN", "MAR", "MER", "JEU", "VEN", "SAM", "DIM")

/**
 * Planning des rendez-vous du jour sélectionné.
 *
 * @param appointments rendez-vous enregistrés
 * @param modifier mise en page
 * @param onDeleteClick supprime le rendez-vous désigné
 */
@Composable
fun ScheduleScreen(
    appointments: List<Appointment>,
    modifier: Modifier = Modifier,
    onDeleteClick: (Int) -> Unit
) {
    val primary = MaterialTheme.colorScheme.primary

    var selectedDate by remember { mutableStateOf(LocalDate.now()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "GSB-Mobile",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = primary
        )
        Text(
            text = "Planning",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        CalendarCard(
            selectedDate = selectedDate,
            onDateSelected = { selectedDate = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Vos rendez-vous",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = primary
        )

        Spacer(modifier = Modifier.height(12.dp))


        appointments.filter { it.date.toLocalDate() == selectedDate }.forEach { appointment ->
            AppointmentCard(appointment = appointment, selectedDate = selectedDate, onDeleteClick = { id -> onDeleteClick(id)})
        }
    }
}

/**
 * Carte d’un rendez-vous et de son professionnel.
 *
 * @param appointment rendez-vous affiché
 * @param selectedDate jour sélectionné
 * @param onDeleteClick action de suppression
 */
@Composable
private fun AppointmentCard(
    appointment: Appointment,
    selectedDate: LocalDate,
    onDeleteClick: (Int) -> Unit
) {
    val primary = MaterialTheme.colorScheme.primary
    val context = LocalContext.current
    val professionalDao: ProfessionalDao = AppDatabase.getInstance(context).professionalDao()
    var professional: Professional? by remember { mutableStateOf<Professional?>(null) }

    LaunchedEffect(Unit) {
        professional = professionalDao.findById(appointment.professionalId)
    }

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(containerColor = Secondary),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 6.dp)
    ) {
        Surface(
            color = Secondary,
            shape = CardDefaults.elevatedShape,
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Icon(Icons.Filled.Person, null, tint = Primary, modifier = Modifier.size(40.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text("${professional?.lastName?.uppercase()} ${professional?.firstName}", color = Color.Black, fontWeight = FontWeight.Bold)
                    Text(professional?.profession?: "Profession", color = Color.Gray, fontSize = 13.sp)
                    Text(professional?.email?: "Mail", color = Color.DarkGray, fontSize = 12.sp)
                    Text(professional?.phone?: "Téléphone", color = Color.DarkGray, fontSize = 12.sp)
                    Text("${appointment.date.hour}:${appointment.date.minute}")
                }
                IconButton(onClick = { onDeleteClick(appointment.id) }) {
                    Icon(Icons.Filled.Delete, "Supprimer", tint = Primary)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ScheduleScreenPreview() {
    GsbMobileTheme {
        ScheduleScreen(appointments = emptyList(), onDeleteClick = {})
    }
}