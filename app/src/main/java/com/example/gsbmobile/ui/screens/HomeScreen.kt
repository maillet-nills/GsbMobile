package com.example.gsbmobile.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gsbmobile.R
import com.example.gsbmobile.ui.theme.Accent
import com.example.gsbmobile.ui.theme.GsbMobileTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNewAppointmentClick: () -> Unit = {},
    onNewProfessionalClick: () -> Unit = {}
) {
    val primary = MaterialTheme.colorScheme.primary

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
            text = "Tableau de bord",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(primary)
                .padding(20.dp)
        ) {
            Text(
                text = "Vos rendez-vous du jour",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(primary)
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ActionTile(
                iconRes = R.drawable.ic_new_appointment,
                contentDescription = "Nouveau rendez-vous",
                onClick = onNewAppointmentClick
            )
            ActionTile(
                iconRes = R.drawable.ic_new_professional,
                contentDescription = "Nouveau professionnel",
                onClick = onNewProfessionalClick
            )
        }
    }
}

@Composable
private fun RowScope.ActionTile(
    iconRes: Int,
    contentDescription: String,
    onClick: () -> Unit
) {
    val onAccent = MaterialTheme.colorScheme.secondary

    Box(
        modifier = Modifier
            .weight(1f)
            .height(104.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Accent)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(onAccent.copy(alpha = 0.16f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = contentDescription,
                tint = onAccent,
                modifier = Modifier.size(36.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    GsbMobileTheme {
        HomeScreen()
    }
}