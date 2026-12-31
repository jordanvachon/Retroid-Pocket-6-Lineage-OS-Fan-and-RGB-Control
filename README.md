# RP6 Utility

<div align="center">

**Fan control, CPU tuning, RGB lighting and display settings for Retroid Pocket 6**

[![License](https://img.shields.io/badge/license-GPLv3-green.svg)](LICENSE)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9+-purple.svg)](https://kotlinlang.org/)
[![Compose](https://img.shields.io/badge/Compose-1.6+-blue.svg)](https://developer.android.com/jetpack/compose)

</div>

## Overview

RP6 Utility is a power user app for the **Retroid Pocket 6** (and Retroid 6-Lineage family) handheld. It gives you direct control over:

- Fan control with smart temperature-based curves
- CPU mode tuning (Power Saving, Balanced, Ultra, Adaptive)
- Joystick RGB lighting with 17 modes
- Display refresh rate switching (60/90/120 Hz)
- Performance overlay with FPS and temperature monitoring
- Quick settings tiles for one-tap control

> **Root Required:** All hardware control features require root access (Magisk/KernelSU).

## Features

### Fan Control
- Off, Quiet, Smart, Sport, Max, and Custom modes
- Custom temperature/level curve builder
- Improved smart mode: 75-79C=level 4, 80-84C=ramp 4-6, 85C+=level 8

### CPU Modes
- POWER_SAVING, BALANCED, ULTRA, ADAPTIVE

### RGB Lighting
- 17 modes: Static colors + Effects (Breathing, Rainbow, Pulse, Wave, Chase, Fire, Meteor, Starlight, Random Cycle)
- Adjustable brightness (0-8)

### Performance Overlay
- Real-time FPS, temperature, CPU usage, memory stats

## Installation

From source, open pp_project/ in Android Studio or run:
`
./gradlew assembleRelease
`

The APK will be at: pp_project/app/build/outputs/apk/release/app-release-unsigned.apk

## Requirements

- Retroid Pocket 6 / RP6 LineageOS
- Root: Magisk or KernelSU
- Android 12+ (API 26+)

### Permissions

- FOREGROUND_SERVICE - Background service
- WRITE_SECURE_SETTINGS - CPU mode switching
- SYSTEM_ALERT_WINDOW - Performance overlay
- RECEIVE_BOOT_COMPLETED - Boot recovery
- POST_NOTIFICATIONS - Status bar notification

## License

GNU General Public License v3.0

## Credits

Based on [Retroid Pocket 6 LineageOS Fan & RGB Control](https://github.com/hasan-ege/Retroid-Pocket-6-Lineage-OS-Fan-and-RGB-Control) by hasan-ege.

RP6 Utility is a fork with package rebranding, smart fan fix, and feature improvements.
