# Parche estático con apktool para reproducir el bypass de OTP — Chapur 6.6.58

Este documento desarrolla, con el máximo detalle posible a partir del análisis estático ya hecho, **solo el Camino B** mencionado en `POC_MODIFICACION_APK.md`: modificar directamente el APK (vía smali) para que el login nunca pida el OTP, y así comprobar si el backend lo exige realmente o no.

**Uso exclusivo:** ambiente de pruebas propio (QA/DEV de Chapur), con cuentas de prueba creadas para este fin. No usar contra producción ni contra cuentas que no sean propias. El resultado de esta prueba debe registrarse como evidencia para el hallazgo 1 de `SECURITY_REPORT.md` y servir para que backend corrija el diseño, no para acceder a cuentas reales.

---

## 1. Qué vamos a modificar exactamente

El método objetivo es:

```
chapur.imasd.com.chapurandroid.view.fragment.login.LoginFragment
  → private final void addLogicalProcessStartValidationLogin(UserResponse)
```

Este método corre justo después de que `Auth/Login` respondió correctamente (usuario/contraseña válidos) y ya guardó el token de sesión (ver hallazgo 1). Decide, con lógica puramente local, si navegar hacia la pantalla de OTP (`preInitTwoFactor(...)`) o seguir derecho a la app (`continueFlowLogin(...)`).

Usando Androguard sobre el DEX real del APK (`classes*.dex` dentro de `Chapur_6.6.58.apk`) obtuve el bytecode Dalvik exacto de este método — es decir, no es una reconstrucción aproximada como el Java del resto del reporte, sino las instrucciones reales que corren en el dispositivo. Las tres invocaciones relevantes son:

```
# "if-eqz v2, +04dh"  → si el dispositivo NO es nuevo, salta a esta rama:
...
108: iput-boolean v4, v14, LoginFragment;->requireReeAuthInsecurePass:Z
109: invoke-direct {v14, v15, v3}, LoginFragment;->preInitTwoFactor(UserResponse;Z)V   # <-- PATCH 1
110: goto +5ch

111: if-nez v7, +008h
112: iput-boolean v4, v14, LoginFragment;->requireReeAuthInsecurePass:Z
113: invoke-direct {v14, v15, v4}, LoginFragment;->preInitTwoFactor(UserResponse;Z)V   # <-- PATCH 2
114: goto +54h

115: iput-boolean v3, v14, LoginFragment;->requireReeAuthInsecurePass:Z
116: invoke-direct {v14, v4}, LoginFragment;->continueFlowLogin(Z)V                    # <-- éste es el camino "sin OTP" que ya existe en la app
117: goto +4eh
```

Notas de registros (válidas para esta compilación; en el smali real que genere `apktool` los nombres pueden variar ligeramente — verificar siempre contra el contexto, no copiar a ciegas):
- `v14` = `this` (la instancia de `LoginFragment`, equivalente a `p0` en smali).
- `v15` = el parámetro `UserResponse` del método.
- `v3` = constante `1` (`true`), definida antes en el método con `const/4 v3, 1`.
- `v4` = constante `0` (`false`), definida antes en el método con `const/4 v4, 0`.

Es decir: las instrucciones 109 y 113 llaman a `preInitTwoFactor(userResponse, true/false)` — la pantalla de OTP —, mientras que la 116 llama a `continueFlowLogin(false)` — el camino que la propia app ya usa cuando decide que **no** hace falta OTP (dispositivo reconocido + 2FA exitoso previo).

El parche consiste en que las instrucciones 109 y 113 dejen de llamar a `preInitTwoFactor` y en su lugar llamen a `continueFlowLogin`, igual que la 116.

---

## 2. Herramientas necesarias

Ninguna de estas está instalada en este entorno de análisis (se confirmó: no hay `apktool`, `zipalign`, `apksigner`, `frida`; solo `jarsigner`). Instalarlas en una máquina de pruebas con JDK 11+ y Android SDK:

| Herramienta | Para qué | Cómo obtenerla |
|---|---|---|
| **apktool** (≥ 2.9) | Desensamblar el APK a smali y volver a empaquetarlo | `https://apktool.org/` — descargar el `.jar` y el wrapper, o `brew install apktool` / `apt install apktool` según el sistema |
| **Android SDK Build-Tools** | Trae `zipalign` y `apksigner` | Vía Android Studio → SDK Manager → "Android SDK Build-Tools", o `sdkmanager "build-tools;34.0.0"` |
| **JDK** | Para correr `apktool`, `apksigner`, `keytool` | JDK 11 o superior |
| **keystore de prueba** | Firmar el APK modificado (la firma original de Chapur no se puede reutilizar) | se genera en el paso 5 con `keytool` |
| **adb** | Instalar y depurar en el dispositivo/emulador de pruebas | Android SDK Platform-Tools |
| Proxy de intercepción (Burp Suite / mitmproxy) | Confirmar en la red qué llamadas hace la app ya parchada | opcional pero muy recomendable para la evidencia |

---

## 3. Paso a paso

### 3.1. Desensamblar el APK

