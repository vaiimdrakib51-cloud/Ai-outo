package com.adsterra.automation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = Color(0xFF070B19),
                    surface = Color(0xFF0E152B),
                    primary = Color(0xFF7C4DFF),
                    secondary = Color(0xFF2979FF),
                    onBackground = Color(0xFFF3F6FF),
                    onSurface = Color(0xFFF3F6FF)
                )
            ) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PhaseOneBootVerificationScreen()
                }
            }
        }
    }
}

@Composable
private fun PhaseOneBootVerificationScreen() {
    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF070B19),
            Color(0xFF0D132B),
            Color(0xFF070B19)
        )
    )
    val accentBorder = Brush.linearGradient(
        colors = listOf(Color(0xFF7C4DFF), Color(0xFF2979FF))
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xCC111936))
                .border(1.dp, accentBorder, RoundedCornerShape(24.dp))
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF00E676))
                )
                Text(
                    text = "PHASE 1 BUILD VERIFIED",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color(0xFF00E676),
                    fontWeight = FontWeight.SemiBold
                )
            }

            Text(
                text = stringResource(id = R.string.phase_one_title),
                style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFFF3F6FF),
                fontWeight = FontWeight.Bold
            )

            Text(
                text = stringResource(id = R.string.phase_one_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFA9B4D0)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Next: Phase 2 — Complete Futuristic UI & 18-Screen Navigation",
                style = MaterialTheme.typography.labelLarge,
                color = Color(0xFF8C9EFF)
            )
        }
    }
}
