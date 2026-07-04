package com.example.gymbooking.data

class GymRepository(private val dao: GymDao) {

    val classes = dao.getAllClasses()
    val bookings = dao.getAllBookings()

    fun classById(id: Long) = dao.getClassById(id)

    suspend fun book(gymClass: GymClass) {
        dao.incrementBooked(gymClass.id)
        dao.insertBooking(
            Booking(
                classId = gymClass.id,
                className = gymClass.name,
                trainer = gymClass.trainer,
                startTime = gymClass.startTime
            )
        )
    }

    suspend fun cancel(booking: Booking) {
        dao.deleteBooking(booking)
        dao.decrementBooked(booking.classId)
    }
}
