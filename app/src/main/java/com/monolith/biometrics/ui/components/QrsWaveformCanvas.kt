package com.monolith.biometrics.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.monolith.biometrics.ui.theme.MonolithTokens
import kotlin.math.PI
import kotlin.math.sin

private fun qrsWave(t: Float): Float = when {
    t > 0.12f && t < 0.20f -> (sin(((t - 0.12f) / 0.08f) * PI) * 0.18).toFloat()
    t >= 0.28f && t < 0.31f -> -0.22f * ((t - 0.28f) / 0.03f)
    t >= 0.31f && t < 0.35f -> -0.22f + 1.22f * ((t - 0.31f) / 0.04f)
    t >= 0.35f && t < 0.39f -> 1.0f - 1.48f * ((t - 0.35f) / 0.04f)
    t >= 0.39f && t < 0.43f -> -0.48f + 0.48f * ((t - 0.39f) / 0.04f)
    t > 0.56f && t < 0.70f -> (sin(((t - 0.56f) / 0.14f) * PI) * 0.26).toFloat()
    else -> 0f
}

@Composable
fun QrsWaveformCanvas(
    modifier: Modifier = Modifier,
    height: Dp = 60.dp,
    elevatedRate: Boolean = false
) {
    val transition = rememberInfiniteTransition(label = "qrs")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = if (elevatedRate) 1400 else 2400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "qrsPhase"
    )

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .background(Color(0xFF060709))
            .border(1.dp, MonolithTokens.GunmetalSteel)
    ) {
        val w = size.width
        val h = size.height
        val baseLine = h * 0.62f

        // Surgical vertical grid
        val gridColor = MonolithTokens.BrushedTitanium.copy(alpha = 0.16f)
        var gx = 0f
        while (gx < w) {
            drawLine(gridColor, Offset(gx, 0f), Offset(gx, h), strokeWidth = 1f)
            gx += w / 10f
        }
        drawLine(gridColor, Offset(0f, baseLine), Offset(w, baseLine), strokeWidth = 1f)

        val cycles = if (elevatedRate) 3.1f else 2.1f
        val path = Path()
        val steps = 160
        for (i in 0..steps) {
            val x = (i / steps.toFloat()) * w
            val t = ((i / steps.toFloat()) * cycles + phase) % 1f
            val y = baseLine - qrsWave(t) * (h * 0.48f)
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }

        // Soft outer crimson glow + crisp inner core
        drawPath(path, color = MonolithTokens.PeakCrimson.copy(alpha = 0.35f), style = Stroke(width = 7f))
        drawPath(path, color = MonolithTokens.EmberCrimson, style = Stroke(width = 2.5f))
    }
}
