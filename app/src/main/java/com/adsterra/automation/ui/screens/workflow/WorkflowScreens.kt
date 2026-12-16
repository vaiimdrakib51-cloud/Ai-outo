package com.adsterra.automation.ui.screens.workflow

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adsterra.automation.ui.components.ChartDataPoint
import com.adsterra.automation.ui.components.DemoModeBanner
import com.adsterra.automation.ui.components.EmptyStateCard
import com.adsterra.automation.ui.components.FuturisticBarChart
import com.adsterra.automation.ui.components.FuturisticLineChart
import com.adsterra.automation.ui.components.FuturisticTopBar
import com.adsterra.automation.ui.components.GlassCard
import com.adsterra.automation.ui.components.GradientButton
import com.adsterra.automation.ui.components.StatusBadge
import com.adsterra.automation.ui.navigation.AppRoute
import com.adsterra.automation.ui.theme.AccentCyan
import com.adsterra.automation.ui.theme.StatusAmber
import com.adsterra.automation.ui.theme.StatusGreen
import com.adsterra.automation.ui.theme.TextPrimary
import com.adsterra.automation.ui.theme.TextSecondary

@Composable
fun ApprovalCenterScreen(
    onOpenMenu: () -> Unit,
    onNavigate: (AppRoute) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val queue = remember {
        mutableStateListOf(
            Triple("Facebook", "Android Performance Tips 2026", "Pending Review"),
            Triple("Pinterest", "Clean Architecture Visual Pin", "Pending Review"),
            Triple("Threads", "Daily Publisher Telemetry Note", "Pending Review")
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = "Approval Center",
            subtitle = "Human-in-the-loop publishing gate",
            showMenuButton = true,
            onMenuClick = onOpenMenu,
            onNotificationsClick = { onNavigate(AppRoute.Notifications) }
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (queue.isEmpty()) {
                EmptyStateCard(
                    title = "Approval Queue Clear",
                    description = "All generated drafts have been reviewed. Create a new draft anytime.",
                    icon = Icons.Rounded.CheckCircle,
                    actionLabel = "Open AI Generator",
                    onAction = { onNavigate(AppRoute.AiContentGenerator) }
                )
            } else {
                queue.toList().forEach { entry ->
                    val (platform, title, _) = entry
                    GlassCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            StatusBadge(label = platform.uppercase(), color = AccentCyan)
                            StatusBadge(label = "AWAITING APPROVAL", color = StatusAmber)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text(
                            "Preview verified. No misleading claims detected.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            GradientButton(
                                text = "Approve",
                                icon = Icons.Rounded.Check,
                                onClick = {
                                    queue.remove(entry)
                                    onShowMessage("$platform draft approved for scheduling.")
                                },
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedButton(
                                onClick = {
                                    queue.remove(entry)
                                    onShowMessage("$platform draft rejected.")
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                            ) {
                                Icon(Icons.Rounded.Close, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Reject")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ScheduleManagerScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val schedules = listOf(
        Triple("09:00 AM", "Facebook Page Post • Approved", "ACTIVE"),
        Triple("02:30 PM", "Pinterest Pin • Approved", "ACTIVE"),
        Triple("08:00 PM", "Threads Post • Approved", "PAUSED")
    )

    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = "Schedule Manager",
            subtitle = "Server-side Cloud Scheduler windows",
            showBackButton = true,
            onBackClick = onBack
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            schedules.forEach { (time, desc, status) ->
                GlassCard(onClick = { onShowMessage("Schedule slot $time selected (Cloud Scheduler in Phase 9).") }) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Rounded.Schedule, contentDescription = null, tint = AccentCyan)
                            Column {
                                Text(time, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                Text(desc, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                        }
                        StatusBadge(label = status, color = if (status == "ACTIVE") StatusGreen else StatusAmber)
                    }
                }
            }
        }
    }
}

@Composable
fun AnalyticsScreen(
    isDemoMode: Boolean,
    onToggleDemoMode: () -> Unit,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = "Analytics & ROI",
            subtitle = "Publisher & Social Campaign Insights",
            showBackButton = true,
            onBackClick = onBack
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DemoModeBanner(isDemoMode = isDemoMode, onToggleDemoMode = onToggleDemoMode)

            FuturisticLineChart(
                title = "Monthly Revenue Trajectory",
                subtitle = if (isDemoMode) "Demo Mode dataset" else "Awaiting Adsterra API connection",
                points = if (isDemoMode) {
                    listOf(
                        ChartDataPoint("W1", 110f), ChartDataPoint("W2", 145f),
                        ChartDataPoint("W3", 180f), ChartDataPoint("W4", 220f)
                    )
                } else {
                    listOf("W1", "W2", "W3", "W4").map { ChartDataPoint(it, 0f) }
                },
                lineColor = AccentCyan
            )

            FuturisticBarChart(
                title = "Platform Click Contribution",
                subtitle = if (isDemoMode) "Demo Mode clicks by platform" else "No synchronized data",
                bars = if (isDemoMode) {
                    listOf(
                        ChartDataPoint("FB", 620f),
                        ChartDataPoint("PIN", 490f),
                        ChartDataPoint("THR", 310f)
                    )
                } else {
                    listOf("FB", "PIN", "THR").map { ChartDataPoint(it, 0f) }
                }
            )

            GradientButton(
                text = "Sync Analytics Snapshot",
                onClick = { onShowMessage("Real-time analytics sync connects in Phases 5 & 10.") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun LiveActivityConsoleScreen(
    onOpenMenu: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    var platformFilter by rememberSaveable { mutableStateOf("All") }

    val logs = listOf(
        Triple("20:40:10", "Adsterra", "Waiting for secure API token configuration • DEMO MODE"),
        Triple("20:41:02", "Facebook", "OAuth integration ready for Phase 6 activation"),
        Triple("20:41:18", "Pinterest", "API v5 board sync queued for Phase 7"),
        Triple("20:41:30", "Threads", "Compliance guardrails active")
    ).filter { platformFilter == "All" || it.second == platformFilter }

    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = "Live Activity Console",
            subtitle = "Real-time Firestore telemetry stream (Phase 10)",
            showMenuButton = true,
            onMenuClick = onOpenMenu,
            onNotificationsClick = onNavigateToNotifications
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("All", "Adsterra", "Facebook", "Pinterest", "Threads").forEach { item ->
                    FilterChip(
                        selected = platformFilter == item,
                        onClick = { platformFilter = item },
                        label = { Text(item) }
                    )
                }
            }

            GlassCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Terminal, contentDescription = null, tint = StatusGreen)
                        Text("STREAM PREVIEW", style = MaterialTheme.typography.labelLarge, color = StatusGreen)
                    }
                    StatusBadge(label = "READY", color = StatusGreen)
                }
                Spacer(modifier = Modifier.height(10.dp))
                logs.forEach { (time, platform, message) ->
                    Text(
                        text = "$time [$platform] $message",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }

            OutlinedButton(
                onClick = { onShowMessage("Live Firestore snapshot listener connects in Phase 10.") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Reconnect Console Stream")
            }
        }
    }
}
