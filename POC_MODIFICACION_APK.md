# Metodología para reproducir el bypass de OTP (hallazgo #1) modificando la app

**Objetivo de este documento:** describir, paso a paso, cómo armar una prueba de concepto (PoC) controlada para confirmar o descartar el hallazgo 1 de `SECURITY_REPORT.md` ("el token de sesión se emite en `Auth/Login` antes de resolver el OTP").

**Antes de usar esto:**
- Solo contra un ambiente de **pruebas propio** (QA/DEV de Chapur) y con **cuentas de prueba creadas para este fin**. Nunca contra producción, ni contra cuentas de terceros, ni sin autorización explícita del dueño del sistema.
- El objetivo es **generar evidencia para que el equipo de backend corrija el hallazgo**, no explotar cuentas reales.
- Documentar cada paso (capturas de Burp/Proxyman, logs, hashes del APK modificado) para el reporte final.

Hay dos caminos. El primero (instrumentación dinámica) es el recomendado: no modifica el APK, es reversible y más rápido de preparar. El segundo (parche estático con apktool) sirve cuando se necesita un APK que se comporte así de forma persistente, por ejemplo para dejarlo instalado y probar varias veces sin repetir el hook.

---

## Camino A (recomendado): instrumentación dinámica con Frida — sin modificar el APK

### Por qué este camino primero
No requiere firmar ni reinstalar nada distinto al APK original firmado por Chapur; solo se adjunta un agente en tiempo de ejecución. Es el método estándar en pentesting de apps móviles y deja el APK intacto.

### Herramientas
- `frida-server` (en el dispositivo/emulador, rooteado o con `objection patchapk` si no hay root)
- `frida-tools` / `objection` en la máquina de pruebas
- El APK original: `Chapur_6.6.58.apk`

### Pasos
1. Instalar la app original (sin modificar) en un emulador o dispositivo de pruebas rooteado, apuntando al ambiente QA (`core/data/models/utils/GlobalKeysExtensionKt.java` controla el ambiente; normalmente hay un build variant o flag que selecciona QA/DEV en vez de producción — confirmarlo con el equipo de build antes de instalar).
2. Levantar `frida-server` en el dispositivo y conectar desde la máquina:
   ```
   frida-ps -U | grep chapur
   ```
3. Hookear el punto exacto donde el cliente decide pedir el OTP, para comprobar que **aunque se intercepte y se impida esa decisión, el token ya es usable**. El método relevante es:
   `chapur.imasd.com.chapurandroid.view.fragment.login.LoginFragment.preInitTwoFactor(UserResponse, boolean)`

   Script de ejemplo (`bypass_otp.js`):
   ```javascript
   Java.perform(function () {
       var LoginFragment = Java.use(
           "chapur.imasd.com.chapurandroid.view.fragment.login.LoginFragment"
       );
       LoginFragment.preInitTwoFactor.implementation = function (userResponse, flag) {
           console.log("[*] preInitTwoFactor interceptado: se omite la pantalla de OTP");
           // No llamamos a la implementación original.
           // En su lugar, forzamos el mismo camino que sigue la app
           // cuando NO pide OTP (dispositivo reconocido + 2FA previo exitoso):
           this.continueFlowLogin(false);
       };
   });
   ```
   ```
   frida -U -f chapur.imasd.com.chapurandroid -l bypass_otp.js --no-pause
   ```
4. Hacer login con una cuenta de prueba con 2FA activo y un dispositivo "nuevo" (para forzar que normalmente pida OTP).
5. Observar con un proxy (Burp/mitmproxy/Proxyman) las llamadas de red: se debe ver `Auth/Login` respondiendo con `sToken`/`tokenSpring`, y **ninguna llamada** a `Seguridad/CDobleAutentificacionEmail`/`CValidaDobleAutentificacionEmail`.
6. Con la app ya en la pantalla principal (bypass exitoso en el cliente), confirmar en el proxy que las llamadas subsecuentes (`Wallet/App/GetBalanceF2`, `Account/GetUserData/{user_id}`, etc.) usan ese `sToken`/`tokenSpring` y **responden con datos reales**.
   - Si responden con datos: el servidor no está condicionando el token al OTP → hallazgo 1 confirmado en servidor.
   - Si responden con 401/403: el servidor sí lo está validando por otra vía (p. ej. un claim dentro del JWT, o una bandera de servidor ligada al `numiden`) y el hallazgo se reduce a "el cliente no fuerza el OTP pero el servidor lo compensa" — igual vale la pena documentarlo porque el diseño sigue siendo frágil (ver hallazgo 5), pero deja de ser crítico.

### Variante aún más directa (sin tocar la UI)
En lugar de hookear el fragment, se puede reproducir `Auth/Login` fuera de la app por completo, con Burp/Postman/`curl`, replicando el `RequestBase` (ver `data/remote/models/request/RequestBase.java` y `UserLoginRequest.java` para el formato exacto de payload) contra la URL base de QA (`core/data/models/utils/GlobalKeysExtensionKt.java`). Esto evita tocar el APK y es la forma más limpia de reportarlo: demuestra que el bypass no depende de modificar la app, sino de que el servidor nunca exige el OTP.

---

## Camino B: parche estático del APK con apktool (para un PoC persistente/reinstalable)

Usar este camino solo si se necesita un APK que reproduzca el bypass sin agente de Frida corriendo (por ejemplo, para entregarlo como evidencia instalable, o para probar en un dispositivo sin root/Frida).

