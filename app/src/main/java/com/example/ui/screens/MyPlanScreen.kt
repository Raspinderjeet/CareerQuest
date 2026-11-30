package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CareerCatalog
import com.example.ui.MyPlanUiState
import com.example.ui.components.AiPreviewNoticeBanner
import com.example.ui.components.DomainBadge
import com.example.ui.theme.EmeraldGrowth

@Composable
fun MyPlanScreen(
    state: MyPlanUiState,
    isAiPlaceholderMode: Boolean,
    onOpenCareer: (String) -> Unit,
    onRemoveBookmark: (String) -> Unit,
    onExploreClick: () -> Unit,
    onTakeQuizClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showBlueprintDialog by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp),
            contentPadding = PaddingValues(16.dp, 12.dp, 16.dp, 36.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "My Career Plan",
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Text(
                            text = "Persisted locally via Room SQLite Database",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    OutlinedButton(
                        onClick = { showBlueprintDialog = true },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("tech_blueprint_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Info,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Tech Stack")
                    }
                }
            }

            if (isAiPlaceholderMode) {
                item {
                    AiPreviewNoticeBanner()
                }
            }

            // Progress Summary Stats
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatSummaryCard(
                        icon = Icons.Rounded.Bookmark,
                        value = state.bookmarkedCareers.size.toString(),
                        label = "Saved Careers",
                        modifier = Modifier.weight(1f)
                    )
                    StatSummaryCard(
                        icon = Icons.Rounded.CheckCircle,
                        value = state.totalMilestonesCompleted.toString(),
                        label = "Steps Done",
                        modifier = Modifier.weight(1f)
                    )
                    StatSummaryCard(
                        icon = Icons.Rounded.Psychology,
                        value = state.latestQuizSnapshot?.let { "${it.topMatchPercent}%" } ?: "--",
                        label = "Top Quiz Fit",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Latest Quiz Snapshot Card
            item {
                val snapshot = state.latestQuizSnapshot
                val matchedCareer = snapshot?.let { CareerCatalog.getCareerById(it.topCareerId) }
                Card(
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Pathfinder Snapshot",
                            style = MaterialTheme.typography.titleLarge
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        if (snapshot != null && matchedCareer != null) {
                            Text(
                                text = "Top match: ${matchedCareer.title} (${snapshot.topMatchPercent}% Fit)",
                                style = MaterialTheme.typography.titleMedium,
                                color = EmeraldGrowth,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = matchedCareer.tagline,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Button(
                                    onClick = { onOpenCareer(matchedCareer.id) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Text("Open Match")
                                }
                                OutlinedButton(
                                    onClick = onTakeQuizClick,
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Text("View Profile")
                                }
                            }
                        } else {
                            Text(
                                text = "Discover which high-growth careers align with your logic, creativity, leadership, and impact values.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Button(
                                onClick = onTakeQuizClick,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("plan_start_quiz_button")
                            ) {
                                Text("Take Pathfinder Quiz")
                            }
                        }
                    }
                }
            }

            // Saved Careers & Roadmaps
            item {
                Text(
                    text = "Saved Careers & Active Roadmaps",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            if (state.bookmarkedCareers.isEmpty()) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.RocketLaunch,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "No saved careers yet",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Bookmark careers in Explore to track your 5-step roadmap milestones and personal notes here.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = onExploreClick,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("plan_explore_button")
                            ) {
                                Text("Browse Careers")
                            }
                        }
                    }
                }
            } else {
                items(state.bookmarkedCareers, key = { "saved_${it.id}" }) { career ->
                    val doneSteps = state.completedMilestonesByCareer[career.id]?.size ?: 0
                    val totalSteps = career.roadmapSteps.size
                    val note = state.notesByCareer[career.id]

                    Card(
                        onClick = { onOpenCareer(career.id) },
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("saved_career_card_${career.id}")
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                DomainBadge(domain = career.domain)
                                IconButton(
                                    onClick = { onRemoveBookmark(career.id) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.DeleteOutline,
                                        contentDescription = "Remove ${career.title} from saved"
                                    )
                                }
                            }
                            Text(
                                text = career.title,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Roadmap Progress",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "$doneSteps / $totalSteps steps",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = career.domain.accentColor,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { if (totalSteps > 0) doneSteps.toFloat() / totalSteps else 0f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = career.domain.accentColor,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                            if (note != null && (note.targetGoal.isNotBlank() || note.noteText.isNotBlank())) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                    shape = MaterialTheme.shapes.small,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        if (note.targetGoal.isNotBlank()) {
                                            Text(
                                                text = "Goal: ${note.targetGoal}",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                        if (note.noteText.isNotBlank()) {
                                            Text(
                                                text = note.noteText,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showBlueprintDialog) {
        AlertDialog(
            onDismissRequest = { showBlueprintDialog = false },
            title = { Text("CareerPath Tech Blueprint") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Idea: An interactive career discovery & skill-roadmap companion helping students explore emerging fields, match strengths via a 5-axis aptitude engine, compare careers side-by-side, and track milestones.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = "Tech Stack:\n• Kotlin + Jetpack Compose (Material 3, Edge-to-Edge, Adaptive Nav)\n• MVVM + StateFlow + Navigation Compose\n• Room SQLite Database (KSP) for bookmarks, milestones, notes & quiz snapshots\n• Custom Compose Canvas Radar & Salary Trajectory Charts\n• Repository-abstracted AI Mentor Studio (sample preview mode; ready for Firebase AI Logic)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showBlueprintDialog = false }) {
                    Text("Close")
                }
            }
        )
    }
}

@Composable
private fun StatSummaryCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
