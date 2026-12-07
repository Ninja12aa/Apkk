# Reporte de seguridad — Chapur Android 6.6.58

**App:** `chapur.imasd.com.chapurandroid` (Chapur)
**Versión analizada:** 6.6.58 (versionCode 1379)
**minSdk:** 24 — **targetSdk:** 36
**Método:** ingeniería inversa del APK (descompilación con Androguard/DAD ante la falta de acceso a jadx/Maven en el entorno de análisis; el código Java resultante es una aproximación legible pero no 1:1 con el Kotlin original — faltan anotaciones como las de Retrofit).
**Alcance:** análisis estático del APK proporcionado. No se hicieron pruebas contra el backend real; los hallazgos de servidor se marcan como "a confirmar" y requieren validación con el equipo de backend antes de tratarse como vulnerabilidad confirmada en producción.

**Documento relacionado:** `POC_MODIFICACION_APK.md` describe, paso a paso, cómo reproducir en un ambiente de pruebas autorizado el bypass del hallazgo 1 (instrumentación dinámica con Frida o parche estático con apktool).

---

## Resumen ejecutivo

| # | Hallazgo | Severidad | Confirmado en cliente | Requiere validar en servidor |
|---|---|---|---|---|
| 1 | El token de sesión se emite en `Auth/Login` **antes** de resolver el OTP de doble factor | **Crítica** | Sí | Sí |
| 2 | Tráfico en texto plano (`cleartextTrafficPermitted="true"`) permitido hacia el dominio de producción y una IP interna | **Alta** | Sí | — |
| 3 | Sin certificate/public-key pinning en toda la app | **Alta** | Sí | — |
| 4 | Bypass del bloqueo biométrico vía `MainActivity` exportada | **Alta** | Sí | — |
| 5 | Validación de OTP sin "challenge" ligado al envío, sin límite de intentos visible en cliente | **Media-Alta** | Sí | Sí |
| 6 | `WebView` de pagos con `addJavascriptInterface` + `setAllowFileAccess` + mixed content `ALWAYS_ALLOW` | **Media** | Sí | — |
| 7 | `TestActivity` de librería de terceros embebida en build de producción | **Baja** | Sí | — |

---

## 1. Bypass del OTP: el servidor entrega sesión completa antes del segundo factor

### Severidad: Crítica (pendiente de confirmar alcance exacto en servidor)

### Descripción
El flujo de login en el cliente es:

```
LoginFragment.clickLogin()
  → AuthenticateViewModel.authenticate(email, password, ...)
    → AuthRepositoryImpl.authenticate(UserLoginRequest)   // POST Auth/Login
```

Archivo: `domain/repositories/AuthRepositoryImpl.java`

```java
// líneas ~200-214
String v0_17 = ((LoginResponse) v0_12);
UserResponse v4_6 = v0_17.getData();
v3_11.saveDataOnPreferences(v4_6, v2_14);          // guarda UserSession completo
String v2_1 = v0_17.getSToken();                    // token API REST clásica
String v6_0 = v0_17.getSTokenExpire();
v3_14.saveTokenAuth(v2_1, v5_0)
     .saveTokenAuthNewServices(v0_17.getTokenSpring(), v0_17.getRefreshTokenSpring()); // token Spring + refresh
return v4_6;
```

Es decir: en cuanto `Auth/Login` responde con usuario y contraseña correctos, la app **ya tiene y persiste**:
- `UserResponse` completo (`SharedPreferences["UserSession"]`)
- `sToken` / `sTokenExpireAuthUser` (API REST clásica — `saveTokenAuth`, línea 107-110)
- `AuthorizationApiModel` con `tokenSpring` / `refreshTokenSpring` (servicios nuevos — `saveTokenAuthNewServices`, línea 114-116)

Solo **después** de que esto ya ocurrió, el control pasa a `LoginFragment.addLogicalProcessStartValidationLogin(UserResponse)` (línea 212), que decide **en el cliente**, usando solo heurísticas locales (`deviceId`, token FCM, bandera `STATUS_TWO_FACTOR` en `SharedPreferences`), si debe mostrar la pantalla de OTP:

```java
// LoginFragment.java líneas 245-267 (resumido)
if (!isNewDevice) {
    if (hadSuccessfulTwoFactorBefore) {
        this.continueFlowLogin(0);        // <-- sigue directo, sin pedir OTP
    } else {
        this.preInitTwoFactor(p15, 0);    // pide OTP
    }
} else {
    ...
    this.preInitTwoFactor(p15, 1);        // pide OTP
}
```

