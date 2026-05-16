package com.luxury.carzone2026.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember // FIXED: Added missing import for remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luxury.carzone2026.component.*
import com.luxury.carzone2026.storage.PreferencesManager
import com.luxury.carzone2026.theme.*

class ProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val storage = PreferencesManager(this)

        setContent {
            CarZoneTheme {
                val purchaseHistory = storage.getPurchaseHistory()
                val serviceHistory = storage.getServiceHistory()
                val latestConfig = storage.getCurrentConfiguration()

                val context = LocalContext.current
                val profileCarResId = remember(latestConfig) {
                    val nameId = latestConfig.getDrawableResourceName()
                    val id = context.resources.getIdentifier(nameId, "drawable", context.packageName)
                    if (id != 0) id else context.resources.getIdentifier("logo", "drawable", context.packageName)
                }

                Box(modifier = Modifier.fillMaxSize()) {
                    NeuralBackground()

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Spacer(modifier = Modifier.height(40.dp))
                        MatrixHeader(title = "USER ARCHIVE", subtitle = "NEURAL IDENTITY & METRICS")

                        Spacer(modifier = Modifier.height(32.dp))

                        // Identity Card
                        CyberGlassCard(modifier = Modifier.fillMaxWidth(), glowColor = NeonCyan) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(60.dp)
                                        .clip(RoundedCornerShape(30.dp))
                                        .background(CyanPulseGradient),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.VerifiedUser,
                                        contentDescription = null,
                                        tint = ObsidianBlack,
                                        modifier = Modifier.size(30.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(20.dp))
                                Column {
                                    Text("ELITE OPERATOR", style = CinematicTypography.labelSmall, color = NeonCyan)
                                    Text("CX-2026-ALPHA", style = CinematicTypography.headlineMedium, color = TextPrimary)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // High-Fidelity Active Asset Card Display Window
                        Text("ACTIVE SECURED ASSET VECTOR", style = CinematicTypography.labelSmall, color = TextTertiary)
                        Spacer(modifier = Modifier.height(12.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .border(1.dp, GlassBorder, RoundedCornerShape(16.dp))
                        ) {
                            Image(
                                painter = painterResource(id = profileCarResId),
                                contentDescription = "Active Config Asset View",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Text("ACTIVE CORE CONFIGURATION", style = CinematicTypography.labelSmall, color = TextTertiary)
                        Spacer(modifier = Modifier.height(12.dp))

                        CyberGlassCard(modifier = Modifier.fillMaxWidth()) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                ConfigMetric("BRAND ARCHETYPE", latestConfig.brand)
                                ConfigMetric("COLOR SPECTRUM", latestConfig.colorName)
                                ConfigMetric("CHASSIS FRAME", latestConfig.bodyStyle)
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            MetricCard(
                                label = "TRANSACTIONS",
                                value = "${purchaseHistory.size}",
                                unit = "UNITS",
                                color = MetallicGold,
                                icon = Icons.Default.Leaderboard,
                                modifier = Modifier.weight(1f)
                            )
                            MetricCard(
                                label = "MAINTENANCE",
                                value = "${serviceHistory.size}",
                                unit = "CYCLES",
                                color = CyberPink,
                                icon = Icons.Default.History,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        Text("SECURE ALLOCATION JOURNAL", style = CinematicTypography.labelSmall, color = NeonCyan)
                        Spacer(modifier = Modifier.height(16.dp))

                        if (purchaseHistory.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(100.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color.White.copy(alpha = 0.03f))
                                    .border(1.dp, GlassBorder, RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("NO ARCHIVED ENTRIES DETECTED", style = CinematicTypography.labelSmall, color = TextTertiary)
                            }
                        } else {
                            purchaseHistory.forEach { item ->
                                JournalEntry(item.brand, item.bodyStyle, item.timestamp)
                            }
                        }

                        Spacer(modifier = Modifier.height(40.dp))
                    }
                }
            }
        }
    }
}

// FIXED: Re-added the missing helper composables at the bottom of the file
@Composable
fun ConfigMetric(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = CinematicTypography.labelSmall, color = TextTertiary)
        Text(value.uppercase(), style = CinematicTypography.labelSmall, color = TextPrimary)
    }
}

@Composable
fun MetricCard(
    label: String,
    value: String,
    unit: String,
    color: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier
) {
    CyberGlassCard(modifier = modifier, glowColor = color) {
        Column {
            Icon(icon, contentDescription = null, tint = color.copy(alpha = 0.5f), modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(12.dp))
            Text(label, style = CinematicTypography.labelSmall, color = TextTertiary)
            Row(verticalAlignment = Alignment.Bottom) {
                Text(value, style = CinematicTypography.displayLarge, color = color, fontSize = 28.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text(unit, style = CinematicTypography.labelSmall, color = color.copy(alpha = 0.7f), modifier = Modifier.padding(bottom = 6.dp))
            }
        }
    }
}

@Composable
fun JournalEntry(brand: String, style: String, timestamp: Long) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White.copy(alpha = 0.03f))
            .border(0.5.dp, GlassBorder, RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(2.dp, 20.dp).background(NeonCyan))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text("LOG_ENTRY_${timestamp % 10000}", style = CinematicTypography.labelSmall, color = NeonCyan)
                Text("$brand // $style", style = CinematicTypography.bodyLarge, color = TextPrimary)
            }
        }
    }
}