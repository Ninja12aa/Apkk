# City Market 19.0.14 - selector de 2 cuentas

Parche sobre el APK descompilado (apktool `d -s`):
- `AndroidManifest.xml`: Application -> `mx.acct.App`, permiso `KILL_BACKGROUND_PROCESSES`,
  `mx.acct.SwitchActivity` (launcher, proceso `:switch`) y `<meta-data android:name="android.app.shortcuts">` en MainActivity.
- `acct_shortcuts.xml` va en `res/xml/`; agregar strings `acct_label`, `acct1_label`, `acct2_label`.
- Compilar `src/` con javac + D8 y añadir el dex como `classes4.dex`; alinear con `tools/align_add.py`; firmar con `tools/Sign.java` (apksig).
Los APKs generados no se versionan (`out/`).
