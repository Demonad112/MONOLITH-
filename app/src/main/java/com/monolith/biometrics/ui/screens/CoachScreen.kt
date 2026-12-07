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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.monolith.biometrics.model.MonolithUiState
import com.monolith.biometrics.ui.components.CrimsonThresholdBar
import com.monolith.biometrics.ui.components.MonolithPlate
import com.monolith.biometrics.ui.components.PlateKicker
import com.monolith.biometrics.ui.theme.MonolithTokens
import com.monolith.biometrics.ui.theme.chamferedPlateShape

@Composable
fun CoachScreen(
    state: MonolithUiState,
    onSendQuery: (String) -> Unit
) {
    var input by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MonolithPlate {
            PlateKicker("// MONOLITH AI COACH", "HRV · SLEEP · STRAIN", MonolithTokens.EmberCrimson)
            CrimsonThresholdBar()
            Spacer(Modifier.height(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                state.coachMessages.forEach { msg ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = if (msg.isUser) 24.dp else 0.dp)
                            .background(if (msg.isUser) Color(0xFF1B1214) else Color(0xFF0E1116))
                            .border(
                                1.dp,
                                if (msg.isUser) MonolithTokens.PeakCrimson.copy(alpha = 0.5f) else MonolithTokens.GunmetalSteel
                            )
                            .padding(10.dp)
                    ) {
                        Text(
                            text = msg.sender,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 9.sp,
                            color = MonolithTokens.SilverMuted
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = msg.body,
                            fontSize = 12.5.sp,
                            lineHeight = 18.sp,
                            color = MonolithTokens.MachinedSilver
                        )
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("Heavy legs?", "HRV driver?", "Bedtime?").forEach { prompt ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(Color(0xFF13171C))
                            .border(1.dp, MonolithTokens.GunmetalHighlight)
                            .clickable { onSendQuery(prompt) }
                            .padding(vertical = 7.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(prompt, fontFamily = FontFamily.Monospace, fontSize = 10.sp, color = MonolithTokens.MachinedSilver)
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    placeholder = { Text("Query telemetry...", fontSize = 12.sp, color = MonolithTokens.BrushedTitanium) },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MonolithTokens.PeakCrimson,
                        unfocusedBorderColor = MonolithTokens.GunmetalSteel,
                        focusedTextColor = MonolithTokens.SilverBright,
                        unfocusedTextColor = MonolithTokens.MachinedSilver
                    )
                )
                val shape = chamferedPlateShape(6.dp)
                Box(
                    modifier = Modifier
                        .clip(shape)
                        .background(MonolithTokens.PeakCrimson)
                        .clickable {
                            onSendQuery(input)
                            input = ""
                        }
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("SEND", fontFamily = FontFamily.Monospace, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}
