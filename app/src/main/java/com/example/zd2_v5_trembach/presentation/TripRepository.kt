package com.example.zd2_v5_trembach.presentation

import android.content.Context
import androidx.room.Room

class TripRepository(context: Context) {
    private val db = Room.databaseBuilder(context, AppDatabase::class.java, "trips.db")
        .allowMainThreadQueries()
        .fallbackToDestructiveMigration()
        .build()
    private val dao = db.tripDao()

    fun getAll(login: String) = dao.getAll(login)
    fun insert(trip: Trip) = dao.insert(trip)
    fun delete(id: Int, login: String) = dao.deleteById(id, login)
}