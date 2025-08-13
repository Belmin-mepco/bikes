package com.example.bikeresellerapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Bike::class], version = 2, exportSchema = false) // version bumped to 2
abstract class AppDatabase : RoomDatabase() {
    abstract fun bikeDao(): BikeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "bike_db"
                )
                    .fallbackToDestructiveMigration()  // wipes and recreates DB when schema changes
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
