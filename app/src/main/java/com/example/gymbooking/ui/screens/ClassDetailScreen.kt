package com.example.gymbooking.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gymbooking.ui.viewmodel.ClassesViewModel

@Composable
fun ClassDetailScreen(
    classId: Long,
    viewModel: ClassesViewModel,
    onBooked: (Boolean) -> Unit
) {
    val gymClass by viewModel.classById(classId).collectAsState(initial = null)
    val current = gymClass ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(current.name, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(4.dp))
        Text(
            "${current.level}  •  ${current.durationMin} min",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(16.dp))
        Text("Trainer: ${current.trainer}", style = MaterialTheme.typography.bodyLarge)
        Text("Time: ${formatTime(current.startTime)}", style = MaterialTheme.typography.bodyLarge)
        Text("Booked: ${current.booked}/${current.capacity}", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(16.dp))
        Text(current.description, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = { viewModel.book(current) { success -> onBooked(success) } },
            enabled = current.spotsLeft > 0,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (current.spotsLeft > 0) "Book this class" else "Class is full")
        }
    }
}