`preInitTwoFactor` (línea 690) es lo único que dispara la navegación hacia `SecurityMethodFragment` / `SecurityCodeEmailValidateFragment` / `SecureAuthCodePhoneFragment`, que a su vez llaman:

- `Seguridad/CDobleAutentificacionEmail` / `CDobleAutentificacionSms` — envían el código (`IAuthEndpoint` no; ver `ApiEndPoints$Security`)
- `Seguridad/CValidaDobleAutentificacionEmail` / `CValidaDobleAutentificacionSms` — lo validan

### Por qué es explotable
El OTP es, en este diseño, **una pantalla de la app, no una condición exigida por el servidor para emitir el token**. Todo indica (desde el cliente) que:

1. Si se llama directamente a `Auth/Login` (fuera de la app — Burp/Postman/script) con credenciales válidas, la respuesta ya trae `sToken` y `tokenSpring` usables, sin que el servidor haya exigido ni verificado el segundo factor.
2. Un cliente modificado (APK parcheado) puede simplemente omitir la llamada a `preInitTwoFactor` y saltar directo a `continueFlowLogin`, reutilizando el token que el login ya entregó.
3. No hay ninguna comprobación de integridad de la app (sin `SafetyNet`/Play Integrity, sin detección de root, ver hallazgo 4 y 7) que dificulte lo anterior.

### Impacto
Si el backend efectivamente acepta ese `sToken`/`tokenSpring` contra los demás endpoints (`Wallet/App/*`, `OperacionesCuenta/*`, `Account/GetUserData/{user_id}`, etc.) sin exigir evidencia de que el OTP se completó, el segundo factor queda anulado por completo: basta usuario + contraseña para operar la cuenta (consultar saldo, movimientos, agregar/eliminar tarjetas, generar pagos).

### Cómo confirmarlo (para el equipo de backend / pentest autorizado)
1. Con credenciales de una cuenta de prueba (2FA activo), hacer `POST Auth/Login` directamente contra el ambiente de QA/DEV, sin usar la app.
2. Revisar si la respuesta trae `sToken`/`tokenSpring` no vacíos.
3. Con ese token, llamar a un endpoint protegido (p. ej. `Wallet/App/GetBalanceF2`) sin haber llamado nunca a `CValidaDobleAutentificacionEmail`/`Sms`.
4. Si el endpoint protegido responde con datos reales: **vulnerabilidad confirmada** — el servidor no está condicionando la validez del token a la finalización del 2FA.

### Remediación
- El servidor debe emitir el token de sesión completo **solo después** de validar el código OTP cuando el dispositivo/usuario lo requiera.
- Mientras el 2FA esté pendiente, `Auth/Login` debería devolver un token de alcance reducido (solo válido para `CDobleAutentificacionEmail/Sms` y `CValidaDobleAutentificacionEmail/Sms`), o ningún token, más un identificador de "reto" (`challengeId`) que amarre el intento de validación a esa sesión de login específica.
- `ValidateTokenEmailRequest`/`ValidateTokenPhoneRequest` deberían incluir ese `challengeId` en vez de depender solo de `userID` + código (ver hallazgo 5).

---

## 2. Tráfico en texto plano permitido hacia el dominio de producción

### Severidad: Alta

### Evidencia
`res/8G.xml` (recurso referenciado por `android:networkSecurityConfig="@7F170002"` en `AndroidManifest.xml`):

```xml
<network-security-config>
  <domain-config cleartextTrafficPermitted="true">
    <domain includeSubdomains="false">chapur63.chapur.com</domain>
    <domain includeSubdomains="false">192.168.1.213</domain>
    <domain includeSubdomains="false">http://clients3.google.com/generate_204</domain>
  </domain-config>
  <base-config cleartextTrafficPermitted="true">
    <trust-anchors>
      <certificates src="system"/>
    </trust-anchors>
  </base-config>
</network-security-config>
```

Coincide con URLs `http://` encontradas directamente en el código, por ejemplo en `core/data/models/utils/GlobalKeysExtensionKt.java`:
- `http://chapur63.chapur.com/ServicioAPP.PCCRE_V3/` (línea ~22)
- `http://chapur63.chapur.com/WSRF.PCCRE_QA/` (línea ~25, 57)
- `http://chapur63.chapur.com/ServicePrimeBootV1/WS/Servicio/Rest/` (línea ~169)
- `http://chapur63.chapur.com/WS_WALLET_QAPREPROD/WS/Servicio/Rest/` (línea ~172)

