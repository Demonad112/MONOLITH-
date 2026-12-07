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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.monolith.biometrics.model.MonolithTab
import com.monolith.biometrics.model.MonolithUiState
import com.monolith.biometrics.model.TelemetryScenario
import com.monolith.biometrics.ui.components.CrimsonThresholdBar
import com.monolith.biometrics.ui.components.MonolithPlate
import com.monolith.biometrics.ui.components.PlateKicker
import com.monolith.biometrics.ui.components.QrsWaveformCanvas
import com.monolith.biometrics.ui.theme.MonolithTokens
import com.monolith.biometrics.ui.theme.chamferedPlateShape

@Composable
fun TodayScreen(
    state: MonolithUiState,
    onSelectScenario: (TelemetryScenario) -> Unit,
    onNavigate: (MonolithTab) -> Unit
) {
    val chargeColor = when {
        state.strictObsidian -> MonolithTokens.MachinedSilver
        state.chargePercent >= 80 -> MonolithTokens.OptimalGreen
        state.chargePercent >= 55 -> MonolithTokens.ModerateAmber
        else -> MonolithTokens.EmberCrimson
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Scenario switcher strip
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            TelemetryScenario.entries.forEach { sc ->
                val active = sc == state.scenario
                val shape = chamferedPlateShape(6.dp)
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(shape)
                        .background(if (active) MonolithTokens.GunmetalSteel else MonolithTokens.ElevatedSlate)
                        .border(1.dp, if (active) MonolithTokens.PeakCrimson else MonolithTokens.GunmetalSteel, shape)
                        .clickable { onSelectScenario(sc) }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = sc.label,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (active) MonolithTokens.SilverBright else MonolithTokens.SilverMuted
                    )
                }
            }
        }

        // 3-Pillar Readiness / Strain / Sleep Cluster
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PillarRingCard(
                modifier = Modifier.weight(1f),
                title = "CHARGE",
                valueText = "${state.chargePercent}%",
                subtitle = state.chargeLabel,
                progress = state.chargePercent / 100f,
                ringColor = chargeColor,
                onClick = { onNavigate(MonolithTab.VITALS) }
            )
            PillarRingCard(
                modifier = Modifier.weight(1f),
                title = "STRAIN",
                valueText = "%.1f".format(state.strainValue),
                subtitle = state.strainTarget,
                progress = (state.strainValue / 21f).coerceIn(0f, 1f),
                ringColor = MonolithTokens.EmberCrimson,
                onClick = { onNavigate(MonolithTab.LIVE) }
            )
            PillarRingCard(
                modifier = Modifier.weight(1f),
                title = "SLEEP",
                valueText = "${state.sleepPercent}%",
                subtitle = state.sleepDuration.uppercase(),
                progress = state.sleepPercent / 100f,
                ringColor = MonolithTokens.MachinedSilver,
                onClick = { onNavigate(MonolithTab.SLEEP) }
            )
        }

        // Systemic Readiness Brief
        MonolithPlate {
            PlateKicker("// SYSTEMIC READINESS BRIEF", state.readinessBadge, MonolithTokens.EmberCrimson)
            Text(
                text = state.readinessBrief,
                fontSize = 12.5.sp,
                lineHeight = 18.sp,
                color = MonolithTokens.MachinedSilver
            )
            Spacer(Modifier.height(10.dp))
            CrimsonThresholdBar()
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "THRESHOLD: ${state.thresholdLabel}",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    color = MonolithTokens.SilverMuted
                )
                Text(
                    text = "ASK COACH →",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = MonolithTokens.EmberCrimson,
                    modifier = Modifier.clickable { onNavigate(MonolithTab.COACH) }
                )
            }
        }

        // Live QRS Pulse Strip
        MonolithPlate {
            PlateKicker("LIVE TELEMETRY // QRS STREAM", "RR ${60000 / maxOf(40, state.liveBpm)} MS")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = "${state.liveBpm}",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = MonolithTokens.SilverBright
                    )
                    Text(
                        text = " BPM",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        color = MonolithTokens.EmberCrimson,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }
                Text(
                    text = "WHOOP 4.0 · BLE 1HZ",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    color = MonolithTokens.SilverMuted
                )
            }
            QrsWaveformCanvas(height = 56.dp, elevatedRate = state.workoutActive)
        }

        // Key Metrics 2x2 Grid
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MetricTile(
                modifier = Modifier.weight(1f),
                label = "HRV (RMSSD)",
                value = "${state.hrvMs} ms",
                delta = state.hrvDelta,
                alert = state.hrvAlert,
                strict = state.strictObsidian,
                onClick = { onNavigate(MonolithTab.VITALS) }
            )
            MetricTile(
                modifier = Modifier.weight(1f),
                label = "RESTING HR",
                value = "${state.rhrBpm} bpm",
                delta = state.rhrDelta,
                alert = state.rhrAlert,
                strict = state.strictObsidian,
                onClick = { onNavigate(MonolithTab.VITALS) }
            )
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MetricTile(
                modifier = Modifier.weight(1f),
                label = "SKIN TEMP",
                value = state.skinTempDelta,
                delta = "30d Baseline",
                alert = state.skinTempDelta.startsWith("+0.6"),
                strict = state.strictObsidian,
                onClick = { onNavigate(MonolithTab.VITALS) }
            )
            MetricTile(
                modifier = Modifier.weight(1f),
                label = "CALORIES",
                value = "${state.caloriesKcal} kcal",
                delta = "Adaptive TDEE",
                alert = false,
                strict = state.strictObsidian,
                onClick = { onNavigate(MonolithTab.LIVE) }
            )
        }
    }
}

