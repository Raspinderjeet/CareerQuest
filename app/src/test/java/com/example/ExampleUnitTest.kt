package com.example

import com.example.data.CareerCatalog
import com.example.data.repository.AiPromptTopic
import com.example.data.repository.PlaceholderCareerAiRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun careerCatalog_hasExpectedCareersAndQuestions() {
        assertEquals(15, CareerCatalog.careers.size)
        assertEquals(6, CareerCatalog.quizQuestions.size)
        assertTrue(CareerCatalog.careers.all { it.roadmapSteps.size == 5 })
    }

    @Test
    fun placeholderAiRepository_returnsLabeledSampleInsights() = runTest {
        val repo = PlaceholderCareerAiRepository()
        val career = CareerCatalog.careers.first()
        val insight = repo.generateCareerMentorInsight(career, AiPromptTopic.FIRST_PROJECT)
        assertTrue(repo.isUsingPlaceholder)
        assertTrue(insight.isPlaceholder)
        assertTrue(insight.headline.contains("Sample"))
        assertTrue(insight.actionChecklist.isNotEmpty())
    }
}
