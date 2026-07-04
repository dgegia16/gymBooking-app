package com.example.gymbooking.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class Booking(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val classId: Long,
    val className: String,
    val trainer: String,
    val startTime: Long
)
