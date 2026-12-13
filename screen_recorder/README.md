# Grabar Pantalla (Android)

Native screen recorder: MediaProjection → hardware MediaCodec (HEVC / H.264) → MP4 in `Movies/ScreenRecorder`.

- **Forced 120 fps** (never lowered; resolution is reduced instead if the encoder can't do it; repeated frames keep the stream at 120 fps on 60 Hz screens), native resolution, VBR at a high bitrate (~0.2–0.3 bits/pixel/frame, clamped to what the encoder supports).
- The app only requests what the hardware encoder reports it can do (`areSizeAndRateSupported`). If 120 fps at native
  resolution is not supported it tries the other codec, then lower resolution **at the same fps**, and only then lower fps.
  The notification and the result screen show what was actually used and the measured average fps.
- Audio: none, microphone, or internal audio (apps/games, Android 10+).
- Android 10+ (minSdk 29). No third‑party dependencies.

120 fps in the file requires the screen itself to run at 120 Hz while recording.

## Build
```
echo "sdk.dir=$ANDROID_HOME" > local.properties
./gradlew assembleRelease   # app/build/outputs/apk/release/app-release.apk (debug-signed, installable)
```
Or run the *Build Screen Recorder APK* GitHub Action and download the artifact.

## Design
Custom futuristic UI (no libraries): animated neon background, splash animation, bottom navigation (Grabar / Galería / Ajustes), floating bubble with timer, pause and stop.
Icons: Material Design Icons (Apache-2.0, see `ICONS_LICENSE_Apache-2.0.txt`). Backgrounds are generated in code.
