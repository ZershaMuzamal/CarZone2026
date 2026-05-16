package com.luxury.carzone2026.activities

import android.content.Intent
import android.os.Bundle
import com.luxury.carzone2026.component.*
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.HelpOutline // Added a premium sharp tech outline icon
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luxury.carzone2026.theme.*

class GatewayActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CarZoneTheme {
                var showHelpModal by remember { mutableStateOf(false) }
                var showWelcomeInstructions by remember { mutableStateOf(false) }

                LaunchedEffect(Unit) {
                    showWelcomeInstructions = true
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

                        // Neural HUD Indicators Layout Panel
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            StatusMetric("System Status", "OPTIMAL", NeonCyan)

                            // FIXED: Added a sleek minimal shortcut button on the right top parameter
                            Column(horizontalAlignment = Alignment.End) {
                                StatusMetric("Neural Link", "ACTIVE", MetallicGold)
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(Color.White.copy(alpha = 0.03f))
                                        .border(0.5.dp, GlassBorder, RoundedCornerShape(6.dp))
                                        .clickable { showWelcomeInstructions = true }
                                        .padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.HelpOutline,
                                        contentDescription = "User Guide",
                                        tint = MetallicGold,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "USER GUIDE",
                                        style = CinematicTypography.labelSmall,
                                        fontSize = 9.sp,
                                        color = MetallicGold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        MatrixHeader(
                            title = "COMMAND GATEWAY",
                            subtitle = "SELECT OPERATIONAL MODULE"
                        )

                        Spacer(modifier = Modifier.height(32.dp))

                        // Visual Module 01: Showroom with Graphic Mapping
                        LuxuryModuleCard(
                            title = "HYPERCAR SHOWROOM",
                            description = "Access luxury AI configurator labs and specifications.",
                            color = NeonCyan,
                            imageName = "ferrari_red_sport",
                            onClick = { startActivity(Intent(this@GatewayActivity, ShowroomActivity::class.java)) }
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Visual Module 02: Garage with Graphic Mapping
                        LuxuryModuleCard(
                            title = "SERVICE BAY MATRIX",
                            description = "Book real-time drive-core syncs and diagnostics.",
                            color = MetallicGold,
                            imageName = "bmw_black_luxury",
                            onClick = { startActivity(Intent(this@GatewayActivity, GarageActivity::class.java)) }
                        )

                        Spacer(modifier = Modifier.height(32.dp))

                        // Quick Navigation HUD
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CyberButton(
                                text = "PROFILE",
                                icon = Icons.Default.Person,
                                modifier = Modifier.weight(1f),
                                onClick = { startActivity(Intent(this@GatewayActivity, ProfileActivity::class.java)) }
                            )
                            CyberButton(
                                text = "SETTINGS",
                                icon = Icons.Default.Settings,
                                modifier = Modifier.weight(1f),
                                onClick = { startActivity(Intent(this@GatewayActivity, SettingsActivity::class.java)) }
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        CyberButton(
                            text = "SYSTEM ARCHIVE ACCESS",
                            icon = Icons.Default.Info,
                            color = CyberPink,
                            modifier = Modifier.fillMaxWidth(),
                            onClick = { showHelpModal = true }
                        )

                        Spacer(modifier = Modifier.height(40.dp))
                    }
                }

                // WELCOME POPUP MODAL: Triggers on app launch AND via the new USER GUIDE shortcut button
                if (showWelcomeInstructions) {
                    CyberModal(
                        title = "INTERFACE USER GUIDE",
                        onDismiss = { showWelcomeInstructions = false }
                    ) {
                        HelpSection(
                            title = "CORE CONFIGURATOR LAB",
                            body = "Navigate to the showroom to generate dynamic chassis metrics. Your qualitative design choices dynamically simulate asset value in real-time."
                        )
                        HelpSection(
                            title = "PERSISTENT BAY REGISTRY",
                            body = "Schedule performance synchronizations inside the maintenance grid. App vectors securely commit data values to persistent device cache slots."
                        )
                        HelpSection(
                            title = "SYSTEM INITIALIZATION",
                            body = "Modify system parameters to toggle structural ecosystem overlay layouts and haptic beacon sequences instantly."
                        )
                    }
                }

                // MANUAL HELP POPUP MODAL: Triggers when clicking System Archive Access button
                if (showHelpModal) {
                    CyberModal(
                        title = "SYSTEM ASSISTANCE ARCHIVE",
                        onDismiss = { showHelpModal = false }
                    ) {
                        HelpSection(
                            title = "SHOWROOM INTERFACE",
                            body = "Customize elite chassis vectors and map glowing energy grids through the neural configurator."
                        )
                        HelpSection(
                            title = "SERVICE ENGINE",
                            body = "Reserve structural optimization timeframes stored within persistent system registries."
                        )
                        HelpSection(
                            title = "CORE DATASTORE",
                            body = "Global environment variables are cached to auto-initialize operational matrices."
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LuxuryModuleCard(
    title: String,
    description: String,
    color: Color,
    imageName: String,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val imageResId = remember(imageName) {
        val resId = context.resources.getIdentifier(imageName, "drawable", context.packageName)
        if (resId != 0) resId else context.resources.getIdentifier("logo", "drawable", context.packageName)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp, GlassBorder, RoundedCornerShape(20.dp))
            .clickable { onClick() }
    ) {
        Image(
            painter = painterResource(id = imageResId),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color.Transparent, ObsidianBlack.copy(alpha = 0.85f))))
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp)
        ) {
            Text(text = title, style = CinematicTypography.headlineMedium, color = color)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = description, style = CinematicTypography.bodyLarge, color = TextSecondary, fontSize = 13.sp)
        }
    }
}

@Composable
fun HelpSection(title: String, body: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(title, style = CinematicTypography.labelSmall, color = NeonCyan)
        Spacer(modifier = Modifier.height(4.dp))
        Text(body, style = CinematicTypography.bodyLarge, color = TextSecondary)
    }
}