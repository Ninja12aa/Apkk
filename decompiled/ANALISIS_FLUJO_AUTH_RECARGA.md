# Análisis técnico — App Telcel (`com.telcel.contenedor`) v16.12.3

> Documento generado a partir de la descompilación con **jadx** del APK (`base.apk` + splits).
> Alcance: flujo de autenticación (login, token anónimo) y flujo de recarga.
> **Nota de alcance:** este documento describe únicamente lo que se pudo verificar leyendo el bytecode descompilado (Kotlin/Java). La UI de selección de monto parece vivir en una capa de "microapp" (probablemente JS/WebView empaquetada como asset) que no fue inspeccionada aún — se señala explícitamente dónde empieza esa caja negra.

---

## 0. Arquitectura general

La app sigue un patrón de **"Contenedor + Microapps"**:

```
com.telcel.contenedor (host / Application)
 └── microapps (módulos Kotlin independientes, comunicados por un Bus de eventos interno)
      ├── GlobalKit_MicroApps_Login_*          → autenticación (claroID)
      ├── GlobalKit_MicroApps_CoreFunctionality_* → "bus" de ~100 operaciones de negocio (recarga, pagos, perfil, etc.)
      ├── com.transfer.sdk.*                    → SDK de transferencias (OAuth propio)
      ├── com.claropay.sdk.inbursa.*             → SDK de Claro Pay / Inbursa
      └── UI/microapps (probablemente JS embebido, no inspeccionado)
```

Los módulos **no llaman red directamente desde la UI**: la UI invoca un **BusService** (mensajería interna por tópicos tipo `GET_TOKEN`, `RECHARGE`, etc.) y es la capa `periphery.service.KeyDok*` la que hace las llamadas HTTP reales con **Ktor** (no Retrofit, salvo en `transfer.sdk` que sí usa Retrofit).

---

## 1. Flujo de LOGIN (con credenciales)

### 1.1 Trigger
`LoginUserStory.login()` → `AuthenticateService.login-hUnOzRk()` → implementación real en `KeyDokAuthenticateService` (microapp `login`).

### 1.2 Request

| Campo | Valor |
|---|---|
| Método | `POST` |
| URL | `<claroIdApiConf.baseUrl>claroID/oauth2/token` |
| Content-Type | `application/json` |
| Header `x-api-key` | `claroIdApiConf.apiKey` (config remota, ver §4) |

**Body** (serializado desde `LoginCredentialsNewPasswordChild`):
```json
{
  "username": "<usuario / MSISDN>",
  "password": "<password>",
  "newPassword": "<opcional, cambio de contraseña>",
  "device": { /* DeviceData */ },
  "bundleVersion": "<versión del bundle de la app>"
}
```

### 1.3 Ejecución
- Cliente HTTP: **Ktor** (`HttpClient` + `HttpStatement.execute()`).
- No usa Retrofit en este módulo.

### 1.4 Respuesta (200 OK → deserializa `TokenDataChild`)
```json
{
  "access_token": "...",
  "expires_in": 3600,
  "id_token": "...",
  "refresh_token": "...",
  "token_type": "Bearer",
  "tokenOperation": "...",
  "level": "...",
  "isAnonymousToken": false
}
```

### 1.5 Persistencia
`TokenManagementService.saveToken(tokenData)` → guarda vía `KeyDokEventBusClientService` (bus interno, probablemente respaldado por `DataStore`/almacenamiento del módulo `login`, no inspeccionado a nivel de storage físico).

### 1.6 Uso posterior
Todas las llamadas protegidas añaden:
```
Authorization: Bearer <access_token>
```

### 1.7 Manejo de errores conocidos
- Respuesta contiene `<html>` → `"No hay comunicación con el servidor, intentar mas tarde"`.
- Otro caso → `processResponseMessage()` + `LoginBadResponseManager.getCause()` (mapea mensajes de error del backend a excepciones tipadas).

---

## 2. Flujo de TOKEN ANÓNIMO (sin login de usuario)

### 2.1 Endpoint
```
POST <claroIdApiConf.baseUrl>claroID/telcel/oauth2/token
```
(nótese el segmento extra `/telcel/` respecto al login normal — endpoint hermano).

### 2.2 Request

**Headers:**
```
Content-Type: application/json
x-api-key: <claroIdApiConf.apiKey>
cp-bi: <bundleId>
cp-so: <so / sistema operativo>
cp-bv: <buildVersion>
```

**Body** — dos variantes según si hay `DeviceData`:

Con `deviceData`:
```json
{
  /* ...campos de DeviceDataChild... */,
  "grant_type": "refresh_token",
  "refresh_token": "<refresh_token anónimo previo>"
}
```

