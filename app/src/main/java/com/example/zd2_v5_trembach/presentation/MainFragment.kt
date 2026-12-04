package com.example.zd2_v5_trembach.presentation

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.zd2_v5_trembach.R

class MainFragment : Fragment(R.layout.fragment_main) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<Button>(R.id.btnAddTrip).setOnClickListener {
            (activity as? MainActivity)?.goToAddTrip()
        }
        view.findViewById<Button>(R.id.btnMyTrips).setOnClickListener {
            (activity as? MainActivity)?.goToList()
        }
    }
}