package com.example.individualassignmentict602

import java.util.Locale

object CommuteCalculator {
    fun calculate(input: CommuteInput): CommuteResult {
        val ratePerKm = when (input.mode) {
            TransportMode.MOTORCYCLE -> 0.15
            TransportMode.TRANSIT -> 0.25
            TransportMode.CAR -> 0.50
        }
        val daily = input.distanceKm * 2 * ratePerKm
        val weekly = daily * input.daysPerWeek
        val monthly = weekly * 4

        val (tier, tip) = when {
            monthly < 100 -> "Low Cost" to "Great job! Your commute cost is very economical."
            monthly < 300 -> "Moderate Cost" to "Consider carpooling or transit once a week to save more."
            else -> "High Cost" to "Switching to public transit or motorcycle could cut costs significantly."
        }
        return CommuteResult(daily, weekly, monthly, tier, tip)
    }

    fun formatCurrency(amount: Double): String {
        return String.format(Locale.getDefault(), "RM %.2f", amount)
    }
}