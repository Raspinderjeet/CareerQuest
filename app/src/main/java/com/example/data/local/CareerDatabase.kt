package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        BookmarkedCareerEntity::class,
        MilestoneProgressEntity::class,
        CareerNoteEntity::class,
        QuizSnapshotEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class CareerDatabase : RoomDatabase() {
    abstract fun careerDao(): CareerDao

    companion object {
        @Volatile
        private var INSTANCE: CareerDatabase? = null

        fun getInstance(context: Context): CareerDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    CareerDatabase::class.java,
                    "careerpath_local.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
