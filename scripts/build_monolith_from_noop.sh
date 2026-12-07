#!/usr/bin/env bash
set -euo pipefail

# Rebuilds MONOLITH-android-v12.1.0.apk from upstream ryanbr/noop with the MONOLITH UI theme & adaptive icon.
# Usage: ./scripts/build_monolith_from_noop.sh /path/to/monolith_f2c_icon.jpg

ICON_PATH="${1:-}"
WORK_DIR="$(pwd)/build-monolith-noop"

rm -rf "$WORK_DIR"
git clone --depth 1 https://github.com/ryanbr/noop.git "$WORK_DIR"

python3 - "$WORK_DIR/android" "$ICON_PATH" << 'PY'
import os, re, sys
from PIL import Image

NOOP_ANDROID, ICON_PATH = sys.argv[1], sys.argv[2]
APP_MAIN = os.path.join(NOOP_ANDROID, "app/src/main")
JAVA_UI = os.path.join(APP_MAIN, "java/com/noop/ui")
RES = os.path.join(APP_MAIN, "res")

if ICON_PATH and os.path.exists(ICON_PATH):
    icon_src = Image.open(ICON_PATH).convert("RGBA")
    fg = Image.new("RGBA", (432, 432), (0, 0, 0, 255))
    fg.paste(icon_src.resize((292, 292), Image.LANCZOS), (70, 70))
    os.makedirs(os.path.join(RES, "drawable-nodpi"), exist_ok=True)
    fg.save(os.path.join(RES, "drawable-nodpi/ic_monolith_foreground.png"))
    icon_src.resize((512, 512), Image.LANCZOS).save(os.path.join(RES, "drawable/ic_launcher_metal.png"))
    icon_src.resize((512, 512), Image.LANCZOS).save(os.path.join(RES, "drawable/ic_launcher_metal_navy.png"))
    with open(os.path.join(RES, "drawable/ic_launcher_background.xml"), "w") as f:
        f.write('<?xml version="1.0" encoding="utf-8"?>\n<vector xmlns:android="http://schemas.android.com/apk/res/android" android:width="108dp" android:height="108dp" android:viewportWidth="108" android:viewportHeight="108"><path android:fillColor="#000000" android:pathData="M0,0h108v108h-108z"/></vector>\n')
    adaptive_xml = '<?xml version="1.0" encoding="utf-8"?>\n<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android"><background android:drawable="@drawable/ic_launcher_background" /><foreground android:drawable="@drawable/ic_monolith_foreground" /><monochrome android:drawable="@drawable/ic_launcher_monochrome" /></adaptive-icon>\n'
    for name in ["ic_launcher.xml", "ic_launcher_round.xml", "ic_launcher_navy.xml"]:
        open(os.path.join(RES, "mipmap-anydpi-v26", name), "w").write(adaptive_xml)

sp = os.path.join(RES, "values/strings.xml")
s = open(sp).read()
s = s.replace('<string name="app_name">NOOP</string>', '<string name="app_name">MONOLITH</string>')
s = s.replace('<string name="widget_hr_name">NOOP Heart Rate</string>', '<string name="widget_hr_name">MONOLITH Heart Rate</string>')
s = s.replace('<string name="widget_stress_name">NOOP Stress</string>', '<string name="widget_stress_name">MONOLITH Stress</string>')
s = s.replace('<string name="widget_compact_name">NOOP Compact</string>', '<string name="widget_compact_name">MONOLITH Compact</string>')
open(sp, "w").write(s)

gp = os.path.join(NOOP_ANDROID, "app/build.gradle.kts")
g = open(gp).read()
g = g.replace('applicationId = "com.noop.whoop"', 'applicationId = "com.monolith.biometrics"')
g = g.replace('versionName = "12.1.0"', 'versionName = "12.1.0-monolith"')
g = g.replace('resValue("string", "app_name", "NOOP Staging")', 'resValue("string", "app_name", "MONOLITH")')
open(gp, "w").write(g)

