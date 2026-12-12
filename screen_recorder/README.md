# Screen Recorder (Android)

Native screen recorder: MediaProjection → hardware MediaCodec (HEVC / H.264) → MP4 in `Movies/ScreenRecorder`.

- Up to **120 fps**, native resolution, VBR at a high bitrate (~0.2–0.3 bits/pixel/frame, clamped to what the encoder supports).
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
