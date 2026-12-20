# 09 — Búsqueda de vulnerabilidades (análisis estático)

Revisión dirigida sobre el código decompilado de Claro Pay 4.130.105, buscando patrones
comunes de vulnerabilidad en apps Android (OWASP MASVS / Mobile Top 10). Todo es análisis
**estático**: no se hizo ninguna petición de red real, no se instrumentó la app en un
dispositivo, y no se intentó explotar nada. Varios hallazgos requieren verificación
dinámica (con la app corriendo e interceptando tráfico) para confirmar impacto real —
se marca explícitamente cuál es cuál.

## 1. Lógica de *fallback* en el certificate pinning de Inbursa (severidad: media-alta,
   **sin confirmar dinámicamente**)

`com.claropay.sdk.inbursa.core.ssl.InbursaX509TrustManager.checkServerTrusted` prueba
primero un `TrustManager` "primario" (certificado pineado, cacheado localmente) y, si
lanza `CertificateException`, **reintenta automáticamente con un segundo "failback"
TrustManager"** (otro certificado, también cacheado). Si ambos fallan, resetea el
failback a un certificado por defecto embebido en el APK y relanza la excepción (falla
cerrado, correcto en ese caso límite).

El riesgo no está en el caso "ambos fallan" (eso sí falla cerrado), sino en el
mecanismo de **actualización/rotación de esos certificados cacheados**: el código
(`o.startWithDeferrableSurface`, `o.stop`) construye el `SSLContext`/`OkHttpClient` que
usa este `TrustManager` con bastante ofuscación de control de flujo y uso de reflexión
(probablemente para dificultar hooking/Frida), lo que impidió confirmar en estático:

- Si la petición que **descarga un nuevo certificado** (hay un endpoint dedicado,
  `GET /certificados/transfer-com.pem` vía `FileDownloadApi`, ver 04-endpoints.md) se hace
  **a través del mismo pin que se está rotando**, o si en algún punto usa el
  `TrustManager` por defecto del sistema (CAs públicas) para esa descarga puntual.
- Si es lo segundo, un atacante con capacidad de MITM (certificado válido de alguna CA
  pública para un dominio parecido, DNS spoofing, etc.) podría, en el momento exacto en
  que el pin "oficial" falla, servir su propio certificado como el "nuevo pin", quedando
  de facto con MITM persistente hasta que algo fuerce otra actualización. Esto es un
  patrón de vulnerabilidad real y documentado en otras apps ("pin planting" /
  trust-on-first-failure inseguro).

**Para confirmar o descartar esto hace falta tráfico real** (interceptar con un proxy y
ver, con un certificado no confiable deliberadamente, qué hace la app exactamente al
pedir `/certificados/transfer-com.pem` y si acepta el nuevo certificado sin pinning
estricto). No se hizo esa prueba aquí.

## 2. Flujo de PIN (NIP) y login vía WebView con puente JavaScript (severidad: media)

`com.transfer.sdk.signin.ui.fragment.ValidateNIPFragment` carga, dentro de un `WebView`
embebido, un formulario web legado (todo apunta a
`com.transfer.sdk.core.network.register_url` = `https://cpform.transfer.com:35630/...` —
ver 03-backends.md) para **crear/recuperar el NIP (PIN bancario) y para el intercambio
del `code` de OAuth2**. Hallazgos concretos en ese fragmento:

- **`addJavascriptInterface(new DWHhwe(this), "android")`** expone 3 métodos
  `@JavascriptInterface` (`initChangePin()`, `showRecoverNip()`, `showLoader(boolean)`) a
  cualquier JavaScript que corra en esa página — sin restringir el origen permitido en el
  `WebViewClient` más allá de un `shouldOverrideUrlLoading` que decide por **subcadena**
  (`contains("code?code=")`, reemplazo de la palabra `"login"` en la URL) en vez de validar
  dominio/esquema exactos. Si esa página alguna vez carga contenido de terceros (anuncios,
  trackers, un script comprometido en `cpform.transfer.com`), ese contenido también tiene
  acceso al puente `"android"`.
- El intercambio de **código de autorización OAuth2 se hace interceptando la navegación
  dentro de este WebView embebido** (`Uri.parse(str).getQueryParameter("code")` /
  `"redirect_uri"`), en vez de usar un Custom Tab / navegador externo como recomienda
  RFC 8252 ("OAuth 2.0 for Native Apps") para apps nativas. Un WebView embebido no aísla
  cookies/sesión de la misma forma que un navegador externo y es el patrón que esa RFC
  pide evitar específicamente por motivos de seguridad (phishing, falta de indicadores de
  SSL visibles para el usuario, menor aislamiento).
