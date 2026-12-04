package com.example.zd2_v5_trembach.presentation

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.zd2_v5_trembach.R

class ListTripsFragment : Fragment(R.layout.fragment_list_trips) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerTrips)
        val btnBack = view.findViewById<Button>(R.id.btnBackFromList)
        val repo = TripRepository(requireContext())
        val prefs = PrefsHelper(requireContext())

        fun loadData() {
            val currentLogin = prefs.getLogin()
            val trips = repo.getAll(currentLogin)

            recycler.layoutManager = LinearLayoutManager(requireContext())
            recycler.adapter = TripAdapter(trips) { id ->
                repo.delete(id, currentLogin)
                loadData()
            }
        }
        loadData()

        btnBack.setOnClickListener { (activity as? MainActivity)?.goToMain() }
    }
}