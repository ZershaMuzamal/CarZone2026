package com.luxury.carzone2026.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luxury.carzone2026.component.NeuralBackground
import com.luxury.carzone2026.theme.*
import kotlinx.coroutines.delay

@SuppressLint("CustomSplashScreen")
class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CarZoneTheme {
                SplashContent {
                    startActivity(Intent(this, GatewayActivity::class.java))
                    finish()
                }
            }
        }
    }
}

@Composable
fun SplashContent(onComplete: () -> Unit) {
    val progress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        progress.animateTo(1f, tween(3000, easing = LinearOutSlowInEasing))
        delay(500)
        onComplete()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack),
        contentAlignment = Alignment.Center
    ) {
        NeuralBackground()

        // Background Car Glow (Simulating the taillights/silhouette from photo)
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(400.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, Color(0xFF400000).copy(alpha = 0.25f), Color.Black)
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // FIXED: Rendered the premium geometric shield logo natively using vector paths
            LocalCarZoneLogo(modifier = Modifier.scale(1.2f))

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "CARZONE",
                style = CinematicTypography.displayLarge,
                fontSize = 44.sp,
                color = TextPrimary
            )
            Text(
                text = "2 0 2 6",
                style = CinematicTypography.headlineMedium,
                fontSize = 28.sp,
                color = MetallicGold,
                letterSpacing = 20.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "NEXT GEN LUXURY AUTOMOTIVE EXPERIENCE",
                style = CinematicTypography.labelSmall,
                color = MetallicGold.copy(alpha = 0.6f),
                fontSize = 11.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(200.dp))

            Text(
                text = "PREMIUM // FUTURISTIC // INTELLIGENT",
                style = CinematicTypography.labelSmall,
                color = TextSecondary,
                fontSize = 10.sp
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Loading bar exactly like the photo
            Column(
                modifier = Modifier.width(220.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "INITIALIZING SYSTEM...",
                    style = CinematicTypography.labelSmall,
                    fontSize = 9.sp,
                    color = MetallicGold,
                    modifier = Modifier.alpha(0.7f)
                )
                Spacer(modifier = Modifier.height(14.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .background(Color.White.copy(alpha = 0.05f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(progress.value)
                            .background(PremiumGoldGradient) // FIXED: Uses the premium vector multi-stop gradient safely
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "${(progress.value * 100).toInt()}%",
                    style = CinematicTypography.labelSmall,
                    fontSize = 10.sp,
                    color = TextTertiary
                )
            }
        }
    }
}

// Custom built-in luxury vector chevron logo component to bypass file-not-found compile conflicts
@Composable
fun LocalCarZoneLogo(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(60.dp)) {
        val width = size.width
        val height = size.height

        val shieldPath = Path().apply {
            moveTo(width * 0.5f, 0f)
            lineTo(width, height * 0.25f)
            lineTo(width * 0.8f, height * 0.85f)
            lineTo(width * 0.5f, height)
            lineTo(width * 0.2f, height * 0.85f)
            lineTo(0f, height * 0.25f)
            close()
        }

        drawPath(
            path = shieldPath,
            brush = PremiumGoldGradient,
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3f)
        )

        val innerTPath = Path().apply {
            moveTo(width * 0.35f, height * 0.3f)
            lineTo(width * 0.65f, height * 0.3f)
            moveTo(width * 0.5f, height * 0.3f)
            lineTo(width * 0.5f, height * 0.75f)
        }

        drawPath(
            path = innerTPath,
            brush = PremiumGoldGradient,
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 4f)
        )
    }
}