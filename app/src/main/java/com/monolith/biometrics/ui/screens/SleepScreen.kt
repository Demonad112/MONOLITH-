package com.monolith.biometrics.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.monolith.biometrics.model.MonolithUiState
import com.monolith.biometrics.ui.components.MonolithPlate
import com.monolith.biometrics.ui.components.PlateKicker
import com.monolith.biometrics.ui.theme.MonolithTokens

@Composable
fun SleepScreen(
    state: MonolithUiState,
    onToggleAlarm: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MonolithPlate {
            PlateKicker("// SLEEP ARCHITECTURE", "23:12 → 06:54", MonolithTokens.MachinedSilver)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column {
                    Text(
                        text = state.sleepDuration,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = MonolithTokens.SilverBright
                    )
                    Text(
                        text = "NEED 8h 15m · DEBT ${state.sleepDebt}",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        color = MonolithTokens.SilverMuted
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = state.sleepEfficiency,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (state.strictObsidian) MonolithTokens.MachinedSilver else MonolithTokens.OptimalGreen
                    )
                    Text(
                        text = "EFFICIENCY",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 9.5.sp,
                        color = MonolithTokens.SilverMuted
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Hypnogram trace
            val levels = listOf(0, 2, 3, 2, 1, 3, 2, 0, 2, 1, 3, 1, 2)
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(96.dp)
                    .background(Color(0xFF060709))
                    .border(1.dp, MonolithTokens.GunmetalSteel)
                    .padding(6.dp)
            ) {
                val segW = size.width / levels.size
                val yStops = listOf(0.15f, 0.40f, 0.65f, 0.88f).map { it * size.height }
                levels.forEachIndexed { idx, lvl ->
                    val color = when (lvl) {
                        0 -> MonolithTokens.EmberCrimson
                        1 -> MonolithTokens.RemSlate
                        2 -> MonolithTokens.BrushedTitanium
                        else -> MonolithTokens.MachinedSilver
                    }
                    drawRect(
                        color = color,
                        topLeft = Offset(idx * segW + 2f, yStops[lvl] - 7f),
                        size = Size(segW - 4f, 14f)
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Stage Breakdown
            state.sleepStages.forEach { stage ->
                val fillCol = when {
                    stage.isAlert -> MonolithTokens.EmberCrimson
                    stage.name == "DEEP" -> MonolithTokens.MachinedSilver
                    stage.name == "REM" -> MonolithTokens.RemSlate
                    else -> MonolithTokens.BrushedTitanium
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stage.name,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        color = fillCol,
                        modifier = Modifier.width(56.dp)
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(7.dp)
                            .background(Color(0xFF14181D))
                            .border(1.dp, MonolithTokens.GunmetalSteel)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .fillMaxWidth(stage.percent)
                                .background(fillCol)
                        )
                    }
                    Text(
                        text = stage.durationText,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        color = MonolithTokens.MachinedSilver,
                        modifier = Modifier
                            .width(54.dp)
                            .padding(start = 8.dp)
                    )
                }
            }
        }

        // Haptic Smart Alarm Plate
        MonolithPlate {
            PlateKicker(
                "// HAPTIC SMART ALARM",
                if (state.smartAlarmArmed) "ARMED" else "DISARMED",
                if (state.smartAlarmArmed) MonolithTokens.EmberCrimson else MonolithTokens.BrushedTitanium
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "06:30  WINDOW 30M",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MonolithTokens.SilverBright
                    )
                    Text(
                        text = "Triggers WHOOP 4.0 haptic buzz in light sleep",
                        fontSize = 11.5.sp,
                        color = MonolithTokens.SilverMuted
                    )
                }
                Switch(
                    checked = state.smartAlarmArmed,
                    onCheckedChange = { onToggleAlarm() },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = MonolithTokens.SilverBright,
                        checkedTrackColor = MonolithTokens.PeakCrimson
                    )
                )
            }
        }
    }
}
