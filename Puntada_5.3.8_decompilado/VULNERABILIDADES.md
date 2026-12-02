# Revisión de seguridad — Puntada 5.3.8 (`com.synergo.puntada.app`)

Revisión estática sobre el APK descompilado (manifest, recursos y wrappers Java/Kotlin
generados por jadx). La lógica propia de la app está compilada en ensamblados .NET
(`lib/arm64-v8a/libassemblies.arm64-v8a.blob.so`, formato AssemblyStore) que jadx **no**
descompila — ver el punto 7 sobre esa limitación.

Todos los parches deben aplicarse en el **proyecto .NET MAUI original** (no en este APK
descompilado) y luego recompilar y firmar de nuevo.

---

## 1. [Alto] La configuración de red confía en CAs instaladas por el usuario en producción

`res/xml/network_security_config.xml`:

```xml
<base-config cleartextTrafficPermitted="false">
    <trust-anchors>
        <certificates src="system"/>
        <certificates src="user"/>   <!-- fuera de debug-overrides -->
    </trust-anchors>
    ...
</base-config>
```

`<certificates src="user"/>` está puesto en el `base-config` y en el `domain-config` de
`devtunnels.ms`, no solo dentro de `<debug-overrides>`. Esto significa que en el build de
**producción**, cualquier certificado instalado por el usuario (un proxy MITM como
Burp/mitmproxy, un perfil MDM malicioso, o malware con acceso al almacén de certificados)
es confiable para TLS. Permite interceptar y modificar todo el tráfico de la app, incluida
la autenticación.

**Arreglo:** quitar `<certificates src="user"/>` del `base-config` y del `domain-config`
de `devtunnels.ms`; dejarlo únicamente dentro de `<debug-overrides>`, que solo aplica a
builds debuggable.

---

## 2. [Medio] Dominio de ejemplo (`your-api-domain.com`) con tráfico en claro permitido

```xml
<domain-config cleartextTrafficPermitted="true">
    ...
    <domain includeSubdomains="true">your-api-domain.com</domain>
</domain-config>
```

`your-api-domain.com` es el placeholder de la plantilla por defecto de .NET MAUI; no se
reemplazó ni se eliminó. Junto a él están `google.com`, `googleapi.com`, etc. con
cleartext permitido, dominios que la app probablemente no usa por HTTP.

**Arreglo:** eliminar la entrada de plantilla y cualquier dominio con
`cleartextTrafficPermitted="true"` que no sea estrictamente necesario (deja solo
`localhost` / `10.0.2.2` para desarrollo en emulador, y asegúrate de que el dominio real
de la API nunca aparezca en un bloque con cleartext permitido).

---

## 3. [Medio] `MainActivity` exportada con una acción personalizada sin protección

```xml
<activity android:name="crc6462ed9a82b28e56bf.MainActivity" android:exported="true" ...>
    <intent-filter>
        <action android:name="OPEN_APP_FROM_NOTIFICATION"/>
        <category android:name="android.intent.category.DEFAULT"/>
    </intent-filter>
</activity>
```

Cualquier app instalada en el dispositivo puede lanzar `MainActivity` enviando un intent
con la acción `OPEN_APP_FROM_NOTIFICATION` y extras arbitrarios, sin pasar por una
notificación push real. Si el código que procesa esos extras navega a una pantalla, abre
una URL en un WebView o confía en datos del intent sin validarlos, es un vector de
*intent injection* / suplantación de notificación (CWE-926).

**Arreglo:**
- Validar en código que los extras del intent tienen la forma esperada antes de actuar
  sobre ellos (nunca cargar una URL recibida por intent en un WebView sin whitelist).
- Si no necesitas que apps externas disparen esa acción, protégela con un permiso de
  firma propio (`android:permission` + `<permission android:protectionLevel="signature">`)
  o quita el `exported="true"` y dispara la navegación solo internamente.

---

## 4. [Medio] Dos `FirebaseMessagingService` exportados sin permiso

```xml
<service android:name="crc6462ed9a82b28e56bf.MyFirebaseMessagingService" android:exported="true">
    <intent-filter><action android:name="com.google.firebase.MESSAGING_EVENT"/></intent-filter>
</service>
<service android:name="crc64d2dcc2805d51c0a8.MyFirebaseMessagingService" android:exported="true">
    <intent-filter><action android:name="com.google.firebase.MESSAGING_EVENT"/></intent-filter>
</service>
```