### Impacto
1. `cleartextTrafficPermitted="true"` está puesto tanto en `base-config` (afecta a *cualquier* dominio no listado explícitamente) como, de forma específica y redundante, en `chapur63.chapur.com`, el host real de producción. Un atacante en la misma red (Wi-Fi pública, AP falso, ARP/DNS spoofing) puede interceptar o alterar sin cifrar cualquier tráfico que use una de esas rutas HTTP, incluyendo datos de cuenta, tarjetas y OTPs en tránsito si algún flujo cae en una de esas URLs HTTP legadas.
2. La IP interna `192.168.1.213` hardcodeada como dominio de confianza para cleartext es una fuga de infraestructura interna (probablemente un backend de pruebas) que no debería existir en un build de producción.
3. La entrada `http://clients3.google.com/generate_204` está mal formada (un `<domain>` debe ser solo el host, no una URL con esquema), lo que sugiere que esta configuración se armó sin revisión.

### Remediación
- Quitar `cleartextTrafficPermitted="true"` del `base-config` y de `chapur63.chapur.com`. Forzar HTTPS en todos los ambientes, incluidos QA/DEV.
- Eliminar la IP `192.168.1.213` y la entrada malformada de Google.
- Eliminar del código todas las URLs `http://` legadas (`GlobalKeysExtensionKt.java`).

---

## 3. Ausencia total de certificate/public-key pinning

### Severidad: Alta

### Evidencia
Búsqueda en todo el árbol fuente descompilado (`chapur/imasd/com/chapurandroid/**`) sin resultados para:
`CertificatePinner`, `X509TrustManager`, `checkServerTrusted`, `HostnameVerifier` personalizado, `SSLContext` a medida.

El `network_security_config` (hallazgo 2) usa únicamente:
```xml
<trust-anchors><certificates src="system"/></trust-anchors>
```
es decir, confía en el almacén de certificados raíz del sistema, sin ningún `pin-set` adicional.

### Impacto
Combinado con el hallazgo 2 (cleartext permitido) y la ausencia de verificación de integridad de la app (hallazgo 4/7), un atacante con capacidad de MITM (CA instalada por el usuario/atacante, proxy corporativo, dispositivo comprometido) puede interceptar y modificar **todo** el tráfico HTTPS de la app, incluidos login, OTP y operaciones de pago, sin que la app lo detecte.

### Remediación
Implementar certificate pinning (OkHttp `CertificatePinner`) o `pin-set` en el Network Security Config para `chapur63.chapur.com` y demás hosts de la API, con rotación de pines documentada.

---

## 4. Bypass del bloqueo biométrico vía actividades exportadas

### Severidad: Alta

### Evidencia
`AndroidManifest.xml` (decodificado):
```xml
<activity android:name="....view.activity.main.MainActivity" android:exported="true" .../>
<activity android:name="....view.activity.main.BiometricAuthenticationActivity" android:exported="true" .../>
```
Ninguna de las dos lleva `android:permission`, y `MainActivity` no tiene `intent-filter`, por lo que cualquier app instalada en el dispositivo (sin ningún permiso especial) puede iniciarla directamente:
```
adb shell am start -n chapur.imasd.com.chapurandroid/.view.activity.main.MainActivity
```

`core/presentation/views/BaseActivity.java` (clase base de `MainActivity`):
```java
protected void onCreate(Bundle p2) {
    ...
    this.setupView();
    this.setupViewModel();
}
```
No hay ninguna validación de sesión/biometría en este punto.

`view/activity/main/MainActivity.java`:
```java
private boolean authenticated;   // línea 11 — default false
private boolean minimized;       // línea 20 — default false
private boolean timerStopped;    // línea 26 — default false
...
protected void onResume() {      // línea 1548
    super.onResume();
    ...
    if ((this.minimized) || ((this.authenticated) || (!this.timerStopped))) {
        if (this.isUserSingIn()) { this.autoLoginBack(0); }   // <-- NO pide biometría
        this.minimized = 1;
    } else {
        this.requestBiometricAuthentication();                // solo aquí se pide biometría
    }
}
```

