package com.example.data.repository

import com.example.model.Career
import kotlinx.coroutines.delay

enum class AiPromptTopic(val label: String) {
    FIRST_PROJECT("Starter Portfolio Project"),
    INTERVIEW_PREP("Interview & Portfolio Tips"),
    DAILY_CHALLENGE("7-Day Skill Sprint")
}

data class AiMentorInsight(
    val topic: AiPromptTopic,
    val headline: String,
    val body: String,
    val actionChecklist: List<String>,
    val isPlaceholder: Boolean = true
)

interface CareerAiRepository {
    val isUsingPlaceholder: Boolean
    suspend fun generateCareerMentorInsight(career: Career, topic: AiPromptTopic): AiMentorInsight
}

/**
 * Sample / placeholder implementation used when Firebase AI Logic is not enabled.
 * Provides clearly labeled sample insights without calling external REST endpoints or embedding keys.
 */
class PlaceholderCareerAiRepository : CareerAiRepository {
    override val isUsingPlaceholder: Boolean = true

    override suspend fun generateCareerMentorInsight(
        career: Career,
        topic: AiPromptTopic
    ): AiMentorInsight {
        delay(350L)
        val primarySkill = career.coreSkills.firstOrNull() ?: "Core Craft"
        val secondarySkill = career.coreSkills.getOrNull(1) ?: "Problem Solving"
        val stepOne = career.roadmapSteps.firstOrNull()?.title ?: "Foundations"

        return when (topic) {
            AiPromptTopic.FIRST_PROJECT -> AiMentorInsight(
                topic = topic,
                headline = "Sample Project Idea for ${career.title}",
                body = "Build a focused weekend proof-of-concept combining $primarySkill and $secondarySkill to solve a tangible community problem related to ${career.domain.displayName}.",
                actionChecklist = listOf(
                    "Scope a single core problem statement in 3 sentences.",
                    "Use ${career.roadmapSteps.getOrNull(2)?.keyResource ?: primarySkill} to build a testable prototype.",
                    "Document your architecture choices, trade-offs, and impact metrics in a 2-minute demo."
                ),
                isPlaceholder = true
            )
            AiPromptTopic.INTERVIEW_PREP -> AiMentorInsight(
                topic = topic,
                headline = "Sample Interview Readiness Brief",
                body = "Hiring panels for ${career.title} look for ${career.softSkills.joinToString(", ")} paired with hands-on fluency in $primarySkill.",
                actionChecklist = listOf(
                    "Prepare a STAR story around a tough challenge you solved using $secondarySkill.",
                    "Explain how your work connects to real-world impact: ${career.impactSummary}",
                    "Be ready to walk through one step from '$stepOne' with concrete trade-offs."
                ),
                isPlaceholder = true
            )
            AiPromptTopic.DAILY_CHALLENGE -> AiMentorInsight(
                topic = topic,
                headline = "Sample 7-Day Momentum Sprint",
                body = "Kickstart your path toward ${career.title} (${career.demandOutlook}) with focused 30-minute daily blocks.",
                actionChecklist = listOf(
                    "Days 1–2: Complete the intro module of '${career.roadmapSteps.firstOrNull()?.keyResource ?: primarySkill}'.",
                    "Days 3–5: Build a mini-experiment applying $primarySkill to a real dataset or mockup.",
                    "Days 6–7: Write a short reflection note in My Plan and share it with a mentor or peer."
                ),
                isPlaceholder = true
            )
        }
    }
}
