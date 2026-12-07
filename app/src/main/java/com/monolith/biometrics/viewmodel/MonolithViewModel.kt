package com.monolith.biometrics.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.monolith.biometrics.model.CoachMessage
import com.monolith.biometrics.model.MonolithTab
import com.monolith.biometrics.model.MonolithUiState
import com.monolith.biometrics.model.SleepStageEntry
import com.monolith.biometrics.model.TelemetryScenario
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

class MonolithViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MonolithUiState())
    val uiState: StateFlow<MonolithUiState> = _uiState.asStateFlow()

    private var workoutJob: Job? = null

    fun selectTab(tab: MonolithTab) {
        _uiState.update { it.copy(activeTab = tab) }
    }

    fun toggleStrictObsidian() {
        _uiState.update { it.copy(strictObsidian = !it.strictObsidian) }
    }

    fun selectScenario(scenario: TelemetryScenario) {
        _uiState.update { current ->
            when (scenario) {
                TelemetryScenario.PEAK -> current.copy(
                    scenario = scenario,
                    chargePercent = 92,
                    chargeLabel = "CNS PRIME",
                    strainValue = 12.4f,
                    strainTarget = "OPT 14-17",
                    sleepPercent = 86,
                    sleepDuration = "7h 42m",
                    sleepDebt = "-33m",
                    sleepEfficiency = "94%",
                    hrvMs = 108,
                    hrvDelta = "+12 ms vs 30d",
                    hrvAlert = false,
                    rhrBpm = 46,
                    rhrDelta = "-3 bpm vs 30d",
                    rhrAlert = false,
                    skinTempDelta = "-0.1°C",
                    caloriesKcal = "2,640",
                    liveBpm = if (current.workoutActive) current.liveBpm else 54,
                    thresholdLabel = "16.8 MAX",
                    readinessBadge = "OPTIMAL WINDOW",
                    readinessBrief = "Autonomic recovery sits +11% above 30-day baseline. HRV (108 ms) and low RHR (46 bpm) clear you for high-output hypertrophy or Zone 4 intervals today.",
                    sleepStages = listOf(
                        SleepStageEntry("DEEP", "1h 58m", 0.26f),
                        SleepStageEntry("REM", "1h 46m", 0.23f),
                        SleepStageEntry("LIGHT", "3h 28m", 0.45f),
                        SleepStageEntry("AWAKE", "0h 30m", 0.06f, true)
                    ),
                    stressCurve = listOf(0.4f, 0.5f, 0.7f, 0.9f, 1.2f, 1.0f, 1.4f, 2.4f, 2.1f, 1.3f, 0.9f, 0.7f, 0.5f, 0.4f)
                )

                TelemetryScenario.HIGH_STRAIN -> current.copy(
                    scenario = scenario,
                    chargePercent = 68,
                    chargeLabel = "MODERATE",
                    strainValue = 16.4f,
                    strainTarget = "PEAK LOAD",
                    sleepPercent = 79,
                    sleepDuration = "7h 05m",
                    sleepDebt = "-54m",
                    sleepEfficiency = "90%",
                    hrvMs = 84,
                    hrvDelta = "-4 ms vs 30d",
                    hrvAlert = false,
                    rhrBpm = 51,
                    rhrDelta = "+2 bpm vs 30d",
                    rhrAlert = false,
                    skinTempDelta = "+0.2°C",
                    caloriesKcal = "3,280",
                    liveBpm = if (current.workoutActive) current.liveBpm else 64,
                    thresholdLabel = "16.5 CAP",
                    readinessBadge = "THRESHOLD REACHED",
                    readinessBrief = "Cumulative cardiovascular load has reached 16.4 (99% of daily threshold). Prioritize glycogen replenishment, electrolytes, and parasympathetic wind-down.",
                    sleepStages = listOf(
                        SleepStageEntry("DEEP", "1h 32m", 0.22f),
                        SleepStageEntry("REM", "1h 28m", 0.21f),
                        SleepStageEntry("LIGHT", "3h 34m", 0.50f),
                        SleepStageEntry("AWAKE", "0h 31m", 0.07f, true)
                    ),
                    stressCurve = listOf(0.6f, 0.8f, 1.1f, 1.5f, 2.2f, 2.8f, 2.6f, 1.9f, 1.7f, 1.4f, 1.2f, 1.0f, 0.8f, 0.7f)
                )

                TelemetryScenario.CNS_FATIGUE -> current.copy(
                    scenario = scenario,
                    chargePercent = 38,
                    chargeLabel = "DEGRADED",
                    strainValue = 6.2f,
                    strainTarget = "CAP 9.5",
                    sleepPercent = 61,
                    sleepDuration = "5h 38m",
                    sleepDebt = "-1h 48m",
                    sleepEfficiency = "82%",
                    hrvMs = 58,
                    hrvDelta = "-29 ms vs 30d",
                    hrvAlert = true,
                    rhrBpm = 58,
                    rhrDelta = "+9 bpm vs 30d",
                    rhrAlert = true,
                    skinTempDelta = "+0.6°C",
                    caloriesKcal = "2,120",
                    liveBpm = if (current.workoutActive) current.liveBpm else 71,
                    thresholdLabel = "9.5 LIMIT",
                    readinessBadge = "CNS PROTECT MODE",
                    readinessBrief = "Sympathetic overdrive detected: HRV dropped 33% below baseline with +0.6°C skin temp deviation. Cap output to Zone 1–2 recovery and extend tonight's sleep window.",
                    sleepStages = listOf(
                        SleepStageEntry("DEEP", "0h 54m", 0.16f),
                        SleepStageEntry("REM", "0h 58m", 0.17f),
                        SleepStageEntry("LIGHT", "3h 02m", 0.54f),
                        SleepStageEntry("AWAKE", "0h 44m", 0.13f, true)
                    ),
                    stressCurve = listOf(1.2f, 1.4f, 1.8f, 2.1f, 2.4f, 2.3f, 2.6f, 2.7f, 2.5f, 2.2f, 1.9f, 1.8f, 1.6f, 1.5f)
                )
            }
        }
    }

    fun toggleSmartAlarm() {
        _uiState.update { it.copy(smartAlarmArmed = !it.smartAlarmArmed) }
    }

    fun addCaffeine(mg: Int) {
        _uiState.update { it.copy(caffeineMg = it.caffeineMg + mg) }
    }

    fun addHydration(liters: Float) {
        _uiState.update { it.copy(hydrationLiters = ((it.hydrationLiters + liters) * 10f).toInt() / 10f) }
    }

    fun toggleWorkout() {
        val start = !_uiState.value.workoutActive
        _uiState.update {
            it.copy(
                workoutActive = start,
                liveBpm = if (start) maxOf(it.liveBpm, 128) else it.liveBpm
            )
        }
        workoutJob?.cancel()
        if (start) {
            workoutJob = viewModelScope.launch {
                while (true) {
                    delay(1000L)
                    _uiState.update { st ->
                        val nextBpm = (st.liveBpm + Random.nextInt(-2, 4)).coerceIn(118, 178)
                        st.copy(
                            workoutSeconds = st.workoutSeconds + 1,
                            workoutStrain = ((st.workoutStrain + 0.04f) * 10f).toInt() / 10f,
                            liveBpm = nextBpm
                        )
                    }
                }
            }
        }
    }

    fun resetWorkout() {
        workoutJob?.cancel()
        _uiState.update {
            it.copy(
                workoutActive = false,
                workoutSeconds = 0,
                workoutStrain = 0.0f,
                liveBpm = when (it.scenario) {
                    TelemetryScenario.PEAK -> 54
                    TelemetryScenario.HIGH_STRAIN -> 64
                    TelemetryScenario.CNS_FATIGUE -> 71
                }
            )
        }
    }

    fun sendCoachQuery(query: String) {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) return
        val st = _uiState.value
        val reply = when {
            trimmed.contains("leg", ignoreCase = true) || trimmed.contains("train", ignoreCase = true) -> {
                if (st.scenario == TelemetryScenario.CNS_FATIGUE) {
                    "Hold off on maximal axial loading. With Charge at ${st.chargePercent}% and HRV at ${st.hrvMs} ms, swap heavy legs for 30 min Zone 2 + mobility."
                } else {
                    "Green light for heavy lower-body volume. HRV (${st.hrvMs} ms) and RHR (${st.rhrBpm} bpm) indicate strong CNS readiness—cap session strain near 15.5."
                }
            }
            trimmed.contains("hrv", ignoreCase = true) ->
                "Primary positive correlations in your Journal: Magnesium (+6% HRV) and Hydration 3L+ (+5% Efficiency), with zero alcohol logged in the last 72h."
            trimmed.contains("bed", ignoreCase = true) || trimmed.contains("sleep", ignoreCase = true) ->
                "Target lights-out by 22:45 to clear your ${st.sleepDebt} sleep debt before your 06:30 haptic Smart Alarm window."
            else ->
                "Current telemetry (${st.chargePercent}% Charge, ${st.hrvMs} ms HRV, ${st.strainValue} Strain) tracks against your ${st.thresholdLabel} ceiling."
        }
        _uiState.update {
            it.copy(
                coachMessages = it.coachMessages +
                    CoachMessage("// YOU", trimmed, isUser = true) +
                    CoachMessage("// MONOLITH ENGINE", reply, isUser = false)
            )
        }
    }
}
