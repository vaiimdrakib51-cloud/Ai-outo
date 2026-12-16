package com.adsterra.automation.ui.screens.integrations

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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material.icons.rounded.VpnKey
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.adsterra.automation.ui.components.DemoModeBanner
import com.adsterra.automation.ui.components.FuturisticTopBar
import com.adsterra.automation.ui.components.GlassCard
import com.adsterra.automation.ui.components.GradientButton
import com.adsterra.automation.ui.components.StatusBadge
import com.adsterra.automation.ui.navigation.AppRoute
import com.adsterra.automation.ui.theme.StatusAmber
import com.adsterra.automation.ui.theme.StatusRed
import com.adsterra.automation.ui.theme.TextPrimary
import com.adsterra.automation.ui.theme.TextSecondary

@Composable
fun AdsterraIntegrationScreen(
    isDemoMode: Boolean,
    onToggleDemoMode: () -> Unit,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    var apiTokenInput by rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = "Adsterra Integration",
            subtitle = "Official Publisher API • Server-Side Secrets",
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

            GlassCard {
                StatusBadge(label = "TOKEN NOT CONFIGURED ON BACKEND", color = StatusRed)
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    "Security Policy: Tokens are transmitted directly to Firebase Cloud Functions and never stored in APK resources or public Firestore documents.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = apiTokenInput,
                    onValueChange = { apiTokenInput = it },
                    label = { Text("Adsterra Publisher API Token") },
                    leadingIcon = { Icon(Icons.Rounded.VpnKey, contentDescription = null) },
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))
                GradientButton(
                    text = "Verify & Save to Secure Backend",
                    icon = Icons.Rounded.Sync,
                    onClick = {
                        if (apiTokenInput.isBlank()) {
                            onShowMessage("Enter your Adsterra Publisher API token first.")
                        } else {
                            onShowMessage("Backend token verification activates in Phase 5.")
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            GlassCard {
                Text("Publisher Endpoints Overview", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    "• Domains & Placements listing\n• Daily / Weekly / Monthly stats\n• Impressions, Clicks, CTR, eCPM & Revenue\n• Last sync timestamp",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }
    }
}

@Composable
fun FacebookMarketingScreen(
    onBack: () -> Unit,
    onNavigate: (AppRoute) -> Unit,
    onShowMessage: (String) -> Unit
) {
    SocialPlatformModuleScreen(
        title = "Facebook Marketing",
        subtitle = "Official Meta Graph API",
        apiSummary = "Connect authorized Facebook Pages via OAuth 2.0. Only user-approved Page posts and supported insights are permitted.",
        connectButtonText = "Connect Facebook via OAuth",
        secondaryButtonText = "Generate FB Post with AI",
        onBack = onBack,
        onConnectClick = { onShowMessage("Facebook OAuth 2.0 flow activates in Phase 6.") },
        onGenerateClick = { onNavigate(AppRoute.AiContentGenerator) }
    )
}

@Composable
fun PinterestMarketingScreen(
    onBack: () -> Unit,
    onNavigate: (AppRoute) -> Unit,
    onShowMessage: (String) -> Unit
) {
    SocialPlatformModuleScreen(
        title = "Pinterest Marketing",
        subtitle = "Official Pinterest API v5",
        apiSummary = "Authorize Pinterest boards, generate AI Pin titles, descriptions, image prompts, and publish approved Pins.",
        connectButtonText = "Connect Pinterest via OAuth",
        secondaryButtonText = "Generate Pin Content with AI",
        onBack = onBack,
        onConnectClick = { onShowMessage("Pinterest API v5 OAuth flow activates in Phase 7.") },
        onGenerateClick = { onNavigate(AppRoute.AiContentGenerator) }
    )
}

@Composable
fun ThreadsMarketingScreen(
    onBack: () -> Unit,
    onNavigate: (AppRoute) -> Unit,
    onShowMessage: (String) -> Unit
) {
    SocialPlatformModuleScreen(
        title = "Threads Marketing",
        subtitle = "Official Meta Threads API",
        apiSummary = "Authorize your Threads profile, edit AI drafts, approve posts, and publish only through supported Meta endpoints.",
        connectButtonText = "Connect Threads via OAuth",
        secondaryButtonText = "Generate Threads Post with AI",
        onBack = onBack,
        onConnectClick = { onShowMessage("Threads OAuth 2.0 flow activates in Phase 8.") },
        onGenerateClick = { onNavigate(AppRoute.AiContentGenerator) }
    )
}

@Composable
private fun SocialPlatformModuleScreen(
    title: String,
    subtitle: String,
    apiSummary: String,
    connectButtonText: String,
    secondaryButtonText: String,
    onBack: () -> Unit,
    onConnectClick: () -> Unit,
    onGenerateClick: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        FuturisticTopBar(
            title = title,
            subtitle = subtitle,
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
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    StatusBadge(label = "OAUTH DISCONNECTED", color = StatusAmber)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(apiSummary, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(modifier = Modifier.height(14.dp))
                GradientButton(
                    text = connectButtonText,
                    icon = Icons.Rounded.Link,
                    onClick = onConnectClick,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(onClick = onGenerateClick, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(secondaryButtonText)
                }
            }
        }
    }
}
