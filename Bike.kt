package com.example.bikeresellerapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bikes")
data class Bike(
    @PrimaryKey val bikeNumber: String,
    val model: String,
    val year: Int,
    val price: Double,
    val description: String
)
