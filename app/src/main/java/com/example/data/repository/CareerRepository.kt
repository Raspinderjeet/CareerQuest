package com.example.data.repository

import com.example.data.CareerCatalog
import com.example.data.local.BookmarkedCareerEntity
import com.example.data.local.CareerDao
import com.example.data.local.CareerNoteEntity
import com.example.data.local.MilestoneProgressEntity
import com.example.data.local.QuizSnapshotEntity
import com.example.model.Career
import com.example.model.CareerMatchResult
import com.example.model.QuizQuestion
import com.example.model.SkillAxis
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.math.abs
import kotlin.math.roundToInt

class CareerRepository(private val dao: CareerDao) {

    fun getAllCareers(): List<Career> = CareerCatalog.careers

    fun getCareerById(id: String): Career? = CareerCatalog.getCareerById(id)

    fun getQuizQuestions(): List<QuizQuestion> = CareerCatalog.quizQuestions

    val bookmarkedIds: Flow<Set<String>> = dao.observeBookmarks()
        .map { list -> list.map { it.careerId }.toSet() }

    val completedMilestonesByCareer: Flow<Map<String, Set<Int>>> = dao.observeAllMilestones()
        .map { list ->
            list.filter { it.isCompleted }
                .groupBy { it.careerId }
                .mapValues { entry -> entry.value.map { it.stepNumber }.toSet() }
        }

    val allNotes: Flow<Map<String, CareerNoteEntity>> = dao.observeAllNotes()
        .map { list -> list.associateBy { it.careerId } }

    val latestQuizSnapshot: Flow<QuizSnapshotEntity?> = dao.observeLatestQuizSnapshot()

    suspend fun toggleBookmark(careerId: String, currentlyBookmarked: Boolean) {
        if (currentlyBookmarked) {
            dao.deleteBookmark(careerId)
        } else {
            dao.insertBookmark(BookmarkedCareerEntity(careerId = careerId))
        }
    }

    suspend fun setMilestoneCompleted(careerId: String, stepNumber: Int, completed: Boolean) {
        dao.upsertMilestone(
            MilestoneProgressEntity(
                id = "${careerId}_${stepNumber}",
                careerId = careerId,
                stepNumber = stepNumber,
                isCompleted = completed
            )
        )
    }

    suspend fun saveCareerNote(careerId: String, noteText: String, targetGoal: String) {
        if (noteText.isBlank() && targetGoal.isBlank()) {
            dao.deleteNote(careerId)
        } else {
            dao.upsertNote(
                CareerNoteEntity(
                    careerId = careerId,
                    noteText = noteText.trim(),
                    targetGoal = targetGoal.trim()
                )
            )
        }
    }

    suspend fun saveQuizResult(
        axisScores: Map<SkillAxis, Float>,
        topMatch: CareerMatchResult
    ) {
        dao.saveQuizSnapshot(
            QuizSnapshotEntity(
                id = 1,
                topCareerId = topMatch.career.id,
                topMatchPercent = topMatch.matchPercent,
                analytical = axisScores[SkillAxis.ANALYTICAL] ?: 0.5f,
                creative = axisScores[SkillAxis.CREATIVE] ?: 0.5f,
                socialImpact = axisScores[SkillAxis.SOCIAL_IMPACT] ?: 0.5f,
                technical = axisScores[SkillAxis.TECHNICAL] ?: 0.5f,
                leadership = axisScores[SkillAxis.LEADERSHIP] ?: 0.5f
            )
        )
    }

    suspend fun clearQuizResult() {
        dao.clearQuizSnapshot()
    }

    fun computeQuizMatches(selectedOptionIds: Map<String, String>): Pair<Map<SkillAxis, Float>, List<CareerMatchResult>> {
        val rawScores = SkillAxis.entries.associateWith { 0f }.toMutableMap()
        CareerCatalog.quizQuestions.forEach { question ->
            val chosenId = selectedOptionIds[question.id]
            val option = question.options.find { it.id == chosenId }
            option?.weights?.forEach { (axis, weight) ->
                rawScores[axis] = (rawScores[axis] ?: 0f) + weight
            }
        }
        val maxVal = (rawScores.values.maxOrNull() ?: 1f).coerceAtLeast(1f)
        val normalizedUser = rawScores.mapValues { (_, v) ->
            (0.25f + (v / maxVal) * 0.75f).coerceIn(0f, 1f)
        }

        val matches = CareerCatalog.careers.map { career ->
            var distanceSum = 0f
            SkillAxis.entries.forEach { axis ->
                val userVal = normalizedUser[axis] ?: 0.5f
                val careerVal = career.axisProfile[axis] ?: 0.5f
                distanceSum += abs(userVal - careerVal)
            }
            val avgDiff = distanceSum / SkillAxis.entries.size
            val percent = ((1f - avgDiff * 0.85f) * 100f).roundToInt().coerceIn(58, 98)

            val sharedAxis = SkillAxis.entries.maxByOrNull { axis ->
                (normalizedUser[axis] ?: 0f) * (career.axisProfile[axis] ?: 0f)
            } ?: SkillAxis.ANALYTICAL

            CareerMatchResult(
                career = career,
                matchPercent = percent,
                topSharedAxis = sharedAxis
            )
        }.sortedByDescending { it.matchPercent }

        return normalizedUser to matches
    }
}
