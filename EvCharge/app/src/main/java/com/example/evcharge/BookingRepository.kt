package com.example.evcharge

data class Booking(
    val id: String,
    val stationName: String,
    val vehicleNumber: String,
    val date: String,
    val time: String,
    val amount: String
)

object BookingRepository {
    private val bookings = mutableListOf<Booking>()

    fun addBooking(booking: Booking) {
        bookings.add(booking)
    }

    fun getAllBookings(): List<Booking> {
        return bookings
    }
}
