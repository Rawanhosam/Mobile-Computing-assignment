package com.example.mobileassignment

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fit")
data class FitnessDB(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val activityName: String,
    val duration: Int,
    val date: String
)
