package com.monolith.biometrics.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.monolith.biometrics.model.MonolithUiState
import com.monolith.biometrics.ui.components.MonolithPlate
import com.monolith.biometrics.ui.components.PlateKicker
import com.monolith.biometrics.ui.components.QrsWaveformCanvas
import com.monolith.biometrics.ui.theme.MonolithTokens
import com.monolith.biometrics.ui.theme.chamferedPlateShape

@Composable
fun LiveConsoleScreen(
    state: MonolithUiState,
    onToggleWorkout: () -> Unit,
    onResetWorkout: () -> Unit
) {
    val h = state.workoutSeconds / 3600
    val m = (state.workoutSeconds % 3600) / 60
    val s = state.workoutSeconds % 60
    val clockStr = "%02d:%02d:%02d".format(h, m, s)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MonolithPlate(crimsonAccent = true) {
            PlateKicker(
                "// LIVE BLE CONSOLE · WHOOP 4.0",
                if (state.workoutActive) "RECORDING · 1HZ" else "STANDBY",
                MonolithTokens.EmberCrimson
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = "${state.liveBpm}",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold,
                        color = MonolithTokens.SilverBright
                    )
                    Text(
                        text = " BPM",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp,
                        color = MonolithTokens.EmberCrimson,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = clockStr,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MonolithTokens.SilverBright
                    )
                    Text(
                        text = "STRAIN %.1f".format(state.workoutStrain),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        color = MonolithTokens.EmberCrimson
                    )
                }
            }

            Spacer(Modifier.height(10.dp))
            QrsWaveformCanvas(height = 68.dp, elevatedRate = state.workoutActive)
            Spacer(Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val shape = chamferedPlateShape(8.dp)
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(shape)
                        .background(MonolithTokens.PeakCrimson)
                        .clickable(onClick = onToggleWorkout)
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (state.workoutActive) "PAUSE SESSION" else "START SESSION",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(shape)
                        .background(MonolithTokens.GunmetalSteel)
                        .border(1.dp, MonolithTokens.GunmetalHighlight, shape)
                        .clickable(onClick = onResetWorkout)
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "RESET / SAVE",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MonolithTokens.MachinedSilver
                    )
                }
            }
        }

        MonolithPlate {
            PlateKicker("// RECENT SESSIONS", "AUTO-DETECT ON")
            SessionRow("UPPER HYPERTROPHY", "TODAY 14:05 · 68 MIN · AVG 134 BPM", "12.4", MonolithTokens.EmberCrimson)
            Spacer(Modifier.height(8.dp))
            SessionRow("INCLINE TREADMILL Z2", "YESTERDAY 08:15 · 40 MIN · AVG 128 BPM", "8.7", MonolithTokens.MachinedSilver)
        }
    }
}

@Composable
private fun SessionRow(title: String, meta: String, strain: String, accent: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF080A0C))
            .border(1.dp, MonolithTokens.GunmetalSteel)
            .padding(10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.8.sp, color = MonolithTokens.SilverBright)
            Text(meta, fontFamily = FontFamily.Monospace, fontSize = 9.5.sp, color = MonolithTokens.SilverMuted)
        }
        Text(strain, fontFamily = FontFamily.Monospace, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = accent)
    }
}
