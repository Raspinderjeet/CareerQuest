package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarked_careers")
data class BookmarkedCareerEntity(
    @PrimaryKey val careerId: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "milestone_progress")
data class MilestoneProgressEntity(
    @PrimaryKey val id: String, // "${careerId}_${stepNumber}"
    val careerId: String,
    val stepNumber: Int,
    val isCompleted: Boolean,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "career_notes")
data class CareerNoteEntity(
    @PrimaryKey val careerId: String,
    val noteText: String,
    val targetGoal: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_snapshot")
data class QuizSnapshotEntity(
    @PrimaryKey val id: Int = 1,
    val topCareerId: String,
    val topMatchPercent: Int,
    val analytical: Float,
    val creative: Float,
    val socialImpact: Float,
    val technical: Float,
    val leadership: Float,
    val completedAt: Long = System.currentTimeMillis()
)
