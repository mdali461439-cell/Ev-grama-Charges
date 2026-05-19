package com.example.evcharge

data class Vehicle(val model: String, val plate: String)

object VehicleRepository {
    private val vehicles = mutableListOf(
        Vehicle("Tesla Model 3", "ABC-1234"),
        Vehicle("Hyundai Ioniq 5", "EV-9988")
    )

    fun getAll(): List<Vehicle> = vehicles
    fun add(vehicle: Vehicle) = vehicles.add(vehicle)
}
