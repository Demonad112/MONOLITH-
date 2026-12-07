# MONOLITH-android-v12.1.0 (NOOP v12.1.0 Engine + MONOLITH UI)

## Verified Build Metadata

- **Artifact:** `MONOLITH-android-v12.1.0.apk`
- **Package ID:** `com.monolith.biometrics.staging` (installs cleanly side-by-side with official WHOOP and NOOP)
- **App Label:** `MONOLITH`
- **Version:** `12.1.0-monolith-staging` (`versionCode: 558`)
- **Min / Target / Compile SDK:** `26 / 34 / 35`
- **Size:** `22 MB`
- **SHA-256:** `2c4e769627094bb728db8c772abad1f6f996f7b31aa4f1c35053f3ab077492b3`
- **Upstream Base:** [`ryanbr/noop`](https://github.com/ryanbr/noop) `v12.1.0` (full WHOOP 4.0 / 5.0 / MG BLE stack, Oura, Polar, Health Connect, Room database, Sleep/Stress/HRV AnalyticsEngine, AI Coach, Smart Alarm, Glance widgets)

## MONOLITH UI & Identity Modifications Applied

1. **Obsidian & Peak-Strain Crimson Palette (`PaletteTokens.kt`):**
   - Pure Obsidian `#000000` canvas, `#0D0F12` elevated slate, `#14181E` gunmetal overlay, `#23282E` hairline borders, `#F4F7FA` / `#DCE2E8` machined silver typography, and `#E10600` / `#FF2A24` Peak-Strain Crimson accents across Effort/Strain, active states, and alerts.
   - Default appearance locked to `AppearanceMode.DARK` so first launch opens directly into Pure Obsidian.
2. **45° Angular Chamfered Hardware Geometry (`Theme.kt` & `Components.kt`):**
   - Replaced Material 3 `RoundedCornerShape` definitions with `CutCornerShape` (`4dp`–`14dp`) and converted `NoopCard` to 45° chamfered brushed-gunmetal vertical gradient instrument plates (`10dp` top-start / bottom-end cuts with hairline bevel borders).
3. **Android Adaptive Launcher Icon & Branding (`res/` & `app/build.gradle.kts`):**
   - Replaced launcher icons with the MONOLITH F2-C sculpted gunmetal wing-M + crimson QRS emblem centered inside the 66% adaptive safe zone over `#000000` obsidian (`ic_monolith_foreground.png` + `ic_launcher_background.xml`).
   - Updated `app_name` and Glance widget labels (`MONOLITH Heart Rate`, `MONOLITH Stress`, `MONOLITH Compact`).

## Uploading the Binary APK to GitHub Releases

GitHub's MCP API only writes UTF-8 text files (not 22 MB binary APKs). To host the downloadable APK on this repository's **Releases** page:

1. Download `MONOLITH-android-v12.1.0.apk` from your chat attachment.
2. Go to **Releases → Draft a new release → Tag `v12.1.0-monolith` → Attach `MONOLITH-android-v12.1.0.apk` → Publish**.
3. Or run `scripts/build_monolith_from_noop.sh` locally / in GitHub Actions to rebuild directly from `ryanbr/noop`.