- El `WebViewClient.onPageFinished` **inyecta el usuario y la fecha de nacimiento del
  usuario (decifrados de almacenamiento local) directamente en un string `javascript:`
  sin escapar**, p. ej.:
  ```java
  webView.loadUrl("javascript:$('#j_username').val('" + usuario + "');$('#birthday').val('" + fecha + "');");
  ```
  Si alguno de esos valores contuviera una comilla simple u otro carácter especial de
  JavaScript, se rompe fuera del `.val('...')` esperado — un patrón de inyección de
  JavaScript hacia la propia página cargada por la app (impacto limitado mientras el
  valor provenga de datos ya validados/alfanuméricos del propio usuario, pero es una
  práctica insegura y motivo típico de bugs de seguridad cuando cambian los formatos de
  datos aguas arriba).

## 3. Registro de datos personales sensibles vía Timber (severidad: baja-media, depende
   de la configuración en producción)

El mismo flujo de PIN registra, con la utilidad interna `o.getVideoCapabilitiesSource`
(envoltorio de la librería **Timber**), líneas como:

```
e("birthday", "<username_descifrado> convert:<birthday_descifrado> preferences:<...>")
```

Es decir, **username y fecha de nacimiento, ya descifrados de almacenamiento local, se
escriben en un log con la etiqueta `"birthday"`**. El impacto real depende de qué
`Timber.Tree` está "plantado" en el build de producción:

- Si solo hay un `DebugTree` (condicionado a build de debug), el riesgo es bajo (no se
  loguea en producción).
- Si en producción se planta un árbol que reenvía a Crashlytics/Datadog (ambos SDKs están
  presentes en la app, ver 06-permissions-sdks.md), **esos datos personales viajarían a
  un servicio de terceros de logging/crash-reporting**, lo cual sí sería un hallazgo de
  privacidad real.

No se pudo confirmar en estático cuál `Tree` está activo en el build de producción (la
inicialización de Timber no se localizó con certeza en el código fuertemente ofuscado).

## 4. Construcción de SQL por concatenación de strings (severidad: baja — fuente de
   datos no es, hoy, controlada por el atacante)

`com.transfer.sdk.core.database.AppDatabase` (migración que puebla la tabla
`bank_items`) ejecuta:

```java
supportSQLiteDatabase.execSQL("INSERT INTO bank_items (code, name) VALUES ('" + bank.getCode() + "', '" + bank.getName() + "')");
```

con `bank` parseado de un JSON bundleado en los assets (`bank_catalog.json`/`BankJson.json`/
`banks.json`). Hoy el origen es un archivo local empaquetado en el propio APK, no una
respuesta de red — por lo que la explotabilidad real es prácticamente nula en esta
versión. Se documenta porque es un patrón de **inyección SQL por construcción manual de
strings** que, si ese catálogo pasara a obtenerse remotamente en una versión futura (algo
plausible dado que la app sí tiene un mecanismo de configuración remota, ver
03-backends.md), se convertiría en una vulnerabilidad explotable sin cambiar una sola
línea de este archivo.

## 5. Controles que SÍ están bien implementados (para contexto, no son hallazgos
   negativos)

- `android:allowBackup="false"` — evita extracción de datos de la app vía `adb backup`.
- `network_security_config.xml` con `cleartextTrafficPermitted="false"` a nivel global,
  sin excepciones por dominio — bloquea tráfico HTTP en todos los hosts, incluido el
  legado `cpform.transfer.com:35630` (que por tanto debe servirse necesariamente por
  HTTPS para que la app pueda cargarlo).
- No se encontró un `HostnameVerifier` personalizado que desactive la verificación del
  hostname (el patrón clásico `return true;` sin validar) en ninguno de los
  `OkHttpClient` revisados.
- Almacenamiento local con librerías de preferencias cifradas (`ironz.binaryprefs`,
  `netguru.kissme`) en vez de `SharedPreferences` en claro.
- Verificación contra la lista SDN de OFAC (`customer/checkSDN`) como control AML.

## Resumen de severidad

| # | Hallazgo | Severidad | Confirmado dinámicamente |
|---|---|---|---|
| 3 (doc 07) | API keys hardcodeadas en AndroidManifest | Alta | Sí (valor visible en el manifest) |
| 1 | Posible debilitamiento del pinning al rotar el certificado de failback | Media-Alta | **No** — requiere interceptar tráfico real |
| 2 | OAuth embebido en WebView + puente JS sin restricción de origen + inyección JS sin escapar | Media | Parcialmente (código confirmado; impacto real no probado) |
| 3 | PII (usuario/fecha de nacimiento) en logs Timber | Baja-Media | No — depende del árbol de logging activo en producción |
| 4 | SQL por concatenación de strings (fuente hoy local, no remota) | Baja | Sí (patrón confirmado, explotabilidad actual nula) |