### Por qué es explotable
`timerStopped` solo se vuelve `true` cuando un `Timer` interno (arrancado en `onStop`) detecta que la app estuvo en segundo plano más de cierto umbral. Es **un campo en memoria de la instancia de la Activity**, no un estado persistente verificado en cada arranque. Si se crea una instancia **nueva** de `MainActivity` (proceso nuevo o actividad recreada), los tres campos valen `false` por defecto:

```
minimized=false, authenticated=false, timerStopped=false
→ condición: (false || false || !false) = true
→ rama: autoLoginBack() directo, SIN pasar por requestBiometricAuthentication()
```

### Impacto
Con una sesión guardada (`UserSession` persistida, que es el caso normal entre usos de la app), cualquier app maliciosa instalada en el mismo dispositivo, o alguien con acceso físico breve al teléfono desbloqueado, puede lanzar `MainActivity` directamente y entrar a la cuenta autenticada **sin pasar el candado biométrico/PIN de la app**.

### Remediación
- Quitar `android:exported="true"` de `MainActivity` y `BiometricAuthenticationActivity` si no necesitan recibir intents de otras apps (o restringir con `android:permission` de firma propia).
- Mover la validación de sesión/biometría a un punto central ejecutado en cada `onCreate`/`onResume` de cualquier actividad protegida, basado en un estado persistente (p. ej. timestamp del último `onStop` guardado en `SharedPreferences`), no solo en campos en memoria de la instancia.

---

## 5. Validación de OTP sin "challenge" y sin límite de intentos visible

### Severidad: Media-Alta (requiere confirmar límites de intentos en servidor)

### Evidencia
`data/remote/models/request/ValidateTokenEmailRequest.java`:
```java
public final class ValidateTokenEmailRequest {
    private final String sCodigoAutorizacion;   // el código OTP ingresado
    private String sessionType;
    private final String userID;
    ...
}
```
`ValidateTokenPhoneRequest.java` sigue el mismo patrón.

La petición que valida el OTP solo lleva `userID`, el código tecleado y `sessionType`. No incluye ningún identificador de "reto" (`challengeId`/`otpRequestId`) que ligue ese intento de validación a un envío de OTP específico (`CDobleAutentificacionEmail`/`Sms`).

En `view/fragment/secureauth/twofactor/SecurityCodeEmailValidateFragment.java` no se encontró ningún contador de intentos fallidos, bloqueo temporal ni *backoff* del lado cliente antes de permitir reintentar.

### Impacto (a confirmar en servidor)
- Si el backend valida el código solo contra `userID` (sin más contexto de sesión), y no aplica throttling/bloqueo por intentos fallidos a nivel de cuenta, un atacante que conozca o adivine un `userID`/`numiden` podría intentar fuerza bruta contra el OTP de ese usuario sin que la app misma oponga ninguna resistencia (la app no limita intentos; cualquier límite real dependería exclusivamente del servidor).
- Los OTP de 4-6 dígitos sin rate-limiting del lado servidor son bruteables en un tiempo corto (10,000–1,000,000 combinaciones).

### Remediación
- Implementar un `challengeId` de un solo uso, emitido por `CDobleAutentificacionEmail`/`Sms` y exigido en `CValidaDobleAutentificacionEmail`/`Sms`, con expiración corta.
- Bloqueo temporal de la cuenta/dispositivo tras N intentos fallidos, aplicado en servidor (no confiar en el cliente).
- Code de un solo uso e invalidado tras el primer intento, exitoso o no, dentro de cierta ventana.

---

## 6. WebView de pagos con configuración insegura

### Severidad: Media

### Evidencia
`view/fragment/payment/PaymentRegistrationFragment.java` (líneas ~1563-1570) y `view/fragment/paymentmethods/PaymentMethodFragment.java` (líneas ~574-581):

```java
webView.getSettings().setJavaScriptEnabled(true);
webView.getSettings().setDomStorageEnabled(true);
webView.getSettings().setAllowFileAccess(true);
webView.getSettings().setMixedContentMode(0);   // MIXED_CONTENT_ALWAYS_ALLOW
webView.addJavascriptInterface(new ...$1$1$1(fragment), "Android");
webView.loadUrl(response.getUrl());             // URL de Conekta/Multiva
```

El puente `"Android"` expone `onScreenChanged(String screen)`, que reacciona con un `switch` a valores fijos (`"formOk"`, `"rechazadaDiv"`, `"operacionrechazadaDiv"`, `"form3DS"`) para cerrar el WebView y mostrar un resultado de pago.

