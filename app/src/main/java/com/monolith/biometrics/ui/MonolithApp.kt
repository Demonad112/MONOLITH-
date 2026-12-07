package com.monolith.biometrics.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.monolith.biometrics.R
import com.monolith.biometrics.model.MonolithTab
import com.monolith.biometrics.ui.screens.CoachScreen
import com.monolith.biometrics.ui.screens.LiveConsoleScreen
import com.monolith.biometrics.ui.screens.SleepScreen
import com.monolith.biometrics.ui.screens.TodayScreen
import com.monolith.biometrics.ui.screens.VitalsScreen
import com.monolith.biometrics.ui.theme.MonolithTokens
import com.monolith.biometrics.ui.theme.chamferedPlateShape
import com.monolith.biometrics.viewmodel.MonolithViewModel

@Composable
fun MonolithApp(vm: MonolithViewModel = viewModel()) {
    val state by vm.uiState.collectAsState()

    Scaffold(
        containerColor = MonolithTokens.Obsidian,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MonolithTokens.Obsidian)
                    .border(1.dp, MonolithTokens.GunmetalSteel)
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_monolith_emblem),
                        contentDescription = "MONOLITH Emblem",
                        modifier = Modifier
                            .size(30.dp)
                            .border(1.dp, MonolithTokens.GunmetalHighlight)
                    )
                    Column {
                        Text(
                            text = "MONOLITH",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp,
                            color = MonolithTokens.SilverBright
                        )
                        Text(
                            text = "// AUTONOMOUS ENGINE",
                            fontFamily = FontFamily.Monospace,
                            fontSize = 9.sp,
                            color = MonolithTokens.SilverMuted
                        )
                    }
                }
                val shape = chamferedPlateShape(6.dp)
                Box(
                    modifier = Modifier
                        .clip(shape)
                        .background(MonolithTokens.ElevatedSlate)
                        .border(1.dp, if (state.strictObsidian) MonolithTokens.PeakCrimson else MonolithTokens.GunmetalHighlight, shape)
                        .clickable { vm.toggleStrictObsidian() }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = if (state.strictObsidian) "STRICT" else "W4 · 78%",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        color = MonolithTokens.MachinedSilver
                    )
                }
            }
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MonolithTokens.ElevatedSlate)
                    .border(1.dp, MonolithTokens.GunmetalSteel)
                    .height(64.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val items: List<Pair<MonolithTab, ImageVector>> = listOf(
                    MonolithTab.TODAY to Icons.Default.Speed,
                    MonolithTab.SLEEP to Icons.Default.NightsStay,
                    MonolithTab.VITALS to Icons.Default.FavoriteBorder,
                    MonolithTab.LIVE to Icons.Default.Bolt,
                    MonolithTab.COACH to Icons.Default.Memory
                )
                items.forEach { (tab, icon) ->
                    val selected = state.activeTab == tab
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { vm.selectTab(tab) }
                            .padding(vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.55f)
                                .height(2.dp)
                                .background(if (selected) MonolithTokens.EmberCrimson else Color.Transparent)
                        )
                        Icon(
                            imageVector = icon,
                            contentDescription = tab.label,
                            tint = if (selected) MonolithTokens.SilverBright else MonolithTokens.BrushedTitanium,
                            modifier = Modifier.size(19.dp)
                        )
                        Text(
                            text = tab.label,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (selected) MonolithTokens.SilverBright else MonolithTokens.BrushedTitanium
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MonolithTokens.Obsidian)
        ) {
            when (state.activeTab) {
                MonolithTab.TODAY -> TodayScreen(
                    state = state,
                    onSelectScenario = vm::selectScenario,
                    onNavigate = vm::selectTab
                )
                MonolithTab.SLEEP -> SleepScreen(
                    state = state,
                    onToggleAlarm = vm::toggleSmartAlarm
                )
                MonolithTab.VITALS -> VitalsScreen(
                    state = state,
                    onAddCaffeine = vm::addCaffeine,
                    onAddHydration = vm::addHydration
                )
                MonolithTab.LIVE -> LiveConsoleScreen(
                    state = state,
                    onToggleWorkout = vm::toggleWorkout,
                    onResetWorkout = vm::resetWorkout
                )
                MonolithTab.COACH -> CoachScreen(
                    state = state,
                    onSendQuery = vm::sendCoachQuery
                )
            }
        }
    }
}