@Composable
private fun PillarRingCard(
    modifier: Modifier,
    title: String,
    valueText: String,
    subtitle: String,
    progress: Float,
    ringColor: Color,
    onClick: () -> Unit
) {
    val shape = chamferedPlateShape(8.dp)
    Column(
        modifier = modifier
            .clip(shape)
            .background(MonolithTokens.ElevatedSlate)
            .border(1.dp, MonolithTokens.GunmetalSteel, shape)
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.size(64.dp), contentAlignment = Alignment.Center) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawArc(
                    color = MonolithTokens.GunmetalSteel,
                    startAngle = -90f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = Stroke(width = 6.dp.toPx())
                )
                drawArc(
                    color = ringColor,
                    startAngle = -90f,
                    sweepAngle = 360f * progress,
                    useCenter = false,
                    style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Butt)
                )
            }
            Text(
                text = valueText,
                fontFamily = FontFamily.Monospace,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MonolithTokens.SilverBright
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(
            text = title,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.1.sp,
            color = MonolithTokens.MachinedSilver
        )
        Text(
            text = subtitle,
            fontFamily = FontFamily.Monospace,
            fontSize = 9.sp,
            color = MonolithTokens.SilverMuted
        )
    }
}

@Composable
private fun MetricTile(
    modifier: Modifier,
    label: String,
    value: String,
    delta: String,
    alert: Boolean,
    strict: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .background(MonolithTokens.ElevatedSlate)
            .border(1.dp, MonolithTokens.GunmetalSteel)
            .clickable(onClick = onClick)
            .padding(12.dp)
    ) {
        Text(
            text = label,
            fontFamily = FontFamily.Monospace,
            fontSize = 9.5.sp,
            letterSpacing = 1.0.sp,
            color = MonolithTokens.SilverMuted
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = value,
            fontFamily = FontFamily.Monospace,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = MonolithTokens.SilverBright
        )
        Text(
            text = delta,
            fontFamily = FontFamily.Monospace,
            fontSize = 9.5.sp,
            color = when {
                alert -> MonolithTokens.EmberCrimson
                strict -> MonolithTokens.SilverMuted
                else -> MonolithTokens.OptimalGreen
            }
        )
    }
}
