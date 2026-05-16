package com.luxury.carzone2026.component

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luxury.carzone2026.theme.*
import androidx.compose.foundation.interaction.collectIsPressedAsState

@Composable
fun NeuralBackground() {
    val infiniteTransition = rememberInfiniteTransition(label = "Neural")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.1f,
        targetValue = 0.3f,
        animationSpec = infiniteRepeatable(tween(3000), RepeatMode.Reverse),
        label = "Alpha"
    )

    Box(modifier = Modifier.fillMaxSize().background(ObsidianBlack)) {
        Canvas(modifier = Modifier.fillMaxSize().alpha(alpha)) {
            val canvasWidth = size.width
            val canvasHeight = size.height
            for (i in 0..10) {
                drawLine(
                    color = NeonCyan,
                    start = Offset(0f, canvasHeight * (i / 10f)),
                    end = Offset(canvasWidth, canvasHeight * (i / 10f)),
                    strokeWidth = 1f
                )
                drawLine(
                    color = NeonCyan,
                    start = Offset(canvasWidth * (i / 10f), 0f),
                    end = Offset(canvasWidth * (i / 10f), canvasHeight),
                    strokeWidth = 1f
                )
            }
        }
    }
}

@Composable
fun CyberGlassCard(
    modifier: Modifier = Modifier,
    glowColor: Color = NeonCyan,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Brush.linearGradient(listOf(Color(0x1AFFFFFF), Color(0x05FFFFFF))))
            .border(0.5.dp, GlassBorder, RoundedCornerShape(20.dp))
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .size(60.dp)
                .blur(40.dp)
                .background(glowColor.copy(alpha = 0.15f))
        )

        Box(modifier = Modifier.padding(20.dp)) {
            content()
        }
    }
}

@Composable
fun CyberButton(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = NeonCyan,
    icon: ImageVector? = null,
    onClick: () -> Unit
) {
    val interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy),
        label = "ScaleAnimation"
    )

    Box(
        modifier = modifier
            .height(56.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .clip(RoundedCornerShape(12.dp))
            .background(Brush.horizontalGradient(listOf(color.copy(alpha = 0.12f), Color.Transparent)))
            .border(1.dp, Brush.linearGradient(listOf(color, color.copy(alpha = 0.3f))), RoundedCornerShape(12.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(10.dp))
            }
            Text(
                text = text.uppercase(),
                color = color,
                style = CinematicTypography.labelSmall,
                letterSpacing = 2.sp
            )
        }
    }
}

@Composable
fun MatrixHeader(title: String, subtitle: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = title.uppercase(),
            style = CinematicTypography.displayLarge,
            color = TextPrimary
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(4.dp).background(NeonCyan))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = subtitle.uppercase(),
                style = CinematicTypography.labelSmall,
                color = NeonCyan
            )
        }
    }
}

@Composable
fun StatusMetric(label: String, value: String, color: Color = NeonCyan) {
    Column {
        Text(label.uppercase(), style = CinematicTypography.labelSmall, color = TextTertiary)
        Text(value, style = CinematicTypography.headlineMedium, color = color)
    }
}