Hay **dos** implementaciones de `MyFirebaseMessagingService` (probablemente una del
paquete de notificaciones usado y otra de una dependencia duplicada/obsoleta), ambas
`exported="true"` sin `android:permission`. Cualquier app local puede iniciar el servicio
directamente con un `Intent` falsificado, simulando una notificación push sin que pase
por Firebase, y disparar la lógica de `onMessageReceived` con datos controlados por el
atacante.

**Arreglo:**
- Unificar a un solo `FirebaseMessagingService` (revisar por qué hay dos registrados —
  probablemente una dependencia transitiva duplicada) para reducir superficie.
- En el manejador, no confiar ciegamente en los datos del `RemoteMessage`/`Bundle` para
  acciones sensibles (deep links, URLs, auto-login); validar origen y formato antes de usarlos.

---

## 5. [Bajo / informativo] Claves de Google expuestas en el manifest y en strings

```
com.google.android.geo.API_KEY = AIzaSyDmpiOPoWUolJN5F64dB7685Pvmpqe64Dc   (Maps)
google_api_key / google_crash_reporting_api_key = AIzaSyC8-XntaNuDupk7kOszu1Bbri0oapzbdQc
```

Es normal que las claves de Google estén en el cliente Android; no son secretas por sí
mismas, pero **deben estar restringidas**.

**Arreglo:** en Google Cloud Console, restringir cada clave a:
- Tipo de app Android, con el paquete exacto `com.synergo.puntada.app` y el SHA-1 del
  certificado de firma de **release** (no el de debug).
- Solo a las APIs que realmente usa (p. ej. Maps SDK for Android).

Si no están restringidas hoy, rotarlas después de aplicar la restricción.

---

## 6. [Bajo] `minSdkVersion=21` (Android 5.0, sin parches de seguridad desde 2017)

`targetSdkVersion=36` está bien actualizado, pero `minSdkVersion=21` permite instalar la
app en versiones de Android que ya no reciben parches de seguridad y carecen de
protecciones modernas (TLS 1.3 completo, Scoped Storage, etc.).

**Arreglo:** evaluar subir el mínimo soportado (24+ es razonable hoy) salvo que haya una
base de usuarios conocida en versiones muy antiguas que lo impida.

---

## 7. [Informativo] Lógica real (.NET) no auditada en esta pasada

El código propio de la app (llamadas a la API, autenticación, manejo de tokens, qué hace
exactamente al recibir `OPEN_APP_FROM_NOTIFICATION` o un push) vive en ensamblados .NET
empaquetados en `lib/arm64-v8a/libassemblies.arm64-v8a.blob.so`. jadx solo descompiló el
código Java/Kotlin "pegamento" (MAUI Essentials, Firebase, bindings de Android); no
descompila IL de .NET.

En este entorno no fue posible instalar las herramientas para extraer y descompilar esos
ensamblados (`pyxamstore` + `ilspycmd`/dotPeek), porque la política de la sandbox bloqueó
la instalación de paquetes. Para completar la revisión conviene hacerlo con el proyecto
original en Visual Studio / Rider, revisando especialmente:

- Dónde y cómo se guarda el token de sesión (debe ser `SecureStorage`, nunca
  `Preferences` ni un archivo plano).
- Si hay *pinning* de certificado o validación adicional de TLS más allá de lo que ya usa
  el `network_security_config`.
- Qué hace el handler de `OPEN_APP_FROM_NOTIFICATION` / `onMessageReceived` con los datos
  recibidos (punto 3 y 4 de arriba) — si navega, abre un WebView o ejecuta algo con esos
  datos sin validarlos.
- Si hay URLs, claves o endpoints de backend hardcodeados dentro del propio código C#.

---

## Resumen de prioridad

| # | Hallazgo | Severidad |
|---|----------|-----------|
| 1 | CA de usuario confiable en producción (`network_security_config`) | Alto |
| 2 | Dominio placeholder con cleartext permitido | Medio |
| 3 | `MainActivity` exportada, acción sin protección | Medio |
| 4 | `FirebaseMessagingService` duplicado y exportado sin permiso | Medio |
| 5 | Claves de Google sin confirmar restricción | Bajo |
| 6 | `minSdkVersion` muy antiguo | Bajo |
| 7 | Código .NET real no auditado (limitación de esta pasada) | Informativo |
