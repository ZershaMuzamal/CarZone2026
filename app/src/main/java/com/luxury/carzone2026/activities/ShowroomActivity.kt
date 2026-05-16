package com.luxury.carzone2026.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luxury.carzone2026.component.*
import com.luxury.carzone2026.models.CarConfig
import com.luxury.carzone2026.storage.PreferencesManager
import com.luxury.carzone2026.theme.*

class ShowroomActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val storage = PreferencesManager(this)
        val defaultPrefs = storage.getUserPreferences()

        setContent {
            CarZoneTheme {
                // State Registries synced with your high-fidelity asset blueprint names
                var selectedBrand by remember { mutableStateOf(defaultPrefs.defaultBrand) }
                var selectedColorName by remember { mutableStateOf("Red") } // Synced to generate exact filename stems
                var selectedColorHex by remember { mutableStateOf("#FF0055") }
                var selectedStyle by remember { mutableStateOf("Sport") } // Capitalized to cleanly map to loop choices
                var showTransactionModal by remember { mutableStateOf(false) }

                val brands = listOf("Ferrari", "BMW", "Tesla")
                val colors = listOf(
                    "Red" to "#FF0055",
                    "Black" to "#050608",
                    "White" to "#F5F5F7"
                )
                val styles = listOf("Sport", "Luxury", "Suv")

                // 1. Creative Calculator Engine: Maps qualitative variations to dynamic prices
                val computedValuation = remember(selectedBrand, selectedStyle) {
                    val basePrice = when (selectedBrand.uppercase()) {
                        "Ferrari" -> 2450000.0   // Ferrari-level value
                        "BMW" -> 1850000.0  // BMW-level value
                        "Tesla" -> 1200000.0 // Tesla-level value
                        else -> 1000000.0
                    }
                    val styleMultiplier = when (selectedStyle) {
                        "Sport" -> 1.2
                        "Luxury" -> 1.5
                        "Suv" -> 1.0
                        else -> 1.0
                    }
                    basePrice * styleMultiplier
                }

                // 2. Synthesizer Vector Name Generator
                val computedConfigName = remember(selectedBrand, selectedColorName, selectedStyle) {
                    val brandKey = when (selectedBrand.uppercase()) {
                        "APEX" -> "ferrari"
                        "KRONOS" -> "bmw"
                        "SPECTRA" -> "tesla"
                        else -> "ferrari"
                    }
                    "${brandKey}_${selectedColorName.lowercase()}_${selectedStyle.lowercase()}"
                }

                // 3. Dynamic Resource Allocation Lookup Pipeline
                val context = LocalContext.current
                val carImageResId = remember(computedConfigName) {
                    val resId = context.resources.getIdentifier(computedConfigName, "drawable", context.packageName)
                    if (resId != 0) resId else context.resources.getIdentifier("logo", "drawable", context.packageName)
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
                        MatrixHeader(title = "SHOWROOM LAB", subtitle = "CHASSIS SYNTHESIS CONFIGURATOR")

                        Spacer(modifier = Modifier.height(32.dp))

                        // Dynamic Immersive Frame Display Window (Exactly like the photo structure)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp)
                                .clip(RoundedCornerShape(24.dp))
                                .background(Brush.verticalGradient(listOf(DeepSpace, ObsidianBlack)))
                                .border(1.dp, GlassBorder, RoundedCornerShape(24.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            AnimatedContent(
                                targetState = carImageResId,
                                transitionSpec = { fadeIn(tween(500)) togetherWith fadeOut(tween(500)) },
                                label = "VehicleLiveRenderSync"
                            ) { targetRes ->
                                Image(
                                    painter = painterResource(id = targetRes),
                                    contentDescription = "Neural Link Asset Render View",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Text(
                            text = "${selectedBrand.uppercase()} // ${selectedStyle.uppercase()}",
                            style = CinematicTypography.headlineMedium,
                            color = TextPrimary,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(32.dp))

                        // Core Selector Arrays (Input Parameters)
                        Text("ORIGIN ARCHETYPE", style = CinematicTypography.labelSmall, color = NeonCyan)
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            brands.forEach { brand ->
                                val isSelected = selectedBrand == brand
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isSelected) NeonCyan.copy(alpha = 0.15f) else GlassSurface)
                                        .border(1.dp, if (isSelected) NeonCyan else GlassBorder, RoundedCornerShape(10.dp))
                                        .clickable { selectedBrand = brand },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(brand, style = CinematicTypography.labelSmall, color = if (isSelected) TextPrimary else TextSecondary)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(32.dp))
                        Text("COLOR SPECTRUM", style = CinematicTypography.labelSmall, color = NeonCyan)
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            colors.forEach { (name, hex) ->
                                val isSelected = selectedColorName == name
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(Color(android.graphics.Color.parseColor(hex)))
                                        .border(2.dp, if (isSelected) TextPrimary else Color.Transparent, CircleShape)
                                        .clickable {
                                            selectedColorName = name
                                            selectedColorHex = hex
                                        }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(32.dp))
                        Text("FRAME GEOMETRY MATRIX", style = CinematicTypography.labelSmall, color = NeonCyan)
                        Spacer(modifier = Modifier.height(12.dp))
                        styles.forEach { style ->
                            val isSelected = selectedStyle == style
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isSelected) Color.White.copy(alpha = 0.05f) else Color.Transparent)
                                    .border(1.dp, if (isSelected) TextPrimary else GlassBorder, RoundedCornerShape(12.dp))
                                    .clickable { selectedStyle = style }
                                    .padding(16.dp)
                            ) {
                                Text(style.uppercase(), style = CinematicTypography.bodyLarge, color = if (isSelected) TextPrimary else TextSecondary)
                            }
                        }

                        Spacer(modifier = Modifier.height(40.dp))

                        // Dynamic Evaluation Output Card (The Calculator Result Display)
                        CyberGlassCard(modifier = Modifier.fillMaxWidth(), glowColor = MetallicGold) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.FlashOn, contentDescription = null, tint = MetallicGold)
                                Spacer(modifier = Modifier.width(16.dp))
                                Column {
                                    Text("SYNTHESIZED ASSET VALUATION", style = CinematicTypography.labelSmall, color = TextTertiary)
                                    Text(
                                        text = "${String.format("%,.0f", computedValuation)} CREDITS",
                                        style = CinematicTypography.headlineMedium,
                                        color = MetallicGold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        CyberButton(
                            text = "COMMIT TO LOG MATRIX",
                            color = NeonCyan,
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                val finalizedConfig = CarConfig(
                                    brand = selectedBrand,
                                    colorName = selectedColorName,
                                    colorHex = selectedColorHex,
                                    bodyStyle = selectedStyle,
                                    price = computedValuation
                                )
                                storage.saveCurrentConfiguration(finalizedConfig)
                                showTransactionModal = true
                            }
                        )

                        Spacer(modifier = Modifier.height(40.dp))
                    }
                }

                if (showTransactionModal) {
                    CyberModal(
                        title = "ALLOCATION LOGGED",
                        onDismiss = { showTransactionModal = false }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Your synthesized chassis configuration has been successfully compiled into the localized binary persistent matrix.",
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