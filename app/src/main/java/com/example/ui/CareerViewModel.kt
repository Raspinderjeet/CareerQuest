package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.CareerDatabase
import com.example.data.local.CareerNoteEntity
import com.example.data.local.QuizSnapshotEntity
import com.example.data.repository.AiMentorInsight
import com.example.data.repository.AiPromptTopic
import com.example.data.repository.CareerAiRepository
import com.example.data.repository.CareerRepository
import com.example.data.repository.PlaceholderCareerAiRepository
import com.example.model.Career
import com.example.model.CareerDomain
import com.example.model.CareerMatchResult
import com.example.model.QuizQuestion
import com.example.model.SkillAxis
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class CareerSortOption(val label: String) {
    RECOMMENDED("Featured"),
    HIGHEST_GROWTH("Fastest Growth"),
    HIGHEST_SALARY("Top Salary")
}

data class ExploreUiState(
    val searchQuery: String = "",
    val selectedDomain: CareerDomain = CareerDomain.ALL,
    val sortOption: CareerSortOption = CareerSortOption.RECOMMENDED,
    val featuredCareers: List<Career> = emptyList(),
    val filteredCareers: List<Career> = emptyList(),
    val bookmarkedIds: Set<String> = emptySet(),
    val completedMilestonesByCareer: Map<String, Set<Int>> = emptyMap()
)

data class QuizUiState(
    val questions: List<QuizQuestion> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val selectedOptions: Map<String, String> = emptyMap(),
    val isCompleted: Boolean = false,
    val axisScores: Map<SkillAxis, Float> = emptyMap(),
    val topMatches: List<CareerMatchResult> = emptyList()
)

data class CompareUiState(
    val allCareers: List<Career> = emptyList(),
    val leftCareer: Career? = null,
    val rightCareer: Career? = null
)

sealed interface AiInsightUiState {
    data object Idle : AiInsightUiState
    data object Loading : AiInsightUiState
    data class Success(val insight: AiMentorInsight) : AiInsightUiState
}

data class MyPlanUiState(
    val bookmarkedCareers: List<Career> = emptyList(),
    val completedMilestonesByCareer: Map<String, Set<Int>> = emptyMap(),
    val notesByCareer: Map<String, CareerNoteEntity> = emptyMap(),
    val latestQuizSnapshot: QuizSnapshotEntity? = null,
    val totalMilestonesCompleted: Int = 0
)

class CareerViewModel(application: Application) : AndroidViewModel(application) {

    private val database = CareerDatabase.getInstance(application)
    private val repository = CareerRepository(database.careerDao())
    private val aiRepository: CareerAiRepository = PlaceholderCareerAiRepository()

    val isAiPlaceholderMode: Boolean = aiRepository.isUsingPlaceholder

    private val _searchQuery = MutableStateFlow("")
    private val _selectedDomain = MutableStateFlow(CareerDomain.ALL)
    private val _sortOption = MutableStateFlow(CareerSortOption.RECOMMENDED)

    private val allCareers = repository.getAllCareers()

