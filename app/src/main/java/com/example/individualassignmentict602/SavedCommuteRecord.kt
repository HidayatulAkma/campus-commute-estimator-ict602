package com.example.individualassignmentict602

data class SavedCommuteRecord(
    val savedAt: String,
    val modeLabel: String,
    val oneWayKm: Double,
    val daysPerWeek: Int,
    val dailyCost: Double,
    val weeklyCost: Double,
    val monthlyCost: Double,
    val tierLabel: String,
    val recommendation: String
)