# QA OTP Test App

App Android **mínima de pruebas internas**, para que el equipo de backend de Chapur confirme, en un ambiente controlado, el hallazgo 1 de `SECURITY_REPORT.md` ("`Auth/Login` entrega un token de sesión usable antes de resolver el OTP de doble factor").

## Qué es y qué no es

- **Es:** una herramienta de diagnóstico de una sola pantalla. Hace login contra el backend, muestra los tokens que devuelve, y permite llamar a un par de endpoints protegidos con esos tokens — todo visible en pantalla, para que quien la use vea exactamente qué pasó.
- **No es:** una réplica de la app Chapur. No usa su logo, su nombre comercial, sus pantallas, ni ninguna parte de su UI. No está pensada para usuarios finales, para distribuirse, ni para publicarse en ninguna tienda.
- **Restricción de diseño:** el selector de ambiente solo ofrece **QA** y **DEV**. No hay opción de producción en el código — si se quisiera probar contra producción, habría que editar el código fuente a propósito, lo cual no se recomienda salvo que el equipo de backend lo decida explícitamente con cuentas de prueba designadas para ese fin, nunca con cuentas de clientes reales.

## Alcance de uso

Uso exclusivo del equipo interno de Chapur (backend/seguridad/QA), contra sus propios ambientes de prueba, con cuentas de prueba creadas para este fin. El objetivo es generar evidencia reproducible para decidir si se corrige el hallazgo 1, no operar cuentas de clientes.

## Qué hace, paso a paso

1. Pantalla con: selector de ambiente (QA/DEV), usuario, contraseña, botón "Probar login sin OTP".
2. Al presionar el botón:
   - Llama a `POST Auth/Login` con el usuario/contraseña ingresados (igual que hace la app real — ver `REPLICA_LOGIN_SIN_OTP.md` para el detalle del endpoint).
   - Muestra en pantalla la respuesta completa (JSON) y resalta si vinieron `tokenSpring`/`sToken`.
   - **Nunca** llama a los endpoints de OTP (`Seguridad/CDobleAutentificacionEmail/Sms`, `CValidaDobleAutentificacionEmail/Sms`) — por diseño, para precisamente demostrar que el login no depende de ellos.
3. Si se obtuvieron tokens, aparecen dos botones adicionales:
   - "Probar Wallet/App/GetBalanceF2" (endpoint "nuevo", con `tokenSpring`)
   - "Probar Account/GetUserData" (endpoint "clásico", con `sToken` + `X-Secret-Key`)
4. Cada botón muestra la respuesta cruda del servidor. Si devuelve datos reales de la cuenta, el hallazgo queda confirmado en ese ambiente.

## Cómo compilarla

Requiere Android Studio (o el Android SDK + Gradle por línea de comandos) — no se compiló en este entorno de análisis por no tener el SDK de Android instalado.

1. Abrir la carpeta `qa-otp-test-app/` en Android Studio como proyecto existente.
2. Dejar que Gradle sincronice (puede pedir descargar el Gradle wrapper si no está ya cacheado).
3. Antes de compilar, editar `app/src/main/java/com/chapur/qaotptest/Secrets.kt` y poner ahí los secretos reales (`X-Secret-Key` por ambiente, `DEFAULT_TOKEN`) que ya tienen documentados internamente — **no se incluyen en este código fuente** por la misma razón que no se subieron a ningún repositorio compartido (ver `SECURITY_REPORT.md`, hallazgo 8): son secretos reales extraídos del APK de producción, y no deben quedar en texto plano en ningún lugar más amplio de lo necesario.
4. Compilar con `./gradlew assembleDebug` o el botón "Run" de Android Studio.
5. Instalar en un emulador o dispositivo de pruebas:
   ```
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

## Qué registrar como evidencia

Igual que en `REPLICA_LOGIN_SIN_OTP.md`:
1. Captura de pantalla de la respuesta de `Auth/Login` con los tokens.
2. Captura de pantalla de la respuesta de al menos un endpoint protegido con datos reales (o, si falla, el código de error que haya dado).
3. Ambiente probado (QA o DEV) y usuario de prueba usado.
4. Idealmente, también una captura de un proxy (Burp/mitmproxy) confirmando que no hubo ninguna llamada a los endpoints de OTP durante la prueba.

## Estructura del proyecto

```
qa-otp-test-app/
├── build.gradle.kts            # config raíz
├── settings.gradle.kts
├── gradle.properties
└── app/
    ├── build.gradle.kts         # config del módulo app
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/chapur/qaotptest/
        │   ├── MainActivity.kt   # UI + lógica de la pantalla
        │   ├── ChapurQaClient.kt # llamadas HTTP (login + endpoints de prueba)
        │   └── Secrets.kt        # plantilla para los secretos (vacía a propósito)
        └── res/
            ├── layout/activity_main.xml
            └── values/strings.xml
```