> **Documentación detallada de este camino, con el bytecode real del método a parchar:** ver `POC_PARCHE_APKTOOL_OTP.md`.

### Herramientas necesarias
Ninguna está instalada en este entorno de análisis; en una máquina de pruebas con Android SDK se instalan así:

| Herramienta | Uso | Obtención |
|---|---|---|
| `apktool` | Desensamblar/reensamblar el APK a/desde smali | `https://apktool.org` (requiere Java) |
| `zipalign` | Alinear el ZIP tras reempaquetar | parte del Android SDK Build-Tools |
| `apksigner` | Firmar el APK modificado | parte del Android SDK Build-Tools |
| `adb` | Instalar y depurar en el dispositivo/emulador | Android SDK Platform-Tools |
| keystore propio | Firma del APK modificado (no se puede reutilizar la firma original de Chapur) | `keytool -genkeypair -v -keystore test.jks -keyalg RSA -keysize 2048 -validity 3650 -alias testkey` |

### Pasos

**1. Desensamblar**
```
apktool d Chapur_6.6.58.apk -o chapur_mod
```
Esto genera carpetas `smali`, `smali_classes2` … `smali_classes7` (una por cada `classes*.dex` del APK) y los recursos (`res/`, `AndroidManifest.xml` ya legible).

**2. Ubicar el smali de la clase objetivo**
```
grep -rl "class LoginFragment;" chapur_mod/smali*/chapur/imasd/com/chapurandroid/view/fragment/login/
```
Dentro de `LoginFragment.smali`, ubicar el método:
```
.method private final addLogicalProcessStartValidationLogin(Lchapur/imasd/com/chapurandroid/data/remote/models/response/auth/UserResponse;)V
```
y, dentro de él, las invocaciones a `preInitTwoFactor(...)` (equivalentes a las líneas 266 y 287 del Java reconstruido en `SECURITY_REPORT.md`).

**3. Reemplazar la llamada a `preInitTwoFactor` por `continueFlowLogin`**
En smali, una invocación se ve aproximadamente así (los nombres de registro varían según la compilación real; hay que leer el método completo para usar los registros correctos):
```smali
invoke-direct {p0, v0, v1}, Lchapur/imasd/com/chapurandroid/view/fragment/login/LoginFragment;->preInitTwoFactor(Lchapur/imasd/com/chapurandroid/data/remote/models/response/auth/UserResponse;Z)V
```
Se cambia por una llamada a `continueFlowLogin`, que es el método que la propia app usa cuando decide **no** pedir OTP:
```smali
invoke-direct {p0, v1}, Lchapur/imasd/com/chapurandroid/view/fragment/login/LoginFragment;->continueFlowLogin(Z)V
```
(`continueFlowLogin` toma un `boolean`, no un `UserResponse` — ajustar los registros/firma exacta leyendo el smali real antes de editar; este bloque es ilustrativo, no un diff listo para pegar).

**4. Reempaquetar**
```
apktool b chapur_mod -o chapur_mod_unsigned.apk
```

**5. Alinear y firmar con un keystore de prueba**
```
zipalign -p -f 4 chapur_mod_unsigned.apk chapur_mod_aligned.apk
apksigner sign --ks test.jks --out chapur_mod_signed.apk chapur_mod_aligned.apk
```

**6. Instalar**
Como la firma cambia, no se puede usar `adb install -r` sobre la app original: hay que desinstalar primero (o instalar en un dispositivo/emulador limpio).
```
adb uninstall chapur.imasd.com.chapurandroid
adb install chapur_mod_signed.apk
```

**7. Probar**
Igual que en el Camino A, paso 4-6: iniciar sesión con cuenta de prueba y verificar con un proxy si las llamadas protegidas responden con datos reales sin haber pasado por el OTP.

### Nota importante sobre este camino
Que este parche sea tan sencillo de aplicar —sin que la app lo detecte ni lo bloquee— **es en sí mismo evidencia del hallazgo 4/7** del reporte: la app no tiene verificación de integridad (`Play Integrity`/`SafetyNet`), detección de root, ni validación de firma en tiempo de ejecución. Eso debería incluirse como hallazgo adicional si no se agrega una defensa de este tipo.

---

## Qué registrar como evidencia para el reporte final
1. Capturas del proxy mostrando `Auth/Login` → respuesta con `sToken`/`tokenSpring`.
2. Capturas mostrando que **no** hubo llamada a `CDobleAutentificacionEmail/Sms` ni a `CValidaDobleAutentificacionEmail/Sms` antes de usar ese token.
3. Capturas de al menos un endpoint protegido (`Wallet/App/GetBalanceF2` o `Account/GetUserData/{user_id}`) respondiendo con datos reales usando ese token.
4. Hash SHA-256 del APK usado en la prueba (original o modificado) y versión de Chapur.
5. Ambiente contra el que se probó (debe ser QA/DEV, nunca producción) y cuenta de prueba usada (sin datos reales de clientes).

## Recomendación de fondo
Independientemente del resultado de la PoC, el diseño correcto —detallado en el hallazgo 1 del reporte— es que el servidor no emita `sToken`/`tokenSpring` utilizables hasta que el OTP se valide cuando el dispositivo/usuario lo requiera. Esa corrección en el backend vuelve irrelevante cualquier bypass del lado del cliente, incluidos los dos caminos descritos aquí.
