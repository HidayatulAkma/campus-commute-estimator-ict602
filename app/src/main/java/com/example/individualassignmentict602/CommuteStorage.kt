package com.example.individualassignmentict602

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CommuteStorage(private val context: Context) {
    private val prefs = context.getSharedPreferences("commute_prefs", Context.MODE_PRIVATE)

    fun saveLatest(input: CommuteInput, result: CommuteResult) {
        val timestamp = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date())
        val modeLabel = when (input.mode) {
            TransportMode.MOTORCYCLE -> "Motorcycle"
            TransportMode.TRANSIT -> "Public Transit"
            TransportMode.CAR -> "Car"
        }

        prefs.edit()
            .putBoolean("hasRecord", true)
            .putString("savedAt", timestamp)
            .putString("modeLabel", modeLabel)
            .putFloat("oneWayKm", input.distanceKm.toFloat())
            .putInt("daysPerWeek", input.daysPerWeek)
            .putFloat("dailyCost", result.dailyCost.toFloat())
            .putFloat("weeklyCost", result.weeklyCost.toFloat())
            .putFloat("monthlyCost", result.monthlyCost.toFloat())
            .putString("tierLabel", result.tierLabel)
            .putString("recommendation", result.recommendation)
            .apply()
    }

    fun getLatest(): SavedCommuteRecord? {
        if (!prefs.getBoolean("hasRecord", false)) return null

        return SavedCommuteRecord(
            savedAt = prefs.getString("savedAt", "-") ?: "-",
            modeLabel = prefs.getString("modeLabel", "-") ?: "-",
            oneWayKm = prefs.getFloat("oneWayKm", 0f).toDouble(),
            daysPerWeek = prefs.getInt("daysPerWeek", 0),
            dailyCost = prefs.getFloat("dailyCost", 0f).toDouble(),
            weeklyCost = prefs.getFloat("weeklyCost", 0f).toDouble(),
            monthlyCost = prefs.getFloat("monthlyCost", 0f).toDouble(),
            tierLabel = prefs.getString("tierLabel", "-") ?: "-",
            recommendation = prefs.getString("recommendation", "-") ?: "-"
        )
    }
}