package com.example.individualassignmentict602

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class SavedResultFragment : Fragment(R.layout.fragment_saved_result) {

    private lateinit var storage: CommuteStorage
    private var currentRecord: SavedCommuteRecord? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        storage = CommuteStorage(requireContext())

        val btnShareSaved = view.findViewById<Button>(R.id.btnShareSaved)
        btnShareSaved.setOnClickListener {
            currentRecord?.let { record ->
                ShareHelper.shareText(
                    requireContext(),
                    ShareHelper.buildSummaryFromSaved(record)
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        val rootView = view ?: return

        val tvSavedTimestamp = rootView.findViewById<TextView>(R.id.tvSavedTimestamp)
        val tvSavedMode = rootView.findViewById<TextView>(R.id.tvSavedMode)
        val tvSavedDistanceDays = rootView.findViewById<TextView>(R.id.tvSavedDistanceDays)
        val tvSavedWeekly = rootView.findViewById<TextView>(R.id.tvSavedWeekly)
        val tvSavedMonthly = rootView.findViewById<TextView>(R.id.tvSavedMonthly)
        val tvSavedDaily = rootView.findViewById<TextView>(R.id.tvSavedDaily)
        val tvSavedTier = rootView.findViewById<TextView>(R.id.tvSavedTier)
        val tvSavedTip = rootView.findViewById<TextView>(R.id.tvSavedTip)
        val btnShareSaved = rootView.findViewById<Button>(R.id.btnShareSaved)

        val record = storage.getLatest()
        currentRecord = record

        if (record == null) {
            tvSavedTimestamp.text = "No saved record yet"
            tvSavedMode.text = "-"
            tvSavedDistanceDays.text = "No saved commute estimate yet."
            tvSavedWeekly.text = "RM0.00"
            tvSavedMonthly.text = "RM0.00"
            tvSavedDaily.text = "RM0.00"
            tvSavedTier.text = "Unsaved"
            tvSavedTip.text = "Budget tip  Calculate and save an estimate on the Calculator tab first."
            btnShareSaved.isEnabled = false
        } else {
            tvSavedTimestamp.text = "Last saved: ${record.savedAt}"
            tvSavedMode.text = record.modeLabel
            tvSavedDistanceDays.text = "${record.oneWayKm} km  •  ${record.daysPerWeek} days/week"
            tvSavedWeekly.text = CommuteCalculator.formatCurrency(record.weeklyCost)
            tvSavedMonthly.text = CommuteCalculator.formatCurrency(record.monthlyCost)
            tvSavedDaily.text = CommuteCalculator.formatCurrency(record.dailyCost)
            tvSavedTier.text = record.tierLabel
            tvSavedTip.text = "Budget tip  ${record.recommendation}"
            btnShareSaved.isEnabled = true
        }
    }
}
