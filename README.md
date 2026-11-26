# Cyber Suraksha

**Tagline:** Your Digital Safety, Our Priority.  
**App Developer:** UBAID BHAI  
**Version:** 1.0  
**Package ID:** `com.aistudio.cybersuraksha.kzmpxq`

## Overview
Cyber Suraksha is a native Android cybersecurity education and digital safety application built with Kotlin, Jetpack Compose, Material 3, Room, DataStore, CameraX + ML Kit, and Firebase AI Logic (`gemini-3.8-flash` with App Check).

## Implemented Features
- **Home Dashboard**: Adaptive dashboard with progress HUD and developer credit footer.
- **Link Safety Checker**: On-device URL heuristic analyzer checking HTTPS, raw IP hosts, `@` tricks, Punycode (`xn--`), shorteners, risky TLDs, and brand impersonation with an explicit non-guarantee disclaimer.
- **Scam Awareness**: Interactive lessons on phishing, fake login pages, UPI/payment scams, red-flag message analysis, and 1930 cybercrime helpline guidance.
- **QR Scanner**: CameraX + ML Kit QR scanner with runtime `CAMERA` permission, preview-before-open, and URL heuristic inspection.
- **IP Information**: On-device private IP interface inspection, zero secret IP collection, optional user-consented public IP lookup, and IP vs GPS explanation.
- **Location Privacy Demo**: Consent-first educational location sharing (`ACCESS_COARSE_LOCATION`) with an immediate Stop Sharing control.
- **Ethical Hacking Academy**: 9 structured learning modules with terminal examples, ethics notes, interactive quizzes, and local Room persistence.
- **Cyber Practice Lab**: 9 simulated defensive challenges across Beginner, Intermediate, and Advanced tiers with hints and XP tracking.
- **AI Cyber Assistant**: Streaming Hinglish/English/Hindi cybersecurity tutor powered by Firebase AI Logic and App Check with zero API keys in code.
- **Settings & About Us**: Language switcher (Hinglish / English / Hindi), Dark Theme toggle, Privacy Policy, Developer Credit, and Clear App Data.

## Testing & Verification
Run local unit and Robolectric tests:
```bash
gradle :app:testDebugUnitTest
```
Build debug APK:
```bash
gradle :app:assembleDebug
```
