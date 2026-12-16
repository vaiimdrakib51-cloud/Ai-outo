package com.adsterra.automation.ui.screens.dashboard

import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.adsterra.automation.ui.components.ChartDataPoint
import com.adsterra.automation.ui.components.DemoModeBanner
import com.adsterra.automation.ui.components.FuturisticBarChart
import com.adsterra.automation.ui.components.FuturisticLineChart
import com.adsterra.automation.ui.components.FuturisticTopBar
import com.adsterra.automation.ui.components.GlassCard
import com.adsterra.automation.ui.components.MetricTile
import com.adsterra.automation.ui.components.PerformanceBreakdownCard
import com.adsterra.automation.ui.components.SectionHeader
import com.adsterra.automation.ui.components.StatusBadge
import com.adsterra.automation.ui.navigation.AppRoute
import com.adsterra.automation.ui.theme.AccentBlue
import com.adsterra.automation.ui.theme.AccentCyan
import com.adsterra.automation.ui.theme.AccentPurple
import com.adsterra.automation.ui.theme.StatusAmber
import com.adsterra.automation.ui.theme.StatusGreen
import com.adsterra.automation.ui.theme.StatusRed
import com.adsterra.automation.ui.theme.TextSecondary

@Composable
fun DashboardScreen(
    isDemoMode: Boolean,
    onToggleDemoMode: () -> Unit,
    onOpenMenu: () -> Unit,
    onNavigate: (AppRoute) -> Unit
) {
    var selectedPeriod by rememberSaveable { mutableIntStateOf(0) }
    val periods = listOf("Daily", "Weekly", "Monthly")

    val revenueChartPoints = when {
        !isDemoMode -> listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun").map { ChartDataPoint(it, 0f) }
        selectedPeriod == 0 -> listOf(
            ChartDataPoint("04h", 3.2f), ChartDataPoint("08h", 6.8f), ChartDataPoint("12h", 11.4f),
            ChartDataPoint("16h", 15.1f), ChartDataPoint("20h", 19.6f), ChartDataPoint("24h", 24.8f)
        )
        selectedPeriod == 1 -> listOf(
            ChartDataPoint("Mon", 18.2f), ChartDataPoint("Tue", 22.4f), ChartDataPoint("Wed", 19.8f),
            ChartDataPoint("Thu", 27.1f), ChartDataPoint("Fri", 31.5f), ChartDataPoint("Sat", 28.4f),
            ChartDataPoint("Sun", 34.2f)
        )
        else -> listOf(
            ChartDataPoint("W1", 124f), ChartDataPoint("W2", 148f), ChartDataPoint("W3", 172f),
            ChartDataPoint("W4", 215f)
        )
    }

    val trafficBars = if (isDemoMode) {
        listOf(
            ChartDataPoint("Mon", 12.4f), ChartDataPoint("Tue", 16.1f), ChartDataPoint("Wed", 14.8f),
            ChartDataPoint("Thu", 19.5f), ChartDataPoint("Fri", 23.2f), ChartDataPoint("Sat", 20.4f),
            ChartDataPoint("Sun", 25.0f)
        )
    } else {
        listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun").map { ChartDataPoint(it, 0f) }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = "Command Dashboard",
            subtitle = if (isDemoMode) "Demo Mode Active • Real APIs connect in Phases 5–8" else "Live API Mode • Connect integrations",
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
            DemoModeBanner(isDemoMode = isDemoMode, onToggleDemoMode = onToggleDemoMode)

            GlassCard(onClick = { onNavigate(AppRoute.AdsterraIntegration) }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    StatusBadge(
                        label = if (isDemoMode) "ADSTERRA: DEMO" else "ADSTERRA: NOT CONNECTED",
                        color = if (isDemoMode) StatusAmber else StatusRed
                    )
                    StatusBadge(
                        label = "AUTO-PILOT: PAUSED",
                        color = StatusAmber
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Tap to configure Adsterra Publisher Token (stored on secure backend).",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }

            SectionHeader(
                title = "Publisher Telemetry",
                actionText = "Full Analytics",
                onActionClick = { onNavigate(AppRoute.Analytics) }
            )

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricTile(
                    title = "Daily Revenue",
                    value = if (isDemoMode) "$24.80 (Demo)" else "$0.00",
                    subtitle = if (isDemoMode) "Demo sample" else "API not connected",
                    icon = Icons.Rounded.MonetizationOn,
                    accentColor = StatusGreen,
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(AppRoute.AdsterraIntegration) }
                )
                MetricTile(
                    title = "Impressions",
                    value = if (isDemoMode) "48,210" else "0",
                    subtitle = if (isDemoMode) "Demo traffic" else "Awaiting sync",
                    icon = Icons.Rounded.Visibility,
                    accentColor = AccentCyan,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricTile(
                    title = "Total Clicks",
                    value = if (isDemoMode) "1,420" else "0",
                    subtitle = if (isDemoMode) "CTR 2.95% (Demo)" else "CTR --",
                    icon = Icons.Rounded.TrendingUp,
                    accentColor = AccentBlue,
                    modifier = Modifier.weight(1f)
                )
                MetricTile(
                    title = "eCPM",
                    value = if (isDemoMode) "$0.51" else "$0.00",
                    subtitle = if (isDemoMode) "Demo CPM" else "Awaiting API",
                    icon = Icons.Rounded.Analytics,
                    accentColor = AccentPurple,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricTile(
                    title = "FB Campaigns",
                    value = if (isDemoMode) "4" else "0",
                    subtitle = "Meta Graph API",
                    icon = Icons.Rounded.Share,
                    accentColor = AccentBlue,
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(AppRoute.FacebookMarketing) }
                )
                MetricTile(
                    title = "Pinterest Pins",
                    value = if (isDemoMode) "12" else "0",
                    subtitle = "API v5",
                    icon = Icons.Rounded.PushPin,
                    accentColor = StatusRed,
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(AppRoute.PinterestMarketing) }
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricTile(
                    title = "Threads Posts",
                    value = if (isDemoMode) "7" else "0",
                    subtitle = "Threads API",
                    icon = Icons.Rounded.Forum,
                    accentColor = AccentCyan,
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(AppRoute.ThreadsMarketing) }
                )
                MetricTile(
                    title = "Pending Approvals",
                    value = if (isDemoMode) "3" else "0",
                    subtitle = "Review queue",
                    icon = Icons.Rounded.CheckCircle,
                    accentColor = StatusAmber,
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(AppRoute.ApprovalCenter) }
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricTile(
                    title = "Successful Tasks",
                    value = if (isDemoMode) "29" else "0",
                    subtitle = "Completed jobs",
                    icon = Icons.Rounded.CloudDone,
                    accentColor = StatusGreen,
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(AppRoute.LiveActivityConsole) }
                )
                MetricTile(
                    title = "Failed Tasks",
                    value = if (isDemoMode) "1" else "0",
                    subtitle = "Inspect console",
                    icon = if (isDemoMode) Icons.Rounded.ErrorOutline else Icons.Rounded.CloudOff,
                    accentColor = StatusRed,
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(AppRoute.LiveActivityConsole) }
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                periods.forEachIndexed { idx, label ->
                    FilterChip(
                        selected = selectedPeriod == idx,
                        onClick = { selectedPeriod = idx },
                        label = { Text(label) }
                    )
                }
            }

            FuturisticLineChart(
                title = "${periods[selectedPeriod]} Revenue Trend",
                subtitle = if (isDemoMode) "Clearly labeled DEMO preview earnings" else "Connect Adsterra API to stream real figures",
                points = revenueChartPoints,
                lineColor = StatusGreen
            )

            FuturisticBarChart(
                title = "Impressions & Clicks Velocity",
                subtitle = if (isDemoMode) "Demo 7-day social traffic distribution" else "No synchronized traffic yet",
                bars = trafficBars
            )

            PerformanceBreakdownCard(
                title = "Campaign Performance (Demo Breakdown)",
                items = if (isDemoMode) {
                    listOf(
                        "Facebook Tech Insights" to 0.78f,
                        "Pinterest Infographics" to 0.64f,
                        "Threads Daily Updates" to 0.52f
                    )
                } else {
                    listOf(
                        "Facebook Tech Insights" to 0f,
                        "Pinterest Infographics" to 0f,
                        "Threads Daily Updates" to 0f
                    )
                }
            )

            SectionHeader(title = "Quick Module Launchpad")

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickActionCard("AI Writer", Icons.Rounded.AutoAwesome) { onNavigate(AppRoute.AiContentGenerator) }
                QuickActionCard("Campaigns", Icons.Rounded.Campaign) { onNavigate(AppRoute.CampaignManagement) }
                QuickActionCard("Schedules", Icons.Rounded.Schedule) { onNavigate(AppRoute.ScheduleManager) }
                QuickActionCard("Auto-Pilot", Icons.Rounded.RocketLaunch) { onNavigate(AppRoute.AiAutomation) }
                QuickActionCard("Adsterra", Icons.Rounded.MonetizationOn) { onNavigate(AppRoute.AdsterraIntegration) }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun QuickActionCard(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    GlassCard(
        modifier = Modifier.width(126.dp),
        onClick = onClick
    ) {
        Icon(icon, contentDescription = label, tint = AccentCyan)
        Spacer(modifier = Modifier.height(8.dp))
        Text(label, style = MaterialTheme.typography.labelLarge)
    }
}
