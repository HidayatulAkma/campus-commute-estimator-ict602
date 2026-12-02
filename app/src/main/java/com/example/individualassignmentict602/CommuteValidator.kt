package com.example.individualassignmentict602

sealed class ValidationResult {
    data class Valid(val input: CommuteInput) : ValidationResult()
    data class Invalid(val distanceError: String?, val daysError: String?) : ValidationResult()
}

object CommuteValidator {
    fun validate(rawDistance: String, rawDays: String, mode: TransportMode): ValidationResult {
        val distance = rawDistance.toDoubleOrNull()
        val days = rawDays.toIntOrNull()

        val distErr = if (distance == null || distance <= 0) "Masukkan jarak yang sah" else null
        val daysErr = if (days == null || days !in 1..7) "Masukkan hari (1-7)" else null

        return if (distErr != null || daysErr != null) {
            ValidationResult.Invalid(distErr, daysErr)
        } else {
            ValidationResult.Valid(CommuteInput(distance!!, days!!, mode))
        }
    }
}