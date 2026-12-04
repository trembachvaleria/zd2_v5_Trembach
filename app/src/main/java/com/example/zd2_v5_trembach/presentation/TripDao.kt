package com.example.zd2_v5_trembach.presentation

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TripDao {
    @Query("SELECT * FROM Trip WHERE userLogin = :login")
    fun getAll(login: String): List<Trip>

    @Insert
    fun insert(trip: Trip)

    @Query("DELETE FROM Trip WHERE id = :id AND userLogin = :login")
    fun deleteById(id: Int, login: String)
}