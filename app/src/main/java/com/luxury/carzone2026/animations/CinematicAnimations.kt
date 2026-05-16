package com.luxury.carzone2026.animations

import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.TweenSpec
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

val NeuralEasing = Easing { x ->
    val tension = 1.4f
    val t = x - 1.0f
    t * t * ((tension + 1.0f) * t + tension) + 1.0f
}

fun <T> neuralTween(duration: Int = 1000, delay: Int = 0) = 
    TweenSpec<T>(duration, delay, NeuralEasing)

val LowLevelOvershootEasing = Easing { x ->
    val tension = 1.2f
    val t = x - 1.0f
    t * t * ((tension + 1.0f) * t + tension) + 1.0f
}
