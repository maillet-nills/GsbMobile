package com.example.gsbmobile.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gsbmobile.ui.components.CalendarCard
import com.example.gsbmobile.ui.components.TimeSlotChip
import com.example.gsbmobile.ui.theme.Primary
import com.example.gsbmobile.ui.theme.Secondary
import java.time.LocalDate

/**
 * Choix de la date et de l’heure d’un rendez-vous.
 *
 * @param onBackClick retour à l’écran précédent
 * @param onConfirmClick validation avec la date et l’heure
 * @param timeSlots horaires proposés
 */
@Composable
fun ChooseDateTimeScreen(
    onBackClick: () -> Unit,
    onConfirmClick: (date: LocalDate, time: String) -> Unit,
    timeSlots: List<String> = listOf("9:00", "9:30", "10:00", "10:30", "11:00", "11:30", "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00", "16:30")
) {
    var dateText by rememberSaveable { mutableStateOf<String?>(null) }
    var selectedTime by rememberSaveable { mutableStateOf<String?>(null) }
    val selectedDate = dateText?.let(LocalDate::parse)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Secondary)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            IconButton(onClick = onBackClick) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Retour", tint = Primary)
            }
            Text(
                text = "Choisir une date",
                color = Primary,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
            CalendarCard(
                selectedDate = selectedDate,
                onDateSelected = { dateText = it.toString() }
            )
            Text("Horaires disponibles", color = Primary, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(timeSlots) { time ->
                    TimeSlotChip(
                        time = time,
                        selected = time == selectedTime,
                        onClick = { selectedTime = time }
                    )
                }
            }
        }
        Button(
            onClick = {
                if (selectedDate != null) {
                    selectedTime?.let { onConfirmClick(selectedDate, it) }
                }
            },
            enabled = selectedDate != null && selectedTime != null,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Primary, contentColor = Secondary)
        ) {
            Text("Prendre rendez-vous")
        }
    }
}

@Preview
@Composable
private fun ChooseDateTimeScreenPreview() {
    ChooseDateTimeScreen(onBackClick = {}, onConfirmClick = { _, _ -> })
}