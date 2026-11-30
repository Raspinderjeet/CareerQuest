package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CareerDao {
    @Query("SELECT * FROM bookmarked_careers ORDER BY savedAt DESC")
    fun observeBookmarks(): Flow<List<BookmarkedCareerEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkedCareerEntity)

    @Query("DELETE FROM bookmarked_careers WHERE careerId = :careerId")
    suspend fun deleteBookmark(careerId: String)

    @Query("SELECT * FROM milestone_progress")
    fun observeAllMilestones(): Flow<List<MilestoneProgressEntity>>

    @Query("SELECT * FROM milestone_progress WHERE careerId = :careerId")
    fun observeMilestonesForCareer(careerId: String): Flow<List<MilestoneProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMilestone(milestone: MilestoneProgressEntity)

    @Query("SELECT * FROM career_notes")
    fun observeAllNotes(): Flow<List<CareerNoteEntity>>

    @Query("SELECT * FROM career_notes WHERE careerId = :careerId")
    fun observeNoteForCareer(careerId: String): Flow<CareerNoteEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertNote(note: CareerNoteEntity)

    @Query("DELETE FROM career_notes WHERE careerId = :careerId")
    suspend fun deleteNote(careerId: String)

    @Query("SELECT * FROM quiz_snapshot WHERE id = 1")
    fun observeLatestQuizSnapshot(): Flow<QuizSnapshotEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveQuizSnapshot(snapshot: QuizSnapshotEntity)

    @Query("DELETE FROM quiz_snapshot")
    suspend fun clearQuizSnapshot()
}
