# Land Rover OBD2 (Android)

An OBD2 dashboard for Land Rovers up to 2005, from the Series models to the Discovery 3 and first Range Rover Sport, as an Android app. Pick the vehicle from the drop-down at the top.

- Models with standard OBD2 connect to an ELM327 adapter for live gauges, fault codes, freeze frame and emissions readiness.
- Every fault code comes with likely causes (most likely first) and repair steps, plus tips for that model where they apply.
- Models without standard OBD2 (Series, Classic, Tdi and Td5 diesels and others) show a guide to their known problems and fixes instead.
- It installs alongside the other OBD2 apps (separate app ID `app.lrclassicobd`).

The dashboard is `app/src/main/assets/index.html`, the same page as the web version. Bluetooth is handled natively, so both classic (PIN-paired) and Bluetooth LE ELM327 adapters work. Every push to `main` builds a signed APK with GitHub Actions and publishes it as the **latest** release.

## Building in Android Studio

File → Open this folder, wait for the sync, then Build → Build App Bundle(s) / APK(s) → Build APK(s).
The APK lands in `app/build/outputs/apk/debug/`.