ptp = os.path.join(JAVA_UI, "PaletteTokens.kt")
pt = open(ptp).read()
monolith_dark = '''val DarkTokens = PaletteTokens(
    surfaceBase = Color(0xFF000000), surfaceRaised = Color(0xFF0D0F12), surfaceOverlay = Color(0xFF14181E),
    surfaceInset = Color(0xFF07090B), hairline = Color(0xFF23282E), hairlineStrong = Color(0xFF3A424D),
    textPrimary = Color(0xFFF4F7FA), textSecondary = Color(0xFFDCE2E8), textTertiary = Color(0xFF8A939E),
    glowAmbient = Color(0xFF2A0707),
    accent = Color(0xFFE10600), accentHover = Color(0xFFFF2A24), accentMuted = Color(0xFF2A0C0E), focusRing = Color(0xFFFF2A24),
    recovery000 = Color(0xFFE10600), recovery030 = Color(0xFFFF2A24), recovery055 = Color(0xFFE59A38),
    recovery078 = Color(0xFFDCE2E8), recovery100 = Color(0xFF4ADE80),
    strain000 = Color(0xFF5C1010), strain033 = Color(0xFFA00806), strain066 = Color(0xFFE10600), strain100 = Color(0xFFFF2A24),
    sleepAwake = Color(0xFFFF2A24), sleepLight = Color(0xFF5C646E), sleepDeep = Color(0xFFDCE2E8), sleepREM = Color(0xFF94A3B8),
    zone1 = Color(0xFF5C646E), zone2 = Color(0xFFDCE2E8), zone3 = Color(0xFFE59A38), zone4 = Color(0xFFE10600), zone5 = Color(0xFFFF2A24),
    statusPositive = Color(0xFF4ADE80), statusWarning = Color(0xFFE59A38), statusCritical = Color(0xFFFF2A24),
    metricCyan = Color(0xFFDCE2E8), metricPurple = Color(0xFF94A3B8), metricAmber = Color(0xFFE59A38), metricRose = Color(0xFFFF2A24),
    chargeColor = Color(0xFF4ADE80), chargeDeep = Color(0xFF1E6E3E), chargeBright = Color(0xFF86EFAC), chargeGlow = Color(0xFF4ADE80),
    effortColor = Color(0xFFE10600), effortDeep = Color(0xFF8A0400), effortBright = Color(0xFFFF2A24), effortGlow = Color(0xFFE10600),
    restColor = Color(0xFFDCE2E8), restDeep = Color(0xFF5C646E), restBright = Color(0xFFF4F7FA), restGlow = Color(0xFF94A3B8),
    stressColor = Color(0xFFE59A38), stressDeep = Color(0xFF5C646E), stressBright = Color(0xFFFF2A24), stressGlow = Color(0xFFE10600),
    scenicCenter = Color(0xFF0A0C0F), scenicEdge = Color(0xFF000000), scenicStar = Color(0xFF5C646E),
    cardFillTop = Color(0xFF161A20), cardFillBottom = Color(0xFF0A0C0F),
    gold = Color(0xFFE10600), goldLight = Color(0xFFFF2A24), goldDeep = Color(0xFF9E0400),
    goldDeepText = Color(0xFFFFFFFF), signalYellow = Color(0xFFE59A38),
    titaniumTop = Color(0xFFF4F7FA), titaniumMid = Color(0xFFDCE2E8), titaniumLow = Color(0xFF8A939E), titaniumDeep = Color(0xFF5C646E),
    tipCore = Color(0xFFFFFFFF),
    heroFill = Color(0xF0080A0D), heroBorder = Color(0x4DE10600),
)'''
pt = re.sub(r'val DarkTokens = PaletteTokens\([\s\S]*?\n\)', monolith_dark, pt, count=1)
pt = pt.replace('var mode by mutableStateOf(AppearanceMode.SYSTEM)', 'var mode by mutableStateOf(AppearanceMode.DARK)')
pt = pt.replace('prefs(ctx).getString(KEY, AppearanceMode.SYSTEM.storageValue)', 'prefs(ctx).getString(KEY, AppearanceMode.DARK.storageValue)')
open(ptp, "w").write(pt)

thp = os.path.join(JAVA_UI, "Theme.kt")
th_lines = open(thp).read().splitlines()
th_text = "\n".join(th_lines)
if "CutCornerShape" not in th_text:
    th_text = th_text.replace("import androidx.compose.foundation.shape.RoundedCornerShape",
                              "import androidx.compose.foundation.shape.CutCornerShape\nimport androidx.compose.foundation.shape.RoundedCornerShape")
th_lines = th_text.splitlines()
start = next(i for i, l in enumerate(th_lines) if l.startswith("private val NoopShapes = Shapes("))
end = next(i for i in range(start + 1, len(th_lines)) if th_lines[i].startswith("/**") or th_lines[i].startswith("@Composable"))
th_lines = th_lines[:start] + [
    "private val NoopShapes = Shapes(",
    "    extraSmall = CutCornerShape(4.dp),",
    "    small = CutCornerShape(6.dp),",
    "    medium = CutCornerShape(10.dp),",
    "    large = CutCornerShape(12.dp),",
    "    extraLarge = CutCornerShape(14.dp),",
    ")",
    ""
] + th_lines[end:]
open(thp, "w").write("\n".join(th_lines) + "\n")

cp = os.path.join(JAVA_UI, "Components.kt")
c = open(cp).read()
if "CutCornerShape" not in c:
    c = c.replace("import androidx.compose.foundation.shape.RoundedCornerShape",
                  "import androidx.compose.foundation.shape.CutCornerShape\nimport androidx.compose.foundation.shape.RoundedCornerShape")
old_card = '''@Composable
fun NoopCard(
    modifier: Modifier = Modifier,
    padding: Dp = Metrics.cardPadding,
    tint: Color? = null,
    content: @Composable () -> Unit,
) {
    val shape = RoundedCornerShape(Metrics.cardRadius)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .frostedCardSurface(tint = tint, cornerRadius = Metrics.cardRadius)
            .padding(padding),
    ) {
        content()
    }
}'''
new_card = '''@Composable
fun NoopCard(
    modifier: Modifier = Modifier,
    padding: Dp = Metrics.cardPadding,
    tint: Color? = null,
    content: @Composable () -> Unit,
) {
    val shape = CutCornerShape(topStart = 10.dp, bottomEnd = 10.dp)
    val plateBrush = Brush.verticalGradient(colors = listOf(Palette.cardFillTop, Palette.cardFillBottom))
    val borderColor = if (tint != null) tint.copy(alpha = 0.42f) else Palette.hairline
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(plateBrush)
            .border(1.dp, borderColor, shape)
            .padding(padding),
    ) {
        content()
    }
}'''
assert old_card in c
open(cp, "w").write(c.replace(old_card, new_card, 1))
PY

cd "$WORK_DIR/android"
chmod +x ./gradlew
./gradlew assembleFullRelease -PstagingRelease --no-daemon
echo "Built APK: $WORK_DIR/android/app/build/outputs/apk/full/release/app-full-release.apk"
