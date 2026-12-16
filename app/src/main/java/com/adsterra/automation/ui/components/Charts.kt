package com.adsterra.automation.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.adsterra.automation.ui.theme.AccentBlue
import com.adsterra.automation.ui.theme.AccentCyan
import com.adsterra.automation.ui.theme.AccentPurple
import com.adsterra.automation.ui.theme.NavyElevated
import com.adsterra.automation.ui.theme.StatusGreen
import com.adsterra.automation.ui.theme.TextMuted
import com.adsterra.automation.ui.theme.TextPrimary
import com.adsterra.automation.ui.theme.TextSecondary

data class ChartDataPoint(
    val label: String,
    val value: Float
)

@Composable
fun FuturisticLineChart(
    title: String,
    subtitle: String,
    points: List<ChartDataPoint>,
    lineColor: Color = AccentCyan,
    modifier: Modifier = Modifier
) {
    GlassCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
            }
            StatusBadge(
                label = if (points.all { it.value == 0f }) "NO DATA" else "DEMO TREND",
                color = lineColor
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (points.isEmpty()) {
            Text("No chart points available.", style = MaterialTheme.typography.bodySmall, color = TextMuted)
            return@GlassCard
        }

        val maxVal = (points.maxOfOrNull { it.value } ?: 1f).coerceAtLeast(1f)

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
        ) {
            val stepX = if (points.size > 1) size.width / (points.size - 1) else size.width
            val gridLines = 3
            for (i in 0..gridLines) {
                val y = size.height * i / gridLines
                drawLine(
                    color = Color.White.copy(alpha = 0.06f),
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1.dp.toPx()
                )
            }

            val linePath = Path()
            val fillPath = Path()

            points.forEachIndexed { index, point ->
                val x = index * stepX
                val normalized = (point.value / maxVal).coerceIn(0f, 1f)
                val y = size.height - (normalized * (size.height - 16.dp.toPx())) - 8.dp.toPx()
                if (index == 0) {
                    linePath.moveTo(x, y)
                    fillPath.moveTo(x, size.height)
                    fillPath.lineTo(x, y)
                } else {
                    linePath.lineTo(x, y)
                    fillPath.lineTo(x, y)
                }
            }
            fillPath.lineTo((points.size - 1) * stepX, size.height)
            fillPath.close()

            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(
                    colors = listOf(lineColor.copy(alpha = 0.32f), Color.Transparent)
                )
            )
            drawPath(
                path = linePath,
                color = lineColor,
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            points.forEachIndexed { index, point ->
                val x = index * stepX
                val normalized = (point.value / maxVal).coerceIn(0f, 1f)
                val y = size.height - (normalized * (size.height - 16.dp.toPx())) - 8.dp.toPx()
                drawCircle(color = lineColor, radius = 4.dp.toPx(), center = Offset(x, y))
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            points.forEach { point ->
                Text(
                    text = point.label,
                    style = MaterialTheme.typography.labelMedium,
                    color = TextMuted
                )
            }
        }
    }
}

@Composable
fun FuturisticBarChart(
    title: String,
    subtitle: String,
    bars: List<ChartDataPoint>,
    barBrush: Brush = Brush.verticalGradient(listOf(AccentPurple, AccentBlue)),
    modifier: Modifier = Modifier
) {
    GlassCard(modifier = modifier) {
        Text(title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
        Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        Spacer(modifier = Modifier.height(16.dp))

        val maxVal = (bars.maxOfOrNull { it.value } ?: 1f).coerceAtLeast(1f)

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        ) {
            val slotWidth = size.width / bars.size.coerceAtLeast(1)
            val barWidth = (slotWidth * 0.48f).coerceAtMost(28.dp.toPx())

            bars.forEachIndexed { index, point ->
                val normalized = (point.value / maxVal).coerceIn(0f, 1f)
                val barHeight = (normalized * (size.height - 8.dp.toPx())).coerceAtLeast(4.dp.toPx())
                val left = index * slotWidth + (slotWidth - barWidth) / 2f
                val top = size.height - barHeight
                drawRoundRect(
                    brush = barBrush,
                    topLeft = Offset(left, top),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            bars.forEach { bar ->
                Text(bar.label, style = MaterialTheme.typography.labelMedium, color = TextMuted)
            }
        }
    }
}

@Composable
fun PerformanceBreakdownCard(
    title: String,
    items: List<Pair<String, Float>>
) {
    GlassCard {
        Text(title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
        Spacer(modifier = Modifier.height(12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items.forEach { (label, progress) ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(label, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        Text(
                            "${(progress.coerceIn(0f, 1f) * 100).toInt()}%",
                            style = MaterialTheme.typography.labelMedium,
                            color = StatusGreen
                        )
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                            .background(NavyElevated)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progress.coerceIn(0f, 1f))
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                                .background(Brush.horizontalGradient(listOf(AccentPurple, AccentCyan)))
                        )
                    }
                }
            }
        }
    }
}
