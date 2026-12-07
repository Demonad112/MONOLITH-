package com.monolith.biometrics.model

enum class MonolithTab(val label: String) {
    TODAY("TODAY"),
    SLEEP("SLEEP"),
    VITALS("VITALS"),
    LIVE("LIVE"),
    COACH("COACH")
}

enum class TelemetryScenario(val label: String) {
    PEAK("PEAK 92%"),
    HIGH_STRAIN("STRAIN 16.4"),
    CNS_FATIGUE("CNS 38%")
}

data class SleepStageEntry(
    val name: String,
    val durationText: String,
    val percent: Float,
    val isAlert: Boolean = false
)

data class VitalMetric(
    val label: String,
    val value: String,
    val baseline: String,
    val fillFraction: Float,
    val isAlert: Boolean = false
)

data class CoachMessage(
    val sender: String,
    val body: String,
    val isUser: Boolean = false
)

data class MonolithUiState(
    val activeTab: MonolithTab = MonolithTab.TODAY,
    val scenario: TelemetryScenario = TelemetryScenario.PEAK,
    val strictObsidian: Boolean = false,
    val chargePercent: Int = 92,
    val chargeLabel: String = "CNS PRIME",
    val strainValue: Float = 12.4f,
    val strainTarget: String = "OPT 14-17",
    val sleepPercent: Int = 86,
    val sleepDuration: String = "7h 42m",
    val sleepDebt: String = "-33m",
    val sleepEfficiency: String = "94%",
    val hrvMs: Int = 108,
    val hrvDelta: String = "+12 ms vs 30d",
    val hrvAlert: Boolean = false,
    val rhrBpm: Int = 46,
    val rhrDelta: String = "-3 bpm vs 30d",
    val rhrAlert: Boolean = false,
    val skinTempDelta: String = "-0.1°C",
    val caloriesKcal: String = "2,640",
    val liveBpm: Int = 54,
    val thresholdLabel: String = "16.8 MAX",
    val readinessBadge: String = "OPTIMAL WINDOW",
    val readinessBrief: String = "Autonomic recovery sits +11% above 30-day baseline. HRV (108 ms) and low RHR (46 bpm) clear you for high-output hypertrophy or Zone 4 intervals today.",
    val sleepStages: List<SleepStageEntry> = listOf(
        SleepStageEntry("DEEP", "1h 58m", 0.26f),
        SleepStageEntry("REM", "1h 46m", 0.23f),
        SleepStageEntry("LIGHT", "3h 28m", 0.45f),
        SleepStageEntry("AWAKE", "0h 30m", 0.06f, isAlert = true)
    ),
    val stressCurve: List<Float> = listOf(0.4f, 0.5f, 0.7f, 0.9f, 1.2f, 1.0f, 1.4f, 2.4f, 2.1f, 1.3f, 0.9f, 0.7f, 0.5f, 0.4f),
    val smartAlarmArmed: Boolean = true,
    val caffeineMg: Int = 38,
    val hydrationLiters: Float = 2.8f,
    val workoutActive: Boolean = false,
    val workoutSeconds: Int = 0,
    val workoutStrain: Float = 0.0f,
    val coachMessages: List<CoachMessage> = listOf(
        CoachMessage(
            sender = "// MORNING TELEMETRY BRIEF",
            body = "CNS readiness is 92% with 108 ms HRV (+12 ms vs 30d). Deep sleep hit 1h 58m. Push target strain to 14.0–16.8 today; cut caffeine before 14:30 to clear the 33m sleep debt."
        )
    )
) {
    val vitalsList: List<VitalMetric>
        get() = listOf(
            VitalMetric("HRV (RMSSD)", "$hrvMs ms", "Baseline 92–112 ms", (hrvMs / 130f).coerceIn(0.15f, 0.96f), hrvAlert),
            VitalMetric("RESTING HEART RATE", "$rhrBpm bpm", "Baseline 45–52 bpm", ((100 - rhrBpm) / 65f).coerceIn(0.2f, 0.95f), rhrAlert),
            VitalMetric("BLOOD OXYGEN (SpO2)", "98%", "Baseline 96–99%", 0.88f, false),
            VitalMetric("RESPIRATORY RATE", "14.2 rpm", "Baseline 13.5–15.0", 0.64f, false),
            VitalMetric("SKIN TEMPERATURE", skinTempDelta, "30d Deviation ±0.4°C", if (skinTempDelta.startsWith("+0.6")) 0.92f else 0.52f, skinTempDelta.startsWith("+0.6"))
        )
}
