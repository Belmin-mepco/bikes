package com.example.bikeresellerapp.data

import androidx.room.*

@Dao
interface BikeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBike(bike: Bike)

    @Query("SELECT * FROM bikes WHERE bikeNumber = :number LIMIT 1")
    suspend fun getBikeByNumber(number: String): Bike?

    @Query("SELECT * FROM bikes")
    suspend fun getAllBikes(): List<Bike>

    @Delete
    suspend fun delete(bike: Bike)

    @Query("SELECT * FROM bikes WHERE bikeNumber LIKE :query || '%'")
    suspend fun searchBikesByPartialNumber(query: String): List<Bike>

}
