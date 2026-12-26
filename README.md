# Muse AI Hub — Android project

A native Android starter project for a multi-provider AI account launcher.

## Included in this first source version
- Muse, ChatGPT, Gemini, Claude and Other AI provider tabs.
- 50 Muse account slots displayed on the home screen.
- Add, rename and remove Muse slots; slot names persist locally.
- WebView session screen, return-to-account-list control and swipe-to-return gesture.
- Android runtime microphone permission request and WebView audio-capture permission bridge.
- Muse website address can be entered in-app because the exact Muse service URL has not yet been confirmed.

## Important limitations
- This repository contains source code, NOT a compiled or device-tested APK.
- Independent login sessions per account slot are NOT implemented. WebView cookies and website storage are shared by the app.
- Provider chat history remains with each provider's website; this app does not sync it.
- Voice behavior depends on the provider website, Android System WebView version and device support.
- No cloud sync, API key storage, proxying, or provider-limit bypass is included.

## Build
Open the project in Android Studio with JDK 17 and Android SDK 35, then build the app debug APK.
