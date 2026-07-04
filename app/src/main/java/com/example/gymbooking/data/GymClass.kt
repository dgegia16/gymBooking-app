package com.example.gymbooking.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "classes")
data class GymClass(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val trainer: String,
    val description: String,
    val level: String,
    val startTime: Long,
    val durationMin: Int,
    val capacity: Int,
    val booked: Int = 0
) {
    val spotsLeft: Int get() = capacity - booked
}
