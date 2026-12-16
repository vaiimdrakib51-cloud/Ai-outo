package com.adsterra.automation.ui.screens.automation

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.StopCircle
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adsterra.automation.ui.components.FuturisticTopBar
import com.adsterra.automation.ui.components.GlassCard
import com.adsterra.automation.ui.components.GradientButton
import com.adsterra.automation.ui.components.SectionHeader
import com.adsterra.automation.ui.components.StatusBadge
import com.adsterra.automation.ui.navigation.AppRoute
import com.adsterra.automation.ui.theme.AccentCyan
import com.adsterra.automation.ui.theme.AppGradients
import com.adsterra.automation.ui.theme.StatusAmber
import com.adsterra.automation.ui.theme.StatusGreen
import com.adsterra.automation.ui.theme.StatusRed
import com.adsterra.automation.ui.theme.TextPrimary
import com.adsterra.automation.ui.theme.TextSecondary

@Composable
fun AiAutomationScreen(
    onOpenMenu: () -> Unit,
    onNavigate: (AppRoute) -> Unit,
    onShowMessage: (String) -> Unit
) {
    var masterEnabled by rememberSaveable { mutableStateOf(false) }
    var approvalMode by rememberSaveable { mutableStateOf(true) }
    var fbEnabled by rememberSaveable { mutableStateOf(true) }
    var pinEnabled by rememberSaveable { mutableStateOf(true) }
    var threadsEnabled by rememberSaveable { mutableStateOf(false) }
    var duplicateGuard by rememberSaveable { mutableStateOf(true) }
    var dailyLimit by rememberSaveable { mutableFloatStateOf(5f) }
    var emergencyStopped by rememberSaveable { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = "AI Automation Engine",
            subtitle = "Approval Mode & Controlled Auto-Pilot",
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
            GlassCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Master Automation Switch", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text(
                            if (emergencyStopped) "EMERGENCY STOP ACTIVE" else if (masterEnabled) "Engine Armed" else "Engine Paused",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (emergencyStopped) StatusRed else if (masterEnabled) StatusGreen else StatusAmber
                        )
                    }
                    Switch(
                        checked = masterEnabled && !emergencyStopped,
                        onCheckedChange = { checked ->
                            emergencyStopped = false
                            masterEnabled = checked
                            onShowMessage(if (checked) "Automation armed (server rules apply in Phase 9)." else "Automation paused.")
                        }
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                GradientButton(
                    text = "EMERGENCY STOP ALL JOBS",
                    icon = Icons.Rounded.StopCircle,
                    brush = AppGradients.Danger,
                    onClick = {
                        emergencyStopped = true
                        masterEnabled = false
                        onShowMessage("Emergency Stop triggered: all new automation jobs blocked.")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            GlassCard {
                Text("Operating Mode", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = approvalMode,
                        onClick = { approvalMode = true },
                        label = { Text("Mode A: Approval") }
                    )
                    FilterChip(
                        selected = !approvalMode,
                        onClick = { approvalMode = false },
                        label = { Text("Mode B: Auto-Pilot") }
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (approvalMode) {
                        "AI drafts enter Approval Center. Nothing publishes without your explicit tap."
                    } else {
                        "Controlled Auto-Pilot runs only user-approved templates within daily limits & schedules."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }

            GlassCard {
                Text("Platform Switches & Guardrails", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                ToggleRow("Facebook Page Publishing", fbEnabled) { fbEnabled = it }
                ToggleRow("Pinterest Pin Publishing", pinEnabled) { pinEnabled = it }
                ToggleRow("Threads Publishing", threadsEnabled) { threadsEnabled = it }
                ToggleRow("Duplicate Content Prevention", duplicateGuard) { duplicateGuard = it }

                Spacer(modifier = Modifier.height(8.dp))
                Text("Daily Task Limit: ${dailyLimit.toInt()} tasks/day", style = MaterialTheme.typography.labelLarge, color = AccentCyan)
                Slider(
                    value = dailyLimit,
                    onValueChange = { dailyLimit = it },
                    valueRange = 1f..20f,
                    steps = 18
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ToggleRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
fun AiContentGeneratorScreen(
    onOpenMenu: () -> Unit,
    onNavigateToApprovals: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    var topic by rememberSaveable { mutableStateOf("") }
    var campaignName by rememberSaveable { mutableStateOf("") }
    var audience by rememberSaveable { mutableStateOf("Tech & Mobile Users") }
    var objective by rememberSaveable { mutableStateOf("Traffic & Engagement") }
    var landingUrl by rememberSaveable { mutableStateOf("https://") }
    var selectedLanguage by rememberSaveable { mutableStateOf("English") }
    var selectedPlatform by rememberSaveable { mutableStateOf("Facebook") }

    var editableTitle by rememberSaveable { mutableStateOf("") }
    var editableCaption by rememberSaveable { mutableStateOf("") }
    var editableHashtags by rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = "AI Content Generator",
            subtitle = "Gemini Studio • English & বাংলা",
            showMenuButton = true,
            onMenuClick = onOpenMenu
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlassCard {
                Text("Campaign Brief", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Spacer(modifier = Modifier.height(10.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("English", "বাংলা").forEach { lang ->
                        FilterChip(
                            selected = selectedLanguage == lang,
                            onClick = { selectedLanguage = lang },
                            label = { Text(lang) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("Facebook", "Pinterest", "Threads").forEach { platform ->
                        FilterChip(
                            selected = selectedPlatform == platform,
                            onClick = { selectedPlatform = platform },
                            label = { Text(platform) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = topic,
                    onValueChange = { topic = it },
                    label = { Text("Topic") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = campaignName,
                    onValueChange = { campaignName = it },
                    label = { Text("Campaign Name") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = audience,
                    onValueChange = { audience = it },
                    label = { Text("Target Audience") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = objective,
                    onValueChange = { objective = it },
                    label = { Text("Marketing Objective") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = landingUrl,
                    onValueChange = { landingUrl = it },
                    label = { Text("Adsterra Landing URL") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))
                GradientButton(
                    text = "Generate Editable Draft",
                    icon = Icons.Rounded.AutoAwesome,
                    onClick = {
                        if (topic.isBlank()) {
                            onShowMessage("Please enter a topic first.")
                            return@GradientButton
                        }
                        if (selectedLanguage == "বাংলা") {
                            editableTitle = "$topic — $selectedPlatform বিশেষ গাইড"
                            editableCaption = "$audience-এর জন্য $topic নিয়ে সহজ ও কার্যকর তথ্য। বিস্তারিত জানতে লিংকে ভিজিট করুন: $landingUrl"
                            editableHashtags = "#বাংলা #মার্কেটিং #ডিজিটালটিপস"
                        } else {
                            editableTitle = "$topic: Practical Guide for $audience"
                            editableCaption = "Explore verified insights on $topic tailored for $audience ($objective). Read more: $landingUrl"
                            editableHashtags = "#Marketing #Insights #$selectedPlatform"
                        }
                        onShowMessage("Draft populated for editing (Live Gemini AI connects in Phase 4).")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            if (editableTitle.isNotBlank()) {
                GlassCard {
                    SectionHeader(title = "Editable Output Preview")
                    OutlinedTextField(
                        value = editableTitle,
                        onValueChange = { editableTitle = it },
                        label = { Text("Post Title") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = editableCaption,
                        onValueChange = { editableCaption = it },
                        label = { Text("Caption / Description") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = editableHashtags,
                        onValueChange = { editableHashtags = it },
                        label = { Text("Hashtags") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    GradientButton(
                        text = "Send to Approval Center",
                        icon = Icons.Rounded.CheckCircle,
                        onClick = {
                            onShowMessage("Queued for Approval Center review.")
                            onNavigateToApprovals()
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun CampaignManagementScreen(
    onBack: () -> Unit,
    onNavigate: (AppRoute) -> Unit,
    onShowMessage: (String) -> Unit
) {
    var campaignFilter by rememberSaveable { mutableStateOf("All") }

    val sampleCampaigns = listOf(
        Triple("Tech Review Digest", "Facebook • Approval Mode", "READY"),
        Triple("Mobile Productivity Pins", "Pinterest • Scheduled", "SCHEDULED"),
        Triple("Daily Creator Notes", "Threads • Draft", "DRAFT")
    ).filter { campaignFilter == "All" || it.second.contains(campaignFilter, ignoreCase = true) }

    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = "Campaign Management",
            subtitle = "Create, configure & route campaigns",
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
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("All", "Facebook", "Pinterest", "Threads").forEach { filter ->
                    FilterChip(
                        selected = campaignFilter == filter,
                        onClick = { campaignFilter = filter },
                        label = { Text(filter) }
                    )
                }
            }

            GradientButton(
                text = "New AI Campaign Draft",
                icon = Icons.Rounded.Add,
                onClick = { onNavigate(AppRoute.AiContentGenerator) },
                modifier = Modifier.fillMaxWidth()
            )

            sampleCampaigns.forEach { (name, meta, status) ->
                GlassCard(onClick = { onShowMessage("$name opened (Firestore sync in Phase 3).") }) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Rounded.Campaign, contentDescription = null, tint = AccentCyan)
                            Column {
                                Text(name, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                Text(meta, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                        }
                        StatusBadge(label = status, color = if (status == "READY") StatusGreen else StatusAmber)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
