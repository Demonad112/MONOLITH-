package com.monolith.biometrics.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.monolith.biometrics.ui.theme.MonolithTokens
import com.monolith.biometrics.ui.theme.chamferedPlateShape

@Composable
fun MonolithPlate(
    modifier: Modifier = Modifier,
    crimsonAccent: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = chamferedPlateShape(10.dp)
    val bgBrush = if (crimsonAccent) {
        Brush.verticalGradient(listOf(Color(0xFF1A1113), Color(0xFF0A0B0D)))
    } else {
        Brush.verticalGradient(listOf(Color(0xFF161A20), MonolithTokens.ElevatedSlate))
    }
    val borderColor = if (crimsonAccent) MonolithTokens.PeakCrimson.copy(alpha = 0.6f) else MonolithTokens.GunmetalSteel

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(bgBrush)
            .border(1.dp, borderColor, shape)
            .padding(14.dp),
        content = content
    )
}

@Composable
fun PlateKicker(left: String, right: String, rightColor: Color = MonolithTokens.SilverMuted) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = left,
            fontFamily = FontFamily.Monospace,
            fontSize = 10.sp,
            letterSpacing = 1.2.sp,
            color = MonolithTokens.SilverMuted
        )
        Text(
            text = right,
            fontFamily = FontFamily.Monospace,
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 1.0.sp,
            color = rightColor
        )
    }
}

@Composable
fun CrimsonThresholdBar(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(2.dp)
            .background(
                Brush.horizontalGradient(
                    listOf(
                        Color.Transparent,
                        MonolithTokens.PeakCrimson,
                        MonolithTokens.EmberCrimson,
                        MonolithTokens.PeakCrimson,
                        Color.Transparent
                    )
                )
            )
    )
}
