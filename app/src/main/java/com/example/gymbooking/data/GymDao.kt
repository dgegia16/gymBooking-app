package com.example.gymbooking.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GymDao {

    @Query("SELECT * FROM classes")
    fun getAllClasses(): Flow<List<GymClass>>

    @Query("SELECT * FROM classes WHERE id = :id")
    fun getClassById(id: Long): Flow<GymClass?>

    @Insert
    suspend fun insertClasses(classes: List<GymClass>)

    @Query("UPDATE classes SET booked = booked + 1 WHERE id = :id")
    suspend fun incrementBooked(id: Long)

    @Query("UPDATE classes SET booked = booked - 1 WHERE id = :id")
    suspend fun decrementBooked(id: Long)

    @Query("SELECT * FROM bookings ORDER BY id DESC")
    fun getAllBookings(): Flow<List<Booking>>

    @Insert
    suspend fun insertBooking(booking: Booking)

    @Delete
    suspend fun deleteBooking(booking: Booking)
}
