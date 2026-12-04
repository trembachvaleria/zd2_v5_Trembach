package com.example.zd2_v5_trembach.presentation

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Trip(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val country: String,
    val capital: String,
    val currency: String,
    val date: String,
    val userLogin: String
)