```bash
apktool d Chapur_6.6.58.apk -o chapur_mod
```

Esto crea `chapur_mod/` con:
- `AndroidManifest.xml` ya legible (sin binario AXML)
- `res/` con los recursos decodificados
- `smali/`, `smali_classes2/` … `smali_classes7/` — una carpeta por cada `classes*.dex` del APK (la app trae 7, según el análisis previo)

### 3.2. Ubicar el archivo smali correcto

`LoginFragment` puede caer en cualquiera de los 7 `smali_classesN`. Buscarlo así:

```bash
grep -rl "class LoginFragment;" chapur_mod/smali*/chapur/imasd/com/chapurandroid/view/fragment/login/ \
  || find chapur_mod -path "*view/fragment/login/LoginFragment.smali"
```

Abrir ese `LoginFragment.smali` y buscar la firma exacta del método:

```bash
grep -n "addLogicalProcessStartValidationLogin" chapur_mod/smali*/chapur/imasd/com/chapurandroid/view/fragment/login/LoginFragment.smali
```

Debe aparecer una línea tipo:
```smali
.method private final addLogicalProcessStartValidationLogin(Lchapur/imasd/com/chapurandroid/data/remote/models/response/auth/UserResponse;)V
```

### 3.3. Leer el método completo antes de tocar nada

**Importante:** los nombres de registro (`v0`, `v1`, `p0`, …) y los offsets de los `goto`/`if-eqz` que genere `apktool` sobre el DEX real **no van a coincidir exactamente** con los números de línea de este documento (que vienen de un disassembly hecho con Androguard, con su propia numeración). Antes de editar:

1. Leer el método `addLogicalProcessStartValidationLogin` completo en el smali real.
2. Ubicar, dentro de él, las **dos** invocaciones a `preInitTwoFactor` (equivalen a las instrucciones 109 y 113 de la sección 1) y la **una** invocación a `continueFlowLogin` que ya existe más abajo en el mismo método (equivale a la instrucción 116).
3. Anotar qué registro usa esa llamada a `continueFlowLogin` existente para su único argumento booleano (en el disassembly de referencia es `v4`, que vale `false`/`0`) — ese es el patrón a copiar.

Cada invocación a `preInitTwoFactor` en smali real debe verse aproximadamente así (dos registros de argumento — la instancia `UserResponse` y un booleano — más el objeto receptor implícito en `invoke-direct`):

```smali
invoke-direct {p0, v15, v3}, Lchapur/imasd/com/chapurandroid/view/fragment/login/LoginFragment;->preInitTwoFactor(Lchapur/imasd/com/chapurandroid/data/remote/models/response/auth/UserResponse;Z)V
```

### 3.4. Aplicar el parche

Cambiar **cada una** de las dos invocaciones a `preInitTwoFactor(UserResponse;Z)` por una invocación a `continueFlowLogin(Z)`, usando el mismo patrón que la llamada a `continueFlowLogin` que ya existe en el método (mismo receptor `p0`/`this`, y como argumento booleano usar el registro que en esa línea vale `false` — revisar con qué `const/4 vX, 0` se definió en ese bloque; en el disassembly de referencia es `v4`):

**Antes:**
```smali
invoke-direct {p0, v15, v3}, Lchapur/imasd/com/chapurandroid/view/fragment/login/LoginFragment;->preInitTwoFactor(Lchapur/imasd/com/chapurandroid/data/remote/models/response/auth/UserResponse;Z)V
```

**Después:**
```smali
invoke-direct {p0, v4}, Lchapur/imasd/com/chapurandroid/view/fragment/login/LoginFragment;->continueFlowLogin(Z)V
```

Repetir el mismo cambio para la segunda invocación a `preInitTwoFactor` (la que en el disassembly de referencia usa `v4` como segundo argumento en vez de `v3` — el registro booleano de `preInitTwoFactor` no importa para el parche, porque de todas formas se descarta: `continueFlowLogin` solo necesita el booleano "false" para seguir el camino sin OTP).

**Qué NO hacer:** no borrar simplemente la línea `invoke-direct ... preInitTwoFactor` sin reemplazarla por algo — el verificador de bytecode de Android (`dex2oat`/ART) puede rechazar un método cuyo flujo de control quede inconsistente (registros no inicializados en una rama, conteo de instrucciams roto, etc.). Siempre sustituir por una invocación válida con la aridad correcta, como se muestra arriba.

### 3.5. (Opcional) Confirmar con `baksmali`/`smali` que el método sigue siendo válido

Si se tiene `smali`/`baksmali` por separado (vienen empaquetados dentro de apktool, pero también existen como jars sueltos), se puede recompilar solo esa clase antes de reempaquetar todo el APK, para detectar errores de sintaxis más rápido:

```bash
java -jar smali.jar assemble chapur_mod/smali*/chapur/imasd/com/chapurandroid/view/fragment/login/LoginFragment.smali -o LoginFragment_test.dex
```

Si falla, el error indica la línea exacta con el problema de sintaxis/aridad.

### 3.6. Reempaquetar el APK

