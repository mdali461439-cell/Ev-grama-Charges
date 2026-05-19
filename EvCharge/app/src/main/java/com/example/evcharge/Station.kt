package com.example.evcharge

data class Station(
    val name: String,
    val distance: String,
    val slots: Int,
    val type: String = "AC", // "Fast DC", "Type 2", "AC"
    val isAvailable: Boolean = true
)
