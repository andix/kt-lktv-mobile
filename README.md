# LKTV - Android TV Streaming App

Aplikasi Android TV untuk menonton live streaming video menggunakan WebView.

## Fitur

- Input URL streaming custom
- Default URL: `https://tv3.nontondrama.my/`
- WebView full-screen mode landscape
- Navigasi D-pad remote TV
- Back button: tekan sekali untuk history back, tahan untuk keluar
- Support JavaScript, DOM storage, dan media playback otomatis

## Struktur App

| Activity | Fungsi |
|---|---|
| `SplashActivity` | Layar pembuka (2.5 detik) |
| `MainActivity` | Input URL streaming |
| `WebViewActivity` | Pemutar video via WebView |

## Requirement

- Android TV / Android 5.0+ (minSdk 21)
- Target SDK 35

## Tech Stack

- Kotlin
- AndroidX Leanback
- WebView
- ViewBinding

## Build

```bash
./gradlew assembleRelease
```

## Install

```bash
adb install app/build/outputs/apk/release/app-release.apk
```
