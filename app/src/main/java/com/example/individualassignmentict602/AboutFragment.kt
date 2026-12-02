package com.example.individualassignmentict602

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class AboutFragment : Fragment(R.layout.fragment_about) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvStudentName = view.findViewById<TextView>(R.id.tvStudentName)
        val tvStudentNumber = view.findViewById<TextView>(R.id.tvStudentNumber)
        val tvGroupCode = view.findViewById<TextView>(R.id.tvGroupCode)
        val tvProgrammeCode = view.findViewById<TextView>(R.id.tvProgrammeCode)
        val tvGithubLink = view.findViewById<TextView>(R.id.tvGithubLink)
        val tvCopyright = view.findViewById<TextView>(R.id.tvCopyright)

        val githubUrl = "https://github.com/YOUR_USERNAME/CampusCommuteEstimator"

        tvStudentName.text = "Hidayatul Akma"
        tvStudentNumber.text = "2025219554"
        tvGroupCode.text = "CS2703B1 / Group"
        tvProgrammeCode.text = "CS270"
        tvGithubLink.text = githubUrl
        tvCopyright.text = "Copyright © 2026. All rights reserved."

        tvGithubLink.setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(githubUrl)))
        }
    }
}