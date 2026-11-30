package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.CareerDomain
import com.example.model.SalaryTier
import com.example.model.SkillAxis
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun DomainBadge(
    domain: CareerDomain,
    modifier: Modifier = Modifier
) {
    Surface(
        color = domain.accentColor.copy(alpha = 0.14f),
        shape = RoundedCornerShape(50),
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .background(domain.accentColor, CircleShape)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = domain.shortName,
                style = MaterialTheme.typography.labelMedium,
                color = domain.accentColor,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun AiPreviewNoticeBanner(modifier: Modifier = Modifier) {
    Surface(
        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
        shape = MaterialTheme.shapes.small,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.AutoAwesome,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onTertiaryContainer,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(id = R.string.ai_notice_firebase_required),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onTertiaryContainer,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun RadarSkillChart(
    primaryScores: Map<SkillAxis, Float>,
    primaryColor: Color,
    modifier: Modifier = Modifier,
    secondaryScores: Map<SkillAxis, Float>? = null,
    secondaryColor: Color = Color(0xFFD97706)
) {
    val animProgress = remember(primaryScores, secondaryScores) { Animatable(0f) }
    LaunchedEffect(primaryScores, secondaryScores) {
        animProgress.snapTo(0f)
        animProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 700, easing = FastOutSlowInEasing)
        )
    }

    val axes = SkillAxis.entries
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
    val labelColor = MaterialTheme.colorScheme.onSurfaceVariant
    val labelStyle = MaterialTheme.typography.labelSmall.copy(color = labelColor)
    val textMeasurer: TextMeasurer = rememberTextMeasurer()

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(235.dp)
    ) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val radius = (minOf(size.width, size.height) / 2f) * 0.66f
        val angleStep = (2.0 * PI / axes.size).toFloat()
        val startAngle = (-PI / 2.0).toFloat()

        // Draw concentric pentagon grid rings
        listOf(0.25f, 0.5f, 0.75f, 1.0f).forEach { level ->
            val ringPath = Path()
            axes.forEachIndexed { idx, _ ->
                val angle = startAngle + angleStep * idx
                val pt = Offset(
                    center.x + radius * level * cos(angle),
                    center.y + radius * level * sin(angle)
                )
                if (idx == 0) ringPath.moveTo(pt.x, pt.y) else ringPath.lineTo(pt.x, pt.y)
            }
            ringPath.close()
            drawPath(
                path = ringPath,
                color = gridColor,
                style = Stroke(width = if (level == 1f) 1.5.dp.toPx() else 1.dp.toPx())
            )
        }

        // Draw spokes and labels
        axes.forEachIndexed { idx, axis ->
            val angle = startAngle + angleStep * idx
            val outerPt = Offset(
                center.x + radius * cos(angle),
                center.y + radius * sin(angle)
            )
            drawLine(
                color = gridColor,
                start = center,
                end = outerPt,
                strokeWidth = 1.dp.toPx()
            )

            val labelResult = textMeasurer.measure(axis.shortLabel, style = labelStyle)
            val labelRadius = radius + 20.dp.toPx()
            val labelCenterX = center.x + labelRadius * cos(angle)
            val labelCenterY = center.y + labelRadius * sin(angle)
            val topLeft = Offset(
                (labelCenterX - labelResult.size.width / 2f).coerceIn(0f, size.width - labelResult.size.width),
                (labelCenterY - labelResult.size.height / 2f).coerceIn(0f, size.height - labelResult.size.height)
            )
            drawText(labelResult, topLeft = topLeft)
        }

        fun drawPolygon(scores: Map<SkillAxis, Float>, color: Color) {
            val polyPath = Path()
            val points = axes.mapIndexed { idx, axis ->
                val angle = startAngle + angleStep * idx
                val v = (scores[axis] ?: 0.4f).coerceIn(0.1f, 1f) * animProgress.value
                Offset(
                    center.x + radius * v * cos(angle),
                    center.y + radius * v * sin(angle)
                )
            }
            points.forEachIndexed { idx, pt ->
                if (idx == 0) polyPath.moveTo(pt.x, pt.y) else polyPath.lineTo(pt.x, pt.y)
            }
            polyPath.close()

            drawPath(
                path = polyPath,
                color = color.copy(alpha = 0.22f)
            )
            drawPath(
                path = polyPath,
                color = color,
                style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round)
            )
            points.forEach { pt ->
                drawCircle(color = color, radius = 4.dp.toPx(), center = pt)
            }
        }

        if (secondaryScores != null) {
            drawPolygon(secondaryScores, secondaryColor)
        }
        drawPolygon(primaryScores, primaryColor)
    }
}

@Composable
fun SalaryTrajectoryChart(
    tiers: List<SalaryTier>,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    val animProgress = remember(tiers) { Animatable(0f) }
    LaunchedEffect(tiers) {
        animProgress.snapTo(0f)
        animProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing)
        )
    }

    val maxSalary = (tiers.maxOfOrNull { it.annualUsdK } ?: 200).coerceAtLeast(100)
    val labelColor = MaterialTheme.colorScheme.onSurfaceVariant
    val valueColor = MaterialTheme.colorScheme.onSurface
    val trackColor = MaterialTheme.colorScheme.surfaceVariant
    val labelStyle = MaterialTheme.typography.labelSmall.copy(color = labelColor)
    val valueStyle = MaterialTheme.typography.labelSmall.copy(
        color = valueColor,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp
    )
    val textMeasurer = rememberTextMeasurer()

    Column(modifier = modifier.fillMaxWidth()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
        ) {
            if (tiers.isEmpty()) return@Canvas
            val count = tiers.size
            val horizontalSlot = size.width / count
            val barWidth = (horizontalSlot * 0.48f).coerceAtMost(46.dp.toPx())
            val topPadding = 24.dp.toPx()
            val bottomPadding = 28.dp.toPx()
            val chartHeight = (size.height - topPadding - bottomPadding).coerceAtLeast(40f)

            tiers.forEachIndexed { idx, tier ->
                val centerX = horizontalSlot * idx + horizontalSlot / 2f
                val left = centerX - barWidth / 2f
                val ratio = (tier.annualUsdK.toFloat() / maxSalary.toFloat()).coerceIn(0.15f, 1f)
                val barHeight = chartHeight * ratio * animProgress.value
                val barTop = topPadding + (chartHeight - barHeight)

                // Background track bar
                drawRoundRect(
                    color = trackColor,
                    topLeft = Offset(left, topPadding),
                    size = Size(barWidth, chartHeight),
                    cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
                )

                // Gradient value bar
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(accentColor, accentColor.copy(alpha = 0.65f)),
                        startY = barTop,
                        endY = topPadding + chartHeight
                    ),
                    topLeft = Offset(left, barTop),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
                )

                // Salary value label above bar
                val valueText = "$${tier.annualUsdK}k"
                val valMeasured = textMeasurer.measure(valueText, style = valueStyle)
                drawText(
                    valMeasured,
                    topLeft = Offset(
                        centerX - valMeasured.size.width / 2f,
                        (barTop - valMeasured.size.height - 4.dp.toPx()).coerceAtLeast(0f)
                    )
                )

                // Tier label below bar
                val tierMeasured = textMeasurer.measure(tier.level, style = labelStyle)
                drawText(
                    tierMeasured,
                    topLeft = Offset(
                        centerX - tierMeasured.size.width / 2f,
                        topPadding + chartHeight + 8.dp.toPx()
                    )
                )
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Estimated annual compensation trajectory (USD)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
