package com.example.gsbmobile.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gsbmobile.ui.theme.Accent
import com.example.gsbmobile.ui.theme.Secondary

/**
 * Pastille d’un horaire disponible.
 *
 * @param time horaire affiché
 * @param selected indique si l’horaire est choisi
 * @param onClick action au clic
 * @param modifier mise en page
 */
@Composable
fun TimeSlotChip(
    time: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        selected = selected,
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = if (selected) Accent else Secondary,
        contentColor = if (selected) Secondary else Color.Gray,
        border = BorderStroke(1.dp, if (selected) Accent else Color.LightGray)
    ) {
        Text(
            text = time,
            fontSize = 13.sp,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )
    }
}