package com.example.individualassignmentict602

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class MainFragment : Fragment(R.layout.fragment_main) {

    private lateinit var storage: CommuteStorage
    private var latestInput: CommuteInput? = null
    private var latestResult: CommuteResult? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        storage = CommuteStorage(requireContext())

        val etDistance = view.findViewById<EditText>(R.id.etOneWayKm)
        val etDays = view.findViewById<EditText>(R.id.etDaysPerWeek)
        val rgMode = view.findViewById<RadioGroup>(R.id.rgTransportMode)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)
        val btnShare = view.findViewById<Button>(R.id.btnShare)

        val tvWeeklyCost = view.findViewById<TextView>(R.id.tvWeeklyCost)
        val tvMonthlyCost = view.findViewById<TextView>(R.id.tvMonthlyCost)
        val tvDailyCost = view.findViewById<TextView>(R.id.tvDailyCost)
        val tvTierBadge = view.findViewById<TextView>(R.id.tvTierBadge)
        val tvBudgetTip = view.findViewById<TextView>(R.id.tvBudgetTip)

        btnCalculate.setOnClickListener {
            etDistance.error = null
            etDays.error = null

            val selectedMode = when (rgMode.checkedRadioButtonId) {
                R.id.rbMotorcycle -> TransportMode.MOTORCYCLE
                R.id.rbTransit -> TransportMode.TRANSIT
                else -> TransportMode.CAR
            }

            when (val validation = CommuteValidator.validate(
                rawDistance = etDistance.text.toString(),
                rawDays = etDays.text.toString(),
                mode = selectedMode
            )) {
                is ValidationResult.Invalid -> {
                    etDistance.error = validation.distanceError
                    etDays.error = validation.daysError
                    latestInput = null
                    latestResult = null
                    btnShare.isEnabled = false
                }

                is ValidationResult.Valid -> {
                    val result = CommuteCalculator.calculate(validation.input)
                    latestInput = validation.input
                    latestResult = result
                    storage.saveLatest(validation.input, result)

                    tvWeeklyCost.text = CommuteCalculator.formatCurrency(result.weeklyCost)
                    tvMonthlyCost.text = CommuteCalculator.formatCurrency(result.monthlyCost)
                    tvDailyCost.text = CommuteCalculator.formatCurrency(result.dailyCost)
                    tvTierBadge.text = result.tierLabel
                    tvBudgetTip.text = "Budget tip: ${result.recommendation}"
                    btnShare.isEnabled = true
                }
            }
        }

        btnShare.setOnClickListener {
            val input = latestInput ?: return@setOnClickListener
            val result = latestResult ?: return@setOnClickListener
            ShareHelper.shareText(
                requireContext(),
                ShareHelper.buildSummaryFromResult(input, result)
            )
        }
    }
}