```bash
apktool b chapur_mod -o chapur_mod_unsigned.apk
```

Si `apktool` reporta errores de recursos (no debería, porque no tocamos `res/` ni `AndroidManifest.xml`), revisar que no se haya editado nada fuera de `LoginFragment.smali`.

### 3.7. Generar un keystore de prueba (una sola vez)

```bash
keytool -genkeypair -v \
  -keystore test-release.jks \
  -keyalg RSA -keysize 2048 -validity 3650 \
  -alias chapur-test-key
```
(va a pedir una contraseña y datos de "distinguished name"; cualquier valor sirve, es solo para la prueba).

### 3.8. Alinear y firmar

```bash
# alinear el zip para que Android pueda mapear los recursos en memoria eficientemente
zipalign -p -f 4 chapur_mod_unsigned.apk chapur_mod_aligned.apk

# firmar con el keystore de prueba
apksigner sign \
  --ks test-release.jks \
  --ks-key-alias chapur-test-key \
  --out chapur_mod_signed.apk \
  chapur_mod_aligned.apk

# verificar que la firma quedó bien
apksigner verify chapur_mod_signed.apk
```

### 3.9. Instalar en el dispositivo/emulador de pruebas

Como la firma del APK cambió (ya no es la de Chapur), Android no deja actualizar una instalación existente de la app original sobre esta versión parchada. Hay que partir de un dispositivo/emulador limpio o desinstalar primero:

```bash
adb uninstall chapur.imasd.com.chapurandroid   # si ya estaba instalada la original
adb install chapur_mod_signed.apk
```

Confirmar que el dispositivo/emulador de pruebas está apuntando al ambiente QA/DEV de Chapur (ver `GlobalKeysExtensionKt.java` para cómo la app selecciona el ambiente) y **no** a producción.

### 3.10. Ejecutar la prueba

1. Abrir la app parchada e iniciar sesión con una cuenta de prueba que tenga 2FA activo, idealmente en un "dispositivo nuevo" para esa cuenta (para que, sin el parche, normalmente pidiera OTP).
2. Con el proxy de intercepción corriendo, observar las llamadas de red:
   - Debe verse `Auth/Login` respondiendo con `sToken`/`tokenSpring` no vacíos.
   - **No** debe aparecer ninguna llamada a `Seguridad/CDobleAutentificacionEmail`, `CDobleAutentificacionSms`, `CValidaDobleAutentificacionEmail` ni `CValidaDobleAutentificacionSms`.
   - La app debe llegar directo a la pantalla principal, sin mostrar jamás la pantalla de código OTP.
3. Dentro de la pantalla principal, generar tráfico hacia endpoints protegidos, por ejemplo:
   - `Wallet/App/GetBalanceF2`
   - `Account/GetUserData/{user_id}`
   - `Wallet/App/ProductsList/{user_id}/{categoryType}`
4. Revisar las respuestas en el proxy:
   - **Si responden con datos reales de la cuenta:** el servidor no está exigiendo el OTP para considerar la sesión válida → **hallazgo 1 confirmado**.
   - **Si responden 401/403 o un error de autorización:** el servidor sí está validando el 2FA por otra vía (p. ej. un claim dentro del JWT, un flag ligado al `numiden` consultado en cada request) → el parche del cliente no alcanza para bypassear el OTP; documentarlo igual, porque sigue siendo una señal de diseño frágil (ver hallazgo 5 del reporte), pero deja de ser crítico.

### 3.11. Qué guardar como evidencia

- El APK modificado (`chapur_mod_signed.apk`) y su hash SHA-256.
- El `LoginFragment.smali` modificado (diff contra el original desensamblado, sin parchar).
- Capturas del proxy de todos los pasos del punto 3.10.
- Versión y build (QA/DEV) del backend contra el que se probó, y la cuenta de prueba usada.

---

## 4. Por qué este parche es tan simple de aplicar (hallazgo relacionado)

Que alcance con cambiar dos invocaciones de método en smali, sin que la app detecte la modificación ni se niegue a arrancar, confirma otro punto ya señalado en `SECURITY_REPORT.md` (hallazgos 4 y 7): **no hay verificación de integridad de la app** (ni Play Integrity API, ni SafetyNet Attestation, ni comprobación de la firma del APK en tiempo de ejecución, ni detección de root/depurador). Cualquier recomendación de remediación para el hallazgo 1 debería ir acompañada de una defensa de este tipo, para que un parche como este, aunque ya no sirva para nada (si el backend corrige el hallazgo 1), al menos sea detectado y bloqueado por la propia app.

## 5. Recomendación de fondo

Esta prueba sirve para generar evidencia, pero la corrección real no está en el cliente: es el backend quien debe dejar de emitir `sToken`/`tokenSpring` utilizables en `Auth/Login` hasta que el OTP correspondiente se valide cuando el dispositivo/usuario lo requiera (ver hallazgo 1 de `SECURITY_REPORT.md` para el detalle de la corrección sugerida). Ningún parche de smali debería ser necesario para que el 2FA funcione de verdad.
