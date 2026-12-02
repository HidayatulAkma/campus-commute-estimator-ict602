package com.example.individualassignmentict602

data class CommuteResult(
    val dailyCost: Double,
    val weeklyCost: Double,
    val monthlyCost: Double,
    val tierLabel: String,
    val recommendation: String
)