# MONOLITH // Autonomous Biometric Engine

High-contrast, obsidian-and-gunmetal Jetpack Compose UI redesign of **NOOP v12.1.0**, anchored to the sculpted 3D wing-M emblem and glowing crimson QRS pulse identity.

## Repository Structure

- **`app/`** — Native Android Jetpack Compose app (Material 3 + custom 45° chamfered brushed-gunmetal instrument plates, real-time Canvas QRS ECG waveform, tabular telemetry readouts, and all five core views: **Today**, **Sleep**, **Vitals**, **Live**, **Coach**).
- **`design/tokens.json`** — Canonical color, surface, typography, and chamfer geometry tokens (supporting both *Hybrid Tactical* and *Strict Obsidian* modes).
- **`docs/index.html`** — Interactive mobile prototype ready for **GitHub Pages** (`Settings → Pages → Branch: main /docs`).
- **`scripts/android-build.yml`** — Ready-to-use GitHub Actions workflow template (move to `.github/workflows/android-build.yml` to auto-build debug APKs on push).

## Visual System

| Token | Hex | Role |
| :--- | :--- | :--- |
| Pure Obsidian | `#000000` | Primary canvas & OLED zero-emission ground |
| Elevated Slate | `#0D0F12` | Recessed telemetry plates & instrument cards |
| Gunmetal Steel | `#23282E` | Faceted bevel borders & hardware controls |
| Brushed Titanium | `#5C646E` | Secondary metadata & inactive chrome |
| Machined Silver | `#DCE2E8` | Primary typography & tabular readouts |
| Peak-Strain Crimson | `#E10600` | Active QRS waveform, strain ceiling & threshold bars |
| Ember Glow | `#FF2A24` | Peak pulse highlights & CNS alert indicators |

## Building the Android APK

1. Open the repository in **Android Studio (Ladybug or newer)** with JDK 17.
2. Sync Gradle and run `:app:assembleDebug` (or move `scripts/android-build.yml` to `.github/workflows/android-build.yml` to build via GitHub Actions).

## Live Prototype Preview

Enable **GitHub Pages** in repository **Settings → Pages → Source: `main` / `/docs`** to run the interactive UI prototype directly on desktop or mobile.
