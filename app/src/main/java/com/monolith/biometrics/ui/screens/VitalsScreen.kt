package com.monolith.biometrics.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.monolith.biometrics.model.MonolithUiState
import com.monolith.biometrics.ui.components.MonolithPlate
import com.monolith.biometrics.ui.components.PlateKicker
import com.monolith.biometrics.ui.theme.MonolithTokens
import com.monolith.biometrics.ui.theme.chamferedPlateShape

@Composable
fun VitalsScreen(
    state: MonolithUiState,
    onAddCaffeine: (Int) -> Unit,
    onAddHydration: (Float) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Daytime Stress Curve
        MonolithPlate {
            PlateKicker("// DAYTIME STRESS TELEMETRY", "THRESHOLD 2.0", MonolithTokens.EmberCrimson)
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(92.dp)
                    .background(Color(0xFF060709))
                    .border(1.dp, MonolithTokens.GunmetalSteel)
                    .padding(8.dp)
            ) {
                val pts = state.stressCurve
                if (pts.size < 2) return@Canvas
                val step = size.width / (pts.size - 1)
                val threshY = size.height * (1f - 2f / 3f)
                drawLine(
                    color = MonolithTokens.PeakCrimson.copy(alpha = 0.5f),
                    start = Offset(0f, threshY),
                    end = Offset(size.width, threshY),
                    strokeWidth = 2f
                )
                val path = Path()
                pts.forEachIndexed { idx, v ->
                    val x = idx * step
                    val y = size.height * (1f - (v / 3f).coerceIn(0f, 1f))
                    if (idx == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                drawPath(path, color = MonolithTokens.MachinedSilver, style = Stroke(width = 3f))
                pts.forEachIndexed { idx, v ->
                    if (v >= 2.0f) {
                        drawCircle(
                            color = MonolithTokens.EmberCrimson,
                            radius = 5f,
                            center = Offset(idx * step, size.height * (1f - (v / 3f).coerceIn(0f, 1f)))
                        )
                    }
                }
            }
        }

        // Clinical Vitals List
        MonolithPlate {
            PlateKicker("// CLINICAL VITALS MONITOR", "30D BASELINE")
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                state.vitalsList.forEach { v ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF080A0C))
                            .border(1.dp, MonolithTokens.GunmetalSteel)
                            .padding(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(v.label, fontFamily = FontFamily.Monospace, fontSize = 10.sp, color = MonolithTokens.SilverMuted)
                            Text(
                                v.value,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (v.isAlert) MonolithTokens.EmberCrimson else MonolithTokens.SilverBright
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(5.dp)
                                .background(Color(0xFF14181D))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(v.fillFraction)
                                    .background(if (v.isAlert) MonolithTokens.EmberCrimson else MonolithTokens.MachinedSilver)
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(v.baseline, fontFamily = FontFamily.Monospace, fontSize = 9.sp, color = MonolithTokens.BrushedTitanium)
                    }
                }
            }
        }

        // Caffeine & Hydration Tracker
        MonolithPlate {
            val caffRisk = state.caffeineMg > 120
            PlateKicker(
                "// CAFFEINE DECAY & HYDRATION",
                if (caffRisk) "SLEEP IMPACT RISK" else "CLEAR BY 23:00",
                if (caffRisk) MonolithTokens.EmberCrimson else MonolithTokens.MachinedSilver
            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .background(Color(0xFF080A0C))
                        .border(1.dp, MonolithTokens.GunmetalSteel)
                        .padding(10.dp)
                ) {
                    Text("ACTIVE CAFFEINE", fontFamily = FontFamily.Monospace, fontSize = 9.sp, color = MonolithTokens.SilverMuted)
                    Text("${state.caffeineMg} mg", fontFamily = FontFamily.Monospace, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MonolithTokens.SilverBright)
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .background(Color(0xFF080A0C))
                        .border(1.dp, MonolithTokens.GunmetalSteel)
                        .padding(10.dp)
                ) {
                    Text("HYDRATION", fontFamily = FontFamily.Monospace, fontSize = 9.sp, color = MonolithTokens.SilverMuted)
                    Text("%.1f L".format(state.hydrationLiters), fontFamily = FontFamily.Monospace, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MonolithTokens.SilverBright)
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val shape = chamferedPlateShape(6.dp)
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(shape)
                        .background(MonolithTokens.GunmetalSteel)
                        .clickable { onAddCaffeine(100) }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("+100MG CAFF", fontFamily = FontFamily.Monospace, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MonolithTokens.SilverBright)
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(shape)
                        .background(MonolithTokens.GunmetalSteel)
                        .clickable { onAddHydration(0.5f) }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("+500ML WATER", fontFamily = FontFamily.Monospace, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MonolithTokens.SilverBright)
                }
            }
        }
    }
}
