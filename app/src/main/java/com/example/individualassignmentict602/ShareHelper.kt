package com.example.individualassignmentict602

import android.content.Context
import android.content.Intent

object ShareHelper {
    fun buildSummaryFromResult(input: CommuteInput, result: CommuteResult): String {
        return """
            Commute Cost Summary (${input.mode.name})
            Distance: ${input.distanceKm} km (${input.daysPerWeek} days/week)
            Daily Cost: ${CommuteCalculator.formatCurrency(result.dailyCost)}
            Weekly Cost: ${CommuteCalculator.formatCurrency(result.weeklyCost)}
            Monthly Cost: ${CommuteCalculator.formatCurrency(result.monthlyCost)}
            Tier: ${result.tierLabel}
            Tip: ${result.recommendation}
        """.trimIndent()
    }

    fun buildSummaryFromSaved(record: SavedCommuteRecord): String {
        return """
            Saved Commute Cost Summary (${record.modeLabel})
            Saved at: ${record.savedAt}
            Distance: ${record.oneWayKm} km (${record.daysPerWeek} days/week)
            Daily Cost: ${CommuteCalculator.formatCurrency(record.dailyCost)}
            Weekly Cost: ${CommuteCalculator.formatCurrency(record.weeklyCost)}
            Monthly Cost: ${CommuteCalculator.formatCurrency(record.monthlyCost)}
            Tier: ${record.tierLabel}
            Tip: ${record.recommendation}
        """.trimIndent()
    }

    fun shareText(context: Context, text: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(intent, "Share Commute Summary"))
    }
}