### Impacto
`setMixedContentMode(ALWAYS_ALLOW)` permite que una página HTTPS cargue subrecursos HTTP sin bloqueo. Combinado con la ausencia de pinning (hallazgo 3), un atacante en red puede inyectar JavaScript vía un recurso HTTP no verificado dentro de la página de pago, llegando a interactuar con el puente `Android` expuesto. El impacto directo de ese puente es limitado (solo strings fijos), pero `setAllowFileAccess(true)` + `addJavascriptInterface` en una pantalla de pagos es una práctica insegura evitable y amplía la superficie de ataque.

### Remediación
- `setMixedContentMode(MIXED_CONTENT_NEVER_ALLOW)`.
- Quitar `setAllowFileAccess(true)` salvo necesidad estricta justificada.
- Evaluar si el `addJavascriptInterface` es realmente necesario; si lo es, limitarlo a orígenes exactos con `WebViewClient.shouldOverrideUrlLoading`/`shouldInterceptRequest` validando el dominio esperado.

---

## 7. Actividad de prueba de librería de terceros en build de producción

### Severidad: Baja

### Evidencia
`AndroidManifest.xml`:
```xml
<activity android:theme="@7F150280" android:name="ng.softcom.android.utils.test.TestActivity"/>
```
Sin `intent-filter` de lanzador, pero presente en el APK publicado. Su código (`ng/softcom/android/utils/test/TestActivity`) solo infla un layout de prueba (`ng.softcom.android.utils.R$layout.test_activity`), sin lógica sensible visible.

### Impacto
Riesgo directo bajo (no tiene `intent-filter`, por lo que no es trivialmente alcanzable), pero es una señal de higiene de build: código de pruebas de una dependencia de terceros no debería llegar a producción. Vale la pena revisar si esa librería expone algo más sensible en otras versiones o configuraciones.

### Remediación
Excluir módulos/actividades de test de las dependencias en el build de `release` (p. ej. vía `tools:node="remove"` en el manifest merge, o usando la variante "release" de la librería si existe).

---

## Endpoints relevantes para las pruebas de los hallazgos 1 y 5

| Endpoint | Función |
|---|---|
| `Auth/Login` | Login con usuario/contraseña. Emite `sToken`/`tokenSpring` (hallazgo 1). |
| `Auth/RefreshToken` | Renueva `sToken`. |
| `Auth/RegisterDevice` | Registra el dispositivo. |
| `Seguridad/CDobleAutentificacionEmail` | Envía el código OTP por correo. |
| `Seguridad/CDobleAutentificacionSms` | Envía el código OTP por SMS. |
| `Seguridad/CValidaDobleAutentificacionEmail` | Valida el código recibido por correo (hallazgo 5). |
| `Seguridad/CValidaDobleAutentificacionSms` | Valida el código recibido por SMS (hallazgo 5). |
| `Account/GetUserData/{user_id}` | Dato protegido útil para probar si el token pre-OTP ya funciona. |
| `Wallet/App/GetBalanceF2` | Dato protegido útil para probar si el token pre-OTP ya funciona. |

---

## Priorización sugerida

1. **Confirmar y, si aplica, corregir el hallazgo 1** (servidor debe condicionar el token al OTP). Es el de mayor impacto potencial: si se confirma, el 2FA no está protegiendo nada hoy.
2. Cerrar el hallazgo 2 (cleartext) y 3 (pinning) — son prerequisitos de que cualquier otra protección (incluido el propio OTP) tenga sentido en tránsito.
3. Corregir el hallazgo 4 (actividades exportadas / bloqueo biométrico).
4. Hallazgos 5, 6 y 7 en el siguiente ciclo.

---

## Limitaciones de este análisis

- El código fuente fue reconstruido con Androguard/DAD, no con jadx; es legible pero puede omitir detalles como anotaciones (`@GET`/`@POST` de Retrofit, `@JavascriptInterface`), por lo que algunas rutas HTTP exactas (método GET/POST/PUT) no se pudieron confirmar desde el cliente.
- No se realizaron pruebas dinámicas contra el backend real (QA/DEV/producción); los hallazgos marcados "a confirmar" requieren una prueba controlada y autorizada contra un ambiente de pruebas antes de considerarse vulnerabilidades explotables en producción.
- El análisis es estático y se limitó al paquete `chapur.imasd.com.chapurandroid`; no se auditó a fondo el código de SDKs de terceros embebidos (DigiD, Didit, Conekta, Multiva, Firebase).
