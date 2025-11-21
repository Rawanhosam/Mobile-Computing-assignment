package com.example.mobileassignment

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [FitnessDB::class], version = 1)
abstract class  fitnessDBAbs: RoomDatabase() {
    abstract fun fitnessInterface(): fitnessInterface
    companion object {
        @Volatile
        private var INSTANCE: fitnessDBAbs? = null

        fun getInstance(context: Context): fitnessDBAbs
        {
            if (INSTANCE==null){
                synchronized(fitnessDBAbs::class){
                    val instance = Room.databaseBuilder(
                        context.applicationContext,
                        fitnessDBAbs::class.java,
                        "fitness_db"
                    ).build()
                }
            }
            return INSTANCE !!



        }
    }
}
