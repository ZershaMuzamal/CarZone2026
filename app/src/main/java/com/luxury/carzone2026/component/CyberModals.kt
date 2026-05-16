package com.luxury.carzone2026.component // <-- Kept singular to match your file structure

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.luxury.carzone2026.theme.*
import com.luxury.carzone2026.animations.LowLevelOvershootEasing
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun CyberModal(
    title: String,
    onDismiss: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    var animateIn by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        animateIn = true
    }

    Dialog(
        onDismissRequest = {
            coroutineScope.launch {
                animateIn = false
                delay(300) // Give the exit animation time to run
                onDismiss()
            }
        },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ObsidianBlack.copy(alpha = 0.85f))
                .blur(if (animateIn) 0.dp else 20.dp),
            contentAlignment = Alignment.Center
        ) {
            AnimatedVisibility(
                visible = animateIn,
                enter = fadeIn(tween(600)) + scaleIn(tween(600, easing = LowLevelOvershootEasing)),
                exit = fadeOut(tween(300)) + scaleOut(tween(300))
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .wrapContentHeight()
                        .clip(RoundedCornerShape(24.dp))
                        .background(Brush.verticalGradient(listOf(DeepSpace, ObsidianBlack)))
                        .border(1.dp, GlassBorder, RoundedCornerShape(24.dp)),
                    color = Color.Transparent
                ) {
                    Column(
                        modifier = Modifier
                            .padding(24.dp)
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Futuristic Header Accent
                        Box(
                            modifier = Modifier
                                .size(40.dp, 2.dp)
                                .background(NeonCyan)
                        )
                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = title.uppercase(),
                            style = CinematicTypography.headlineMedium,
                            color = NeonCyan,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        // Properly scoped column content injection
                        content()

                        Spacer(modifier = Modifier.height(32.dp))

                        // NOTE: Ensure CyberButton is also located in this package or properly imported!
                        CyberButton(
                            text = "TERMINATE INTERFACE",
                            color = CyberPink,
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                coroutineScope.launch {
                                    animateIn = false
                                    delay(300) // Let exit animation finish before killing the dialog composition
                                    onDismiss()
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}