package com.example.gymbooking.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gymbooking.data.GymClass
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatTime(millis: Long): String =
    SimpleDateFormat("EEE, dd MMM HH:mm", Locale.getDefault()).format(Date(millis))

@Composable
fun ClassListScreen(
    classes: List<GymClass>,
    onClassClick: (GymClass) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(classes, key = { it.id }) { gymClass ->
            Card(
                onClick = { onClassClick(gymClass) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(gymClass.name, style = MaterialTheme.typography.titleMedium)
                        Text(gymClass.level, style = MaterialTheme.typography.labelMedium)
                    }
                    Spacer(Modifier.height(4.dp))
                    Text("Trainer: ${gymClass.trainer}", style = MaterialTheme.typography.bodyMedium)
                    Text(
                        "${formatTime(gymClass.startTime)}  •  ${gymClass.durationMin} min",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = if (gymClass.spotsLeft > 0) "${gymClass.spotsLeft} spots left" else "FULL",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (gymClass.spotsLeft > 0) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
