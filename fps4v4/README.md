# FPS 4v4 (Android APK + navegador)

Shooter en primera persona 4 vs 4 con Three.js (motor 3D WebGL) empaquetado como APK con Capacitor.
Tú + 3 bots aliados (azul) contra 4 bots (rojo). Gana el primero a 30 bajas, o quien lidere a los 5 min.

## Armas
Rifle (auto) · Pistola · Escopeta (8 perdigones) · Francotirador (zoom x3)

## Controles
- Móvil: joystick izquierdo = moverte, arrastrar a la derecha = apuntar, 🔫 disparar, ⤒ saltar, R recargar, ARMA cambiar, CORRER.
- PC: WASD, ratón, clic, Espacio, Shift, R, 1-4 / Q / rueda para armas.

## APK
`dist/fps4v4-debug.apk` (firmado con clave debug; actívalo "instalar apps desconocidas").

Recompilar: `npm i && npx cap sync android && cd android && ANDROID_HOME=<sdk> ./gradlew assembleDebug`
Probar en PC: `cd www && python3 -m http.server 8000`
