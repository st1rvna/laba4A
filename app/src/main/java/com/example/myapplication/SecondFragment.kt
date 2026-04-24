package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class SecondFragment : Fragment(R.layout.fragment_second) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvResult = view.findViewById<TextView>(R.id.tvResult)
        val btnBack = view.findViewById<Button>(R.id.btnBack)

        val receivedText = arguments?.getString("user_key")
        tvResult.text = receivedText

        btnBack.setOnClickListener {

            parentFragmentManager.popBackStack()
        }
    }
}