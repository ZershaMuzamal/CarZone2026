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
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
// FIXED: Using clear star import for the whole component directory folder
import com.luxury.carzone2026.component.*
import com.luxury.carzone2026.models.ServiceBooking
import com.luxury.carzone2026.storage.PreferencesManager
import com.luxury.carzone2026.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class GarageActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val storage = PreferencesManager(this)

        setContent {
            CarZoneTheme {
                var selectedService by remember { mutableStateOf("Quantum Engine Sync") }
                var selectedSlot by remember { mutableStateOf("09:00 MATRIX") }
                var isProcessing by remember { mutableStateOf(false) }
                var showSuccessModal by remember { mutableStateOf(false) }
                val coroutineScope = rememberCoroutineScope()

                val services = listOf(
                    "Quantum Engine Sync",
                    "Plasma Shield Re-core",
                    "Gravitational Alignment",
                    "Neural Link Calibration"
                )
                val slots = listOf("09:00 MATRIX", "14:00 SPECTRA", "19:00 CHRONOS")

                Box(modifier = Modifier.fillMaxSize()) {
                    NeuralBackground()

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Spacer(modifier = Modifier.height(40.dp))
                        MatrixHeader(title = "SERVICE BAY", subtitle = "NEURAL DRIVE CORRECTION")

                        Spacer(modifier = Modifier.height(32.dp))

                        // Operational Status HUD
                        CyberGlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            glowColor = NeonCyan
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(NeonCyan.copy(alpha = 0.1f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.Build, contentDescription = null, tint = NeonCyan)
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Column {
                                    Text("OPERATIONAL LOAD", style = CinematicTypography.labelSmall, color = TextTertiary)
                                    Text("LEVEL 4 CLEARANCE", style = CinematicTypography.headlineMedium, color = TextPrimary)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        Text("ARCHETYPE SELECTION", style = CinematicTypography.labelSmall, color = NeonCyan)
                        Spacer(modifier = Modifier.height(16.dp))

                        services.forEach { service ->
                            val isSelected = selectedService == service
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isSelected) NeonCyan.copy(alpha = 0.1f) else GlassSurface)
                                    .border(1.dp, if (isSelected) NeonCyan else GlassBorder, RoundedCornerShape(12.dp))
                                    .clickable { selectedService = service }
                                    .padding(20.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = service.uppercase(),
                                        style = CinematicTypography.bodyLarge,
                                        color = if (isSelected) TextPrimary else TextSecondary,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isSelected) {
                                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = NeonCyan, modifier = Modifier.size(20.dp))
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(32.dp))
                        Text("TEMPORAL ANCHOR", style = CinematicTypography.labelSmall, color = NeonCyan)
                        Spacer(modifier = Modifier.height(16.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            slots.forEach { slot ->
                                val isSelected = selectedSlot == slot
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(50.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isSelected) MetallicGold.copy(alpha = 0.15f) else Color.Transparent)
                                        .border(1.dp, if (isSelected) MetallicGold else GlassBorder, RoundedCornerShape(10.dp))
                                        .clickable { selectedSlot = slot },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(slot.split(" ")[0], style = CinematicTypography.labelSmall, color = if (isSelected) MetallicGold else TextSecondary)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(48.dp))

                        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                            if (isProcessing) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    CircularProgressIndicator(color = NeonCyan, strokeWidth = 2.dp, modifier = Modifier.size(32.dp))
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text("SYNCHRONIZING DATABASE...", style = CinematicTypography.labelSmall, color = NeonCyan)
                                }
                            } else {
                                CyberButton(
                                    text = "COMMIT BOOKING MATRIX",
                                    color = MetallicGold,
                                    modifier = Modifier.fillMaxWidth(),
                                    onClick = {
                                        coroutineScope.launch {
                                            isProcessing = true
                                            delay(2000)
                                            val booking = ServiceBooking(
                                                serviceType = selectedService,
                                                slot = selectedSlot,
                                                cost = 4500.0
                                            )
                                            storage.saveServiceBooking(booking)
                                            isProcessing = false
                                            showSuccessModal = true
                                        }
                                    }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(40.dp))
                    }

                    if (showSuccessModal) {
                        CyberModal(
                            title = "TRANSACTION LOGGED",
                            onDismiss = { showSuccessModal = false }
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "RESERVATION REGISTRY CONFIRMED",
                                    style = CinematicTypography.headlineMedium,
                                    color = MetallicGold,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = "Deployment vectors localized within persistent storage architectures. Core sync complete.",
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
    }
}