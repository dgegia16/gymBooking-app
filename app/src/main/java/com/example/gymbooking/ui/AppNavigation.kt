package com.example.gymbooking.ui

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.gymbooking.ui.screens.BookingsScreen
import com.example.gymbooking.ui.screens.ClassDetailScreen
import com.example.gymbooking.ui.screens.ClassListScreen
import com.example.gymbooking.ui.viewmodel.BookingsViewModel
import com.example.gymbooking.ui.viewmodel.ClassesViewModel
import com.example.gymbooking.ui.viewmodel.SortMode

object Routes {
    const val CLASSES = "classes"
    const val BOOKINGS = "bookings"
    const val DETAIL = "detail/{classId}"
    fun detail(id: Long) = "detail/$id"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GymApp() {
    val navController = rememberNavController()
    val context = LocalContext.current

    val classesViewModel: ClassesViewModel = viewModel()
    val bookingsViewModel: BookingsViewModel = viewModel()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    var menuExpanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when (currentRoute) {
                            Routes.BOOKINGS -> "My Bookings"
                            Routes.DETAIL -> "Class Details"
                            else -> "Gym Booking"
                        }
                    )
                },
                navigationIcon = {
                    if (currentRoute == Routes.DETAIL) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { menuExpanded = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Menu")
                    }
                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Sort by time") },
                            onClick = {
                                classesViewModel.setSortMode(SortMode.BY_TIME)
                                menuExpanded = false
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Sort by name") },
                            onClick = {
                                classesViewModel.setSortMode(SortMode.BY_NAME)
                                menuExpanded = false
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Sort by free spots") },
                            onClick = {
                                classesViewModel.setSortMode(SortMode.BY_FREE_SPOTS)
                                menuExpanded = false
                            }
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentRoute == Routes.CLASSES,
                    onClick = {
                        navController.navigate(Routes.CLASSES) {
                            popUpTo(Routes.CLASSES) { inclusive = true }
                        }
                    },
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
                    label = { Text("Classes") }
                )
                NavigationBarItem(
                    selected = currentRoute == Routes.BOOKINGS,
                    onClick = {
                        navController.navigate(Routes.BOOKINGS) {
                            popUpTo(Routes.CLASSES)
                            launchSingleTop = true
                        }
                    },
                    icon = { Icon(Icons.Default.EventAvailable, contentDescription = null) },
                    label = { Text("My Bookings") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.CLASSES,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.CLASSES) {
                val classes by classesViewModel.classes.collectAsState(initial = emptyList())
                val sortMode by classesViewModel.sortMode.collectAsState()
                val sortedClasses = when (sortMode) {
                    SortMode.BY_TIME -> classes.sortedBy { it.startTime }
                    SortMode.BY_NAME -> classes.sortedBy { it.name.lowercase() }
                    SortMode.BY_FREE_SPOTS -> classes.sortedByDescending { it.spotsLeft }
                }
                ClassListScreen(
                    classes = sortedClasses,
                    onClassClick = { navController.navigate(Routes.detail(it.id)) }
                )
            }
            composable(Routes.BOOKINGS) {
                val bookings by bookingsViewModel.bookings.collectAsState(initial = emptyList())
                BookingsScreen(
                    bookings = bookings,
                    onCancel = { booking ->
                        bookingsViewModel.cancel(booking)
                        Toast.makeText(context, "Booking cancelled", Toast.LENGTH_SHORT).show()
                    }
                )
            }
            composable(Routes.DETAIL) { entry ->
                val classId = entry.arguments?.getString("classId")?.toLongOrNull() ?: return@composable
                ClassDetailScreen(
                    classId = classId,
                    viewModel = classesViewModel,
                    onBooked = { success ->
                        if (success) {
                            Toast.makeText(context, "Booked! Reminder scheduled", Toast.LENGTH_SHORT).show()
                            navController.navigate(Routes.BOOKINGS) {
                                popUpTo(Routes.CLASSES)
                            }
                        } else {
                            Toast.makeText(context, "This class is full", Toast.LENGTH_SHORT).show()
                        }
                    }
                )
            }
        }
    }
}