    val exploreUiState: StateFlow<ExploreUiState> = combine(
        _searchQuery,
        _selectedDomain,
        _sortOption,
        repository.bookmarkedIds,
        repository.completedMilestonesByCareer
    ) { query, domain, sort, bookmarks, milestones ->
        val trimmed = query.trim().lowercase()
        val filtered = allCareers.filter { career ->
            val matchesDomain = domain == CareerDomain.ALL || career.domain == domain
            val matchesQuery = trimmed.isEmpty() ||
                career.title.lowercase().contains(trimmed) ||
                career.tagline.lowercase().contains(trimmed) ||
                career.coreSkills.any { it.lowercase().contains(trimmed) } ||
                career.domain.displayName.lowercase().contains(trimmed)
            matchesDomain && matchesQuery
        }.let { list ->
            when (sort) {
                CareerSortOption.RECOMMENDED -> list.sortedByDescending { it.isFeatured }
                CareerSortOption.HIGHEST_GROWTH -> list.sortedByDescending { it.growthPercent }
                CareerSortOption.HIGHEST_SALARY -> list.sortedByDescending { it.medianSalaryUsdK }
            }
        }
        ExploreUiState(
            searchQuery = query,
            selectedDomain = domain,
            sortOption = sort,
            featuredCareers = allCareers.filter { it.isFeatured },
            filteredCareers = filtered,
            bookmarkedIds = bookmarks,
            completedMilestonesByCareer = milestones
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ExploreUiState(
            featuredCareers = allCareers.filter { it.isFeatured },
            filteredCareers = allCareers
        )
    )

    private val _quizUiState = MutableStateFlow(
        QuizUiState(questions = repository.getQuizQuestions())
    )
    val quizUiState: StateFlow<QuizUiState> = _quizUiState.asStateFlow()

    private val _compareUiState = MutableStateFlow(
        CompareUiState(
            allCareers = allCareers,
            leftCareer = allCareers.getOrNull(0),
            rightCareer = allCareers.getOrNull(3)
        )
    )
    val compareUiState: StateFlow<CompareUiState> = _compareUiState.asStateFlow()

    private val _aiInsightState = MutableStateFlow<AiInsightUiState>(AiInsightUiState.Idle)
    val aiInsightState: StateFlow<AiInsightUiState> = _aiInsightState.asStateFlow()

    private val _selectedAiTopic = MutableStateFlow(AiPromptTopic.FIRST_PROJECT)
    val selectedAiTopic: StateFlow<AiPromptTopic> = _selectedAiTopic.asStateFlow()

    val myPlanUiState: StateFlow<MyPlanUiState> = combine(
        repository.bookmarkedIds,
        repository.completedMilestonesByCareer,
        repository.allNotes,
        repository.latestQuizSnapshot
    ) { bookmarks, milestones, notes, snapshot ->
        val savedCareers = allCareers.filter { it.id in bookmarks }
        val totalDone = milestones.values.sumOf { it.size }
        MyPlanUiState(
            bookmarkedCareers = savedCareers,
            completedMilestonesByCareer = milestones,
            notesByCareer = notes,
            latestQuizSnapshot = snapshot,
            totalMilestonesCompleted = totalDone
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MyPlanUiState()
    )

    init {
        viewModelScope.launch {
            repository.latestQuizSnapshot.collect { snapshot ->
                if (snapshot != null && !_quizUiState.value.isCompleted && _quizUiState.value.selectedOptions.isEmpty()) {
                    val savedScores = mapOf(
                        SkillAxis.ANALYTICAL to snapshot.analytical,
                        SkillAxis.CREATIVE to snapshot.creative,
                        SkillAxis.SOCIAL_IMPACT to snapshot.socialImpact,
                        SkillAxis.TECHNICAL to snapshot.technical,
                        SkillAxis.LEADERSHIP to snapshot.leadership
                    )
                    val matches = computeMatchesFromAxes(savedScores)
                    _quizUiState.update {
                        it.copy(
                            isCompleted = true,
                            axisScores = savedScores,
                            topMatches = matches.take(3)
                        )
                    }
                }
            }
        }
    }

    private fun computeMatchesFromAxes(scores: Map<SkillAxis, Float>): List<CareerMatchResult> {
        return allCareers.map { career ->
            var distanceSum = 0f
            SkillAxis.entries.forEach { axis ->
                val userVal = scores[axis] ?: 0.5f
                val careerVal = career.axisProfile[axis] ?: 0.5f
                distanceSum += kotlin.math.abs(userVal - careerVal)
            }
            val avgDiff = distanceSum / SkillAxis.entries.size
            val percent = ((1f - avgDiff * 0.85f) * 100f).toInt().coerceIn(58, 98)
            val sharedAxis = SkillAxis.entries.maxByOrNull { axis ->
                (scores[axis] ?: 0f) * (career.axisProfile[axis] ?: 0f)
            } ?: SkillAxis.ANALYTICAL
            CareerMatchResult(career, percent, sharedAxis)
        }.sortedByDescending { it.matchPercent }
    }

    fun getCareerById(careerId: String): Career? = repository.getCareerById(careerId)

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectDomain(domain: CareerDomain) {
        _selectedDomain.value = domain
    }

    fun selectSortOption(option: CareerSortOption) {
        _sortOption.value = option
    }

    fun toggleBookmark(careerId: String) {
        viewModelScope.launch {
            val isCurrentlyBookmarked = careerId in exploreUiState.value.bookmarkedIds
            repository.toggleBookmark(careerId, isCurrentlyBookmarked)
        }
    }

    fun toggleMilestone(careerId: String, stepNumber: Int, completed: Boolean) {
        viewModelScope.launch {
            repository.setMilestoneCompleted(careerId, stepNumber, completed)
        }
    }

    fun saveCareerNote(careerId: String, noteText: String, targetGoal: String) {
        viewModelScope.launch {
            repository.saveCareerNote(careerId, noteText, targetGoal)
        }
    }

    fun selectQuizOption(questionId: String, optionId: String) {
        val currentState = _quizUiState.value
        val updatedSelections = currentState.selectedOptions + (questionId to optionId)
        val nextIndex = currentState.currentQuestionIndex + 1

        if (nextIndex < currentState.questions.size) {
            _quizUiState.update {
                it.copy(
                    selectedOptions = updatedSelections,
                    currentQuestionIndex = nextIndex
                )
            }
        } else {
            val (axes, matches) = repository.computeQuizMatches(updatedSelections)
            val topThree = matches.take(3)
            _quizUiState.update {
                it.copy(
                    selectedOptions = updatedSelections,
                    isCompleted = true,
                    axisScores = axes,
                    topMatches = topThree
                )
            }
            topThree.firstOrNull()?.let { top ->
                viewModelScope.launch {
                    repository.saveQuizResult(axes, top)
                }
            }
        }
    }

    fun goToPreviousQuestion() {
        _quizUiState.update { state ->
            if (state.currentQuestionIndex > 0) {
                state.copy(currentQuestionIndex = state.currentQuestionIndex - 1)
            } else state
        }
    }

    fun retakeQuiz() {
        viewModelScope.launch {
            repository.clearQuizResult()
            _quizUiState.value = QuizUiState(questions = repository.getQuizQuestions())
        }
    }

    fun selectLeftCompareCareer(career: Career) {
        _compareUiState.update { it.copy(leftCareer = career) }
    }

    fun selectRightCompareCareer(career: Career) {
        _compareUiState.update { it.copy(rightCareer = career) }
    }

    fun swapCompareCareers() {
        _compareUiState.update {
            it.copy(leftCareer = it.rightCareer, rightCareer = it.leftCareer)
        }
    }

    fun loadAiMentorInsight(career: Career, topic: AiPromptTopic = _selectedAiTopic.value) {
        _selectedAiTopic.value = topic
        viewModelScope.launch {
            _aiInsightState.value = AiInsightUiState.Loading
            val insight = aiRepository.generateCareerMentorInsight(career, topic)
            _aiInsightState.value = AiInsightUiState.Success(insight)
        }
    }

    fun resetAiInsight() {
        _aiInsightState.value = AiInsightUiState.Idle
    }
}