Sin `deviceData`:
```json
{
  "grant_type": "refresh_token",
  "refresh_token": "<refresh_token anónimo previo>",
  "update_version": "update_version"
}
```

### 2.3 Punto clave: **requiere un refresh_token previo**
`refreshTokenAnonymous()` SIEMPRE necesita `tokenData.getRefreshToken()` ya existente — es decir, es una **renovación**, no una emisión desde cero. El código revisado (`login`, `corefunctionality`, `createDevice`) **no muestra** dónde se emite el primer refresh_token anónimo "semilla":

| Candidato revisado | Resultado |
|---|---|
| `createDevice` (`POST event/device`) | Solo registra el dispositivo. Request: `deviceId, model, keyDokId, type, active`. Response: `id, idKeyDok, keyDokId, lid, deviceType*, registrationDate, transactionId, isActive`. **Sin campos de token.** |
| `KeyDokGetTokenOauthService` (`corefunctionality`) | Recibe un `String token` ya resuelto y solo lo envuelve en JSON (`{"token": "<token>"}`). **No genera nada**, es un pass-through. |
| `UrlLoginConfiguration` (config de URLs/API-key) | Viene de un `ConfigRepository` remoto (ver §4), con fallback local — no se encontró un refresh_token hardcodeado ahí. |

**Conclusión:** el refresh_token anónimo "semilla" probablemente se entrega server-side en un punto no cubierto por el código Kotlin inspeccionado (quizá un campo extra en la respuesta real de `event/device` que el modelo `CreateDeviceResponseChild` descarta por `ignoreUnknownKeys`, o se inyecta desde la config remota). **Pendiente de confirmar.**

### 2.4 Ruteo según tipo de token
```java
// KeyDokAuthenticateService.refreshToken()
if (tokenData.isAnonymousToken()) {
    return refreshTokenAnonymous(tokenData, deviceData, ...);   // claroID/telcel/oauth2/token
} else {
    return refreshTokenN2(tokenData, deviceData, ...);          // claroID/oauth2/token
}
```

### 2.5 Respuesta
Igual estructura `TokenDataChild`, pero con **`isAnonymousToken: true`**.

### 2.6 Uso
Este token habilita llamadas pre-login como `checkSdnEncript`, `checkSdnAnonymous` (verificación de número telefónico antes de autenticarse).

---

## 3. Flujo de RECARGA

### 3.1 Capa UI (no inspeccionada — caja negra)
La pantalla de selección de monto **no está en el código Kotlin/Java nativo revisado**. Hipótesis: vive en un microapp JS/WebView empaquetado como asset dentro del APK. Esa capa arma un **JSON opaco** con el monto, MSISDN y demás datos de la transacción, y lo entrega como un simple `String` al bus nativo.

### 3.2 Puente nativo — `CoreFunctionalityService.recharge(json: String)`
```java
// CoreFunctionalityService.java:3015
public final Object recharge(String str, Continuation<...>) {
    RechargeRequestChild rechargeRequestChild2 = new RechargeRequestChild(null, 1, null);
    rechargeRequestChild2.setJson(str);     // JSON recibido tal cual, sin validar estructura
    ...
    coreFunctionalityUserStory.recharge(rechargeRequestChild2, ...)
}
```
El modelo `RechargeRequest` tiene **un único campo `json: String`** — el nativo nunca conoce ni valida la estructura interna (monto, MSISDN, etc.). Es responsabilidad exclusiva de la capa superior.

### 3.3 Obtención del token — **no se genera token nuevo al elegir el monto**
```java
// CoreFunctionalityUserStory.recharge():3874
BusService busService = this.busService;
String token = busService.getToken(...);   // lee el token de sesión YA existente
```
Se reutiliza el **access_token de sesión vigente** (el mismo obtenido en login o en el flujo anónimo de §2). No hay un token "de transacción" o "de monto" separado en el código nativo inspeccionado.

### 3.4 Llamada HTTP final
```
POST <claroIdPaseUrl.baseUrl>recharge
```

**Headers:**
```
Authorization: Bearer <token de sesión>
x-api-key: <claroIdPaseUrl.apiKey>
Content-Type: application/json
```

**Body:** el JSON opaco armado en la capa UI/JS (§3.1), reenviado tal cual.

**Cliente HTTP:** Ktor (`HttpStatement.execute()`).

