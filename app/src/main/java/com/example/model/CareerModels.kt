package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.DomainBusinessColor
import com.example.ui.theme.DomainClimateColor
import com.example.ui.theme.DomainDesignColor
import com.example.ui.theme.DomainHealthColor
import com.example.ui.theme.DomainTechColor

enum class CareerDomain(
    val displayName: String,
    val shortName: String,
    val accentColor: Color
) {
    ALL("All Fields", "All", DomainTechColor),
    TECH_AI("Technology & AI", "Tech & AI", DomainTechColor),
    DESIGN_MEDIA("Design & Spatial", "Design", DomainDesignColor),
    HEALTH_BIO("Health & Biotech", "Biotech", DomainHealthColor),
    CLIMATE_SCI("Climate & Science", "Climate", DomainClimateColor),
    BUSINESS_IMPACT("Business & Impact", "Impact", DomainBusinessColor)
}

enum class SkillAxis(val label: String, val shortLabel: String) {
    ANALYTICAL("Analytical", "Logic"),
    CREATIVE("Creative", "Design"),
    SOCIAL_IMPACT("Social Impact", "Impact"),
    TECHNICAL("Technical", "Tech"),
    LEADERSHIP("Leadership", "Lead")
}

data class RoadmapStep(
    val stepNumber: Int,
    val title: String,
    val description: String,
    val durationEstimate: String,
    val keyResource: String
)

data class SalaryTier(
    val level: String,
    val annualUsdK: Int
)

data class Career(
    val id: String,
    val title: String,
    val tagline: String,
    val domain: CareerDomain,
    val demandOutlook: String,
    val growthPercent: Int,
    val medianSalaryUsdK: Int,
    val entrySalaryUsdK: Int,
    val seniorSalaryUsdK: Int,
    val educationPath: String,
    val workStyle: String,
    val impactSummary: String,
    val dayInLife: String,
    val coreSkills: List<String>,
    val softSkills: List<String>,
    val roadmapSteps: List<RoadmapStep>,
    val salaryTiers: List<SalaryTier>,
    val axisProfile: Map<SkillAxis, Float>,
    val isFeatured: Boolean = false
)

data class QuizOption(
    val id: String,
    val text: String,
    val subtext: String,
    val weights: Map<SkillAxis, Float>
)

data class QuizQuestion(
    val id: String,
    val prompt: String,
    val categoryHint: String,
    val options: List<QuizOption>
)

data class CareerMatchResult(
    val career: Career,
    val matchPercent: Int,
    val topSharedAxis: SkillAxis
)
