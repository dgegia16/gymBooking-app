package com.example.gymbooking.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gymbooking.GymApplication
import com.example.gymbooking.data.Booking
import kotlinx.coroutines.launch

class BookingsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as GymApplication).repository

    val bookings = repository.bookings

    fun cancel(booking: Booking) {
        viewModelScope.launch {
            repository.cancel(booking)
        }
    }
}