### 3.5 Manejo de respuesta
- **200 OK** → `bodyAsText()` → se envuelve en `RechargeResponseChild(response: String)` y se retorna igual de opaco hacia arriba (otro `String`/JSON, sin tipar sus campos en el nativo).
- **Error HTTP (`ResponseException`)** → se intenta leer el body del error; si falla, cae al JSON por defecto:
```json
{
  "responseCode": -1,
  "responseMessage": "Ocurrio un error inesperado",
  "responseSubject": "Error",
  "timeStamp": "",
  "externalId": "",
  "transId": "",
  "messageType": 0,
  "requestBodyErrors": [],
  "pendingAmount": null
}
```
> Este shape de error es la única pista concreta de los campos reales de la respuesta de `/recharge` (`responseCode`, `responseMessage`, `responseSubject`, `timeStamp`, `externalId`, `transId`, `messageType`, `requestBodyErrors`, `pendingAmount`).

### 3.6 Diagrama resumen

```
UI/JS (monto, MSISDN, etc.)
   │  arma JSON opaco
   ▼
CoreFunctionalityService.recharge(jsonString)
   │  wrap en RechargeRequestChild(json)
   ▼
CoreFunctionalityUserStory.recharge(request)
   │  busService.getToken()  ──► reutiliza access_token de sesión (login o anónimo)
   ▼
KeyDokRechargeService2.recharge(request, token)
   │  POST {claroIdPaseUrl}/recharge
   │  Headers: Authorization: Bearer <token>, x-api-key: <apiKey>
   │  Body: json opaco
   ▼
Backend Claro/Telcel
   │
   ▼  200 OK                          │  Error
   RechargeResponseChild(response)    │  JSON de error por defecto
```

---

## 4. Resolución de URLs y API-keys (config remota)

Ninguna URL base ni `apiKey` está hardcodeada como string literal visible en el bytecode de los módulos de negocio. Se resuelven así:

```
UrlLoginConfigurationImpl.getClaroIdUrl()
   → getUrlConfiguration(ApiIdValues.CLAROID)
       → configRepository.getConfigurationList()   // fuente remota (config server / remote config)
```

Existe además un wrapper de fallback:
```java
RemoteDefaultUrlLoginConfigurationImpl(remote, default) {
    // si remote.baseUrl es null o vacío → usa "default" (implementación local)
}
```

**Pendiente:** no se localizó aún la implementación concreta de `default` (el fallback local) — ahí sí podría haber una URL/API-key fija en texto plano dentro del APK.

`ApiIdValues` identificados en el código: `CLAROID`, `CLAROID_KEYDOK`, `CLAROID_CACHED`, `PWDLESS`.

---

## 5. Endpoints identificados (inventario completo, módulo `login`)

| Endpoint | Base config | Uso |
|---|---|---|
| `claroID/oauth2/token` | `claroIdApiConf` | Login con usuario/password; revoke |
| `claroID/telcel/oauth2/token` | `claroIdApiConf` | Token/refresh anónimo |
| `claroID/oauth2/revoke` | `claroIdApiConf` | Logout / revocación |
| `vpwdl/oauth2/token` / `vpwdl/oauth2/token/init` | `passwordlessApiConf` | Login passwordless (OTP) |
| `vpwdl/checkSdnAnonymous` | `passwordlessApiConf` | Verificación de número (anónimo) |
| `vpwdl/createUser` | `passwordlessApiConf` | Alta de usuario passwordless |
| `v2/customer/checkSDN` | `claroIdApiConf` | Verificación de número (con sesión) |
| `event/device` | `claroIdApiConf` | Alta/registro de dispositivo |
| `profile`, `createUser`, `changePassword`, `forgotPassword`, `confirmForgotPassword`, `resendConfirmationCode` | `claroIdApiConf` | Gestión de cuenta |
| `metadata`, `nip`, `nip/validate` | `keydokApiConf` | Metadatos de perfil / NIP |
| `recharge` | `claroIdPaseUrl` (módulo `corefunctionality`) | Recarga |

---

## 6. Preguntas abiertas / siguientes pasos sugeridos

1. **Refresh_token anónimo semilla**: inspeccionar si `event/device` realmente devuelve más campos que los modelados (probar con un MITM/proxy en vez de solo lectura estática), o revisar `ApiIdValues`/`ConfigRepository` por un valor por defecto.
2. **Implementación `default` de `UrlLoginConfiguration`**: localizarla para ver si trae una API-key/URL fija en texto plano (fallback cuando la config remota falla).
3. **Capa JS/microapp de recarga**: revisar `assets/` de `base.apk` y los splits en busca de bundles JS/HTML que armen el JSON de `/recharge` con el monto — ahí se vería el shape real del payload.
4. **`KeyDokBusService.getToken`**: confirmar en código que efectivamente delega al mismo storage que `KeyDokEventBusClientService` del módulo `login` (incluido aquí como hipótesis razonable por el patrón de arquitectura, no verificado línea por línea).

---

*Generado a partir de análisis estático con jadx sobre `Telcel_16.12.3.apks` (base.apk + splits). Sin ejecución dinámica ni interceptación de tráfico real.*
