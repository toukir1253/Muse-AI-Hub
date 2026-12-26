# Muse AI Hub — Android project

A native Android starter app for launching multiple AI provider websites.

## Implemented in this build
- Muse, ChatGPT, Gemini, Claude and Other AI provider tabs.
- 50 Muse account slots on the home screen.
- Add, rename and remove Muse slots; Muse slot names persist locally.
- WebView screen with return-to-account-list control and swipe-to-return gesture.
- Android runtime microphone permission request and WebView audio-capture permission bridge.
- Muse website address entry inside the app (the exact official Muse URL is still required).

## Build status
- GitHub Actions debug APK build completed successfully on 26 December 2026.
- Artifact: `Muse-AI-Hub-debug-apk`.
- This is a debug APK. It has not yet been installed and tested on the user's Redmi device.

## Known limitations — not presented as finished
- **Independent account sessions are not implemented.** WebView cookies and website storage are shared, so signing into one slot may affect another.
- Chat history stays with the provider website; this app does not sync or copy it.
- Microphone permission is bridged, but real voice operation still requires testing with the correct Muse URL, provider site, Android System WebView and device.
- ChatGPT/Gemini/Claude/Other AI currently open their public websites; this is not a native API integration.
- No cloud sync, API key storage, proxying, or provider-limit bypass is included.

## Build locally
Open the project in Android Studio with JDK 17 and Android SDK 35, then build the app debug APK.
