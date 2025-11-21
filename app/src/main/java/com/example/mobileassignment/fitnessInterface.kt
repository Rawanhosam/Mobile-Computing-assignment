package com.example.mobileassignment

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface fitnessInterface {
    @Insert
    suspend fun insert(fitness: FitnessDB)

    @Query("SELECT * FROM fit")
    fun getAll(): List<FitnessDB>

    @Query("SELECT * FROM fit WHERE date = :selectedDate")
    fun getByDate(selectedDate: String): List<FitnessDB>

    @Query("SELECT SUM(duration) FROM fit WHERE date = :selectedDate")
    suspend fun getTotalDuration(selectedDate: String): Int?
}