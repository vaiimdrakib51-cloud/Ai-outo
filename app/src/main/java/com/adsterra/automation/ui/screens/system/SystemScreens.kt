package com.adsterra.automation.ui.screens.system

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
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adsterra.automation.ui.components.EmptyStateCard
import com.adsterra.automation.ui.components.FuturisticTopBar
import com.adsterra.automation.ui.components.GlassCard
import com.adsterra.automation.ui.components.GradientButton
import com.adsterra.automation.ui.components.StatusBadge
import com.adsterra.automation.ui.navigation.AppRoute
import com.adsterra.automation.ui.theme.AccentCyan
import com.adsterra.automation.ui.theme.AppGradients
import com.adsterra.automation.ui.theme.StatusGreen
import com.adsterra.automation.ui.theme.TextPrimary
import com.adsterra.automation.ui.theme.TextSecondary

@Composable
fun NotificationsScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    var cleared by rememberSaveable { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = "Notifications",
            subtitle = "FCM Alerts & Automation Failures",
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
            if (cleared) {
                EmptyStateCard(
                    title = "No Unread Alerts",
                    description = "Firebase Cloud Messaging alerts and failure notices will appear here.",
                    icon = Icons.Rounded.Notifications,
                    actionLabel = "Restore Preview Alerts",
                    onAction = { cleared = false }
                )
            } else {
                GlassCard {
                    StatusBadge(label = "SYSTEM NOTICE", color = AccentCyan)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Demo Mode Active", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    Text(
                        "Connect Adsterra API and social OAuth providers to enable live alerts.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
                OutlinedButton(
                    onClick = {
                        cleared = true
                        onShowMessage("Notifications cleared.")
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Mark All as Read")
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(
    isDemoMode: Boolean,
    onToggleDemoMode: () -> Unit,
    onBack: () -> Unit,
    onNavigate: (AppRoute) -> Unit,
    onShowMessage: (String) -> Unit
) {
    var pushEnabled by rememberSaveable { mutableStateOf(true) }
    var bengaliDefault by rememberSaveable { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = "Settings",
            subtitle = "Preferences & DataStore Sync",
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
            GlassCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Demo Data Preview", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text(
                            "Show clearly labeled sample metrics when APIs are disconnected",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                    Switch(checked = isDemoMode, onCheckedChange = { onToggleDemoMode() })
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Push Failure Alerts (FCM)", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    Switch(checked = pushEnabled, onCheckedChange = { pushEnabled = it })
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Default AI Language: বাংলা", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    Switch(checked = bengaliDefault, onCheckedChange = { bengaliDefault = it })
                }
            }

            GlassCard(onClick = { onNavigate(AppRoute.SecurityCenter) }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Security, contentDescription = null, tint = StatusGreen)
                        Column {
                            Text("Security Center", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                            Text("App Check, OAuth disconnect & data deletion", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                    }
                    StatusBadge(label = "OPEN", color = AccentCyan)
                }
            }

            GradientButton(
                text = "Save Preferences",
                onClick = { onShowMessage("Preferences saved (DataStore persistence binds in Phase 3).") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun SecurityCenterScreen(
    onBack: () -> Unit,
    onSignedOut: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = "Security Center",
            subtitle = "App Check, Token Vault & Account Controls",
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
            GlassCard {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.VerifiedUser, contentDescription = null, tint = StatusGreen)
                    Column {
                        Text("Firebase App Check Active", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text("Play Integrity (release) / Debug Provider (debug)", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                StatusBadge(label = "ZERO CLIENT-SIDE SECRETS", color = StatusGreen)
            }

            GlassCard {
                Text("Session & Connected Accounts", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = { onShowMessage("All OAuth connections revoked (backend revoke in Phases 6–8).") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Disconnect All Social Accounts")
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = {
                        onShowMessage("Signed out safely.")
                        onSignedOut()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Secure Logout")
                }
                Spacer(modifier = Modifier.height(8.dp))
                GradientButton(
                    text = "Request Account & Data Deletion",
                    icon = Icons.Rounded.Delete,
                    brush = AppGradients.Danger,
                    onClick = { onShowMessage("Data deletion workflow executes via Cloud Functions in Phase 11.") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
