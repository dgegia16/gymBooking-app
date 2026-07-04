package com.example.gymbooking

import android.app.Application
import com.example.gymbooking.data.GymDatabase
import com.example.gymbooking.data.GymRepository

class GymApplication : Application() {
    val database by lazy { GymDatabase.getDatabase(this) }
    val repository by lazy { GymRepository(database.gymDao()) }
}
