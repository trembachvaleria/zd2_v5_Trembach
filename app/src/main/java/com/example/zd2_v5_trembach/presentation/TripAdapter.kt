package com.example.zd2_v5_trembach.presentation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.zd2_v5_trembach.R

class TripAdapter(
    private val trips: List<Trip>,
    private val onDelete: (Int) -> Unit
) : RecyclerView.Adapter<TripAdapter.TripViewHolder>() {

    class TripViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvCountry: TextView = view.findViewById(R.id.tvTripCountry)
        val tvCity: TextView = view.findViewById(R.id.tvTripCity)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TripViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_trip, parent, false)
        return TripViewHolder(view)
    }

    override fun onBindViewHolder(holder: TripViewHolder, position: Int) {
        val trip = trips[position]
        holder.tvCountry.text = "${trip.country} (${trip.date})"
        holder.tvCity.text = "Город/Столица: ${trip.capital}, Валюта: ${trip.currency}"
        holder.btnDelete.setOnClickListener { onDelete(trip.id) }
    }

    override fun getItemCount() = trips.size
}