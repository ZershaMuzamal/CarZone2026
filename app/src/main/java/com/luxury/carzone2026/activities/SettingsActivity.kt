package com.luxury.carzone2026.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luxury.carzone2026.component.*
import com.luxury.carzone2026.models.UserPreferences
import com.luxury.carzone2026.storage.PreferencesManager
import com.luxury.carzone2026.theme.*

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val storage = PreferencesManager(this)

        setContent {
            CarZoneTheme {
                val currentPrefs = remember { storage.getUserPreferences() }

                var defaultBrand by remember { mutableStateOf(currentPrefs.defaultBrand) }
                var cyberGlow by remember { mutableStateOf(currentPrefs.cyberGlowEnabled) }
                var soundEnabled by remember { mutableStateOf(currentPrefs.soundEnabled) }
                var showSaveModal by remember { mutableStateOf(false) }

                Box(modifier = Modifier.fillMaxSize()) {
                    NeuralBackground()

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Spacer(modifier = Modifier.height(40.dp))
                        MatrixHeader(title = "CORE SETTINGS", subtitle = "PERSISTENT PREFERENCE ENGINE")

                        Spacer(modifier = Modifier.height(32.dp))

                        // Hardware Status HUD
                        CyberGlassCard(modifier = Modifier.fillMaxWidth()) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Memory, contentDescription = null, tint = NeonCyan)
                                Spacer(modifier = Modifier.width(16.dp))
                                Column {
                                    Text("LOCAL STORAGE NODE", style = CinematicTypography.labelSmall, color = TextTertiary)
                                    Text("ENCRYPTED & SYNCED", style = CinematicTypography.headlineMedium, color = TextPrimary)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        Text("INITIALIZATION BRAND", style = CinematicTypography.labelSmall, color = NeonCyan)
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            listOf("Ferrari", "BMW", "Tesla").forEach { b ->
                                val isSelected = defaultBrand == b
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isSelected) NeonCyan.copy(0.15f) else GlassSurface)
                                        .border(1.dp, if (isSelected) NeonCyan else GlassBorder, RoundedCornerShape(10.dp))
                                        .clickable { defaultBrand = b },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(b, style = CinematicTypography.labelSmall, color = if (isSelected) TextPrimary else TextSecondary)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(40.dp))
                        Text("ENVIRONMENT OVERRIDES", style = CinematicTypography.labelSmall, color = NeonCyan)
                        Spacer(modifier = Modifier.height(16.dp))

                        SettingsToggle(
                            title = "CYBER GLOW ENVIRONMENT",
                            description = "Enable real-time shader glow & neural scan line projections.",
                            checked = cyberGlow,
                            onCheckedChange = { cyberGlow = it }
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        SettingsToggle(
                            title = "SONIC BEACON FEEDBACK",
                            description = "Initialize haptic and acoustic confirmation sequences.",
                            checked = soundEnabled,
                            onCheckedChange = { soundEnabled = it }
                        )

                        Spacer(modifier = Modifier.height(60.dp))

                        CyberButton(
                            text = "COMMIT CORE METRICS",
                            icon = Icons.Default.Save,
                            color = NeonCyan,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            val updated = UserPreferences(
                                defaultBrand = defaultBrand,
                                cyberGlowEnabled = cyberGlow,
                                soundEnabled = soundEnabled
                            )
                            storage.saveUserPreferences(updated)
                            showSaveModal = true
                        }

                        Spacer(modifier = Modifier.height(40.dp))
                    }
                }

                if (showSaveModal) {
                    CyberModal(
                        title = "REGISTRY UPDATED",
                        onDismiss = { showSaveModal = false }
                    ) {
                        Text(
                            "CORE PREFERENCES COMMITTED",
                            style = CinematicTypography.headlineMedium,
                            color = NeonCyan,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "Localized memory vectors have been successfully calibrated with new operational parameters.",
                            style = CinematicTypography.bodyLarge,
                            color = TextSecondary,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsToggle(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    CyberGlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = CinematicTypography.bodyLarge, color = TextPrimary)
                Text(description, style = CinematicTypography.labelSmall, color = TextTertiary, lineHeight = 16.sp)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = NeonCyan,
                    checkedTrackColor = NeonCyan.copy(alpha = 0.3f),
                    uncheckedThumbColor = TextTertiary,
                    uncheckedTrackColor = Color.Transparent,
                    uncheckedBorderColor = GlassBorder
                )
            )
        }
    }
}
