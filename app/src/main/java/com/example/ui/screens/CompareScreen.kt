package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.Career
import com.example.ui.CompareUiState
import com.example.ui.components.DomainBadge
import com.example.ui.components.RadarSkillChart
import com.example.ui.theme.AmberWarm
import com.example.ui.theme.TealBright

private enum class PickerSide { LEFT, RIGHT }

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CompareScreen(
    state: CompareUiState,
    onSelectLeft: (Career) -> Unit,
    onSelectRight: (Career) -> Unit,
    onSwap: () -> Unit,
    onOpenCareer: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var activePicker by remember { mutableStateOf<PickerSide?>(null) }

    val left = state.leftCareer
    val right = state.rightCareer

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
                Column {
                    Text(
                        text = "Career Comparison Arena",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Compare skill geometry, compensation ceilings, and growth outlook side by side.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Dual Career Selector Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SelectorCard(
                        label = "Career A",
                        career = left,
                        indicatorColor = TealBright,
                        onClick = { activePicker = PickerSide.LEFT },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("compare_pick_left")
                    )
                    IconButton(
                        onClick = onSwap,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("compare_swap_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SwapHoriz,
                            contentDescription = "Swap compared careers"
                        )
                    }
                    SelectorCard(
                        label = "Career B",
                        career = right,
                        indicatorColor = AmberWarm,
                        onClick = { activePicker = PickerSide.RIGHT },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("compare_pick_right")
                    )
                }
            }

            if (left != null && right != null) {
                // Dual Overlapping Radar Chart
                item {
                    Card(
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = "Overlapping Skill Fingerprint",
                                style = MaterialTheme.typography.titleLarge
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                LegendItem(color = TealBright, title = left.title)
                                LegendItem(color = AmberWarm, title = right.title)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            RadarSkillChart(
                                primaryScores = left.axisProfile,
                                primaryColor = TealBright,
                                secondaryScores = right.axisProfile,
                                secondaryColor = AmberWarm
                            )
                        }
                    }
                }

                // Compensation & Growth Duel
                item {
                    val maxSalary = maxOf(left.seniorSalaryUsdK, right.seniorSalaryUsdK, 200)
                    Card(
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Text(
                                text = "Salary & Outlook Duel",
                                style = MaterialTheme.typography.titleLarge
                            )

                            DuelMetricRow(
                                metricName = "Median Annual Salary",
                                leftValueText = "$${left.medianSalaryUsdK}k",
                                rightValueText = "$${right.medianSalaryUsdK}k",
                                leftFraction = left.medianSalaryUsdK.toFloat() / maxSalary,
                                rightFraction = right.medianSalaryUsdK.toFloat() / maxSalary
                            )

                            DuelMetricRow(
                                metricName = "Senior Ceiling",
                                leftValueText = "$${left.seniorSalaryUsdK}k",
                                rightValueText = "$${right.seniorSalaryUsdK}k",
                                leftFraction = left.seniorSalaryUsdK.toFloat() / maxSalary,
                                rightFraction = right.seniorSalaryUsdK.toFloat() / maxSalary
                            )

                            DuelMetricRow(
                                metricName = "10-Yr Growth Demand",
                                leftValueText = "+${left.growthPercent}%",
                                rightValueText = "+${right.growthPercent}%",
                                leftFraction = (left.growthPercent / 45f).coerceIn(0.1f, 1f),
                                rightFraction = (right.growthPercent / 45f).coerceIn(0.1f, 1f)
                            )
                        }
                    }
                }

                // Skills Overlap & Breakdown
                item {
                    val sharedSkills = left.coreSkills.intersect(right.coreSkills.toSet())
                    Card(
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.CompareArrows,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Skill Synergy Breakdown",
                                    style = MaterialTheme.typography.titleLarge
                                )
                            }

                            if (sharedSkills.isNotEmpty()) {
                                Text(
                                    text = "Transferable Shared Skills",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    sharedSkills.forEach { skill ->
                                        Surface(
                                            color = MaterialTheme.colorScheme.primaryContainer,
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text(
                                                text = skill,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            HorizontalDivider()

                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "${left.title} Core Toolkit",
                                    style = MaterialTheme.typography.titleSmall,
                                    modifier = Modifier.clickable { onOpenCareer(left.id) }
                                )
                                Text(
                                    text = left.coreSkills.joinToString(" · "),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "${right.title} Core Toolkit",
                                    style = MaterialTheme.typography.titleSmall,
                                    modifier = Modifier.clickable { onOpenCareer(right.id) }
                                )
                                Text(
                                    text = right.coreSkills.joinToString(" · "),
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

    activePicker?.let { side ->
        ModalBottomSheet(onDismissRequest = { activePicker = null }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = if (side == PickerSide.LEFT) "Select Career A" else "Select Career B",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                LazyColumn(
                    modifier = Modifier.height(420.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    items(state.allCareers, key = { "pick_${it.id}" }) { career ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            shape = MaterialTheme.shapes.small,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(MaterialTheme.shapes.small)
                                .clickable {
                                    if (side == PickerSide.LEFT) onSelectLeft(career) else onSelectRight(career)
                                    activePicker = null
                                }
                                .testTag("picker_item_${career.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = career.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    DomainBadge(domain = career.domain)
                                }
                                Text(
                                    text = "$${career.medianSalaryUsdK}k",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SelectorCard(
    label: String,
    career: Career?,
    indicatorColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(indicatorColor, CircleShape)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = career?.title ?: "Choose...",
                style = MaterialTheme.typography.titleSmall,
                maxLines = 2,
                minLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Tap to switch",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun LegendItem(color: Color, title: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(color, CircleShape)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.widthIn(max = 140.dp)
        )
    }
}

@Composable
private fun DuelMetricRow(
    metricName: String,
    leftValueText: String,
    rightValueText: String,
    leftFraction: Float,
    rightFraction: Float
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = metricName,
            style = MaterialTheme.typography.titleSmall
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = leftValueText,
                style = MaterialTheme.typography.labelLarge,
                color = TealBright,
                modifier = Modifier.width(54.dp)
            )
            LinearProgressIndicator(
                progress = { leftFraction.coerceIn(0f, 1f) },
                modifier = Modifier
                    .weight(1f)
                    .height(8.dp)
                    .clip(RoundedCornerShape(50)),
                color = TealBright,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = rightValueText,
                style = MaterialTheme.typography.labelLarge,
                color = AmberWarm,
                modifier = Modifier.width(54.dp)
            )
            LinearProgressIndicator(
                progress = { rightFraction.coerceIn(0f, 1f) },
                modifier = Modifier
                    .weight(1f)
                    .height(8.dp)
                    .clip(RoundedCornerShape(50)),
                color = AmberWarm,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
        }
    }
}
