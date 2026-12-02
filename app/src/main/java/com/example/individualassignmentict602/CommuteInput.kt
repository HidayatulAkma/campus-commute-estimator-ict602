package com.example.individualassignmentict602

enum class TransportMode {
    MOTORCYCLE, TRANSIT, CAR
}

data class CommuteInput(
    val distanceKm: Double,
    val daysPerWeek: Int,
    val mode: TransportMode
)