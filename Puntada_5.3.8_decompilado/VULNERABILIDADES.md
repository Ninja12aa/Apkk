# Revisión de seguridad — Puntada 5.3.8 (`com.synergo.puntada.app`)

Revisión estática sobre el APK descompilado: manifest, recursos, wrappers Java/Kotlin
generados por jadx, **y además** el ensamblado .NET propio de la app (`Puntada.dll`),
extraído del `AssemblyStore` (`lib/arm64-v8a/libassemblies.arm64-v8a.blob.so`),
descomprimido (formato `XALZ`/LZ4) e inspeccionado a nivel de metadatos y cadenas
(tablas `#~`, heap `#US`) con `dnfile`. No se dispuso de SDK de .NET/ILSpy en este
entorno para una descompilación completa a C#, así que el análisis del código propio se
basa en nombres de tipos/métodos y en las cadenas literales embebidas, no en el IL
completo — ver el punto 8 sobre esa limitación residual.

Todos los parches deben aplicarse en el **proyecto .NET MAUI original** (no en este APK
descompilado) y luego recompilar y firmar de nuevo.

---

## 0. [Alto] Posible clave de firma de API hardcodeada en el cliente (`cwi0206132q1`)

En las cadenas literales de `Puntada.dll` aparece, en este orden, dentro del mismo bloque:

```
Signed requests require a non-empty UserName.
Signed requests require an explicit ApiKey.
apikey
]
cwi0206132q1
request
Signed requests require a non-empty Token.
Signed requests require a non-empty Signature.
```

Esto corresponde casi con certeza a la clase que firma las peticiones a
`https://api.yena.com.mx/mobile/v5.0` (mensajes de validación de `UserName`, `ApiKey`,
`Token`, `Signature`). El literal `cwi0206132q1` aparece justo entre el nombre de campo
`apikey` y el de `request`, lo que indica que es el **valor constante** usado como
`ApiKey` para firmar las peticiones — es decir, un secreto compartido compilado dentro
del cliente, extraíble por cualquiera que descompile el APK (como se hizo aquí).

Si el backend usa ese valor estático para validar/firmar solicitudes, un atacante puede
reconstruir firmas válidas y llamar a la API directamente sin pasar por la app.

**Arreglo:**
- Confirmar en el código fuente (clase `RequestBase`/`Requests` en `Puntada.dll`) si
  `cwi0206132q1` es en efecto el `ApiKey` de firma.
- No usar un secreto estático embebido como mecanismo de autorización. La autorización
  real debe depender de la sesión del usuario (token emitido tras login), no de una
  clave fija igual para todas las instalaciones de la app.
- Si debe existir un `ApiKey` de identificación de cliente, tratarlo como público (no
  como secreto de autorización) y reforzar el backend con autenticación de usuario +
  límites de tasa por cuenta/IP.
- Rotar este valor en el backend y revisar logs por abuso con firmas válidas no
  originadas en la app real.

---

## 0.1 [Medio] Pantalla "Developer" con herramientas sensibles, presente y registrada en producción

`Puntada.dll` contiene una `DeveloperPage` registrada como ruta de navegación de Shell
(aparece junto a `HomePage`, `InvoiceSettingsPage`, etc. en la tabla de rutas) y un
`MainMenuFlyout.Developer_Clicked` que lleva a ella. Sus acciones incluyen:

- `GetFireBaseToken_Clicked` — muestra el token de Firebase del dispositivo.
- `ShareCrashLog_Clicked` — comparte el log de errores (puede incluir trazas con datos
  sensibles o rutas internas).
- `GetPhoto_Clicked`, `CopyPasteboard_Clicked` / "Read PasteBoard" / "Set PasteBoard".
- `TestLocationService_Clicked`, `TestQRCode_Clicked`, `LaunchApp_Clicked`.

Nada en las cadenas indica que esté detrás de un `#if DEBUG` o de un flag remoto — está
compilado y registrado igual que cualquier otra página de la app de release.

**Arreglo:** envolver el registro de la ruta y la entrada del menú en `#if DEBUG`, o
detrás de un feature flag controlado por el backend que esté apagado en producción.
Nunca dejar alcanzable por el usuario final una herramienta que expone el token push o
comparte el log de errores.

---

## 0.2 [Bajo / sin confirmar] Posible material criptográfico embebido como datos estáticos

Existe una clase `Cryptography` en `Puntada.dll`, y el ensamblado tiene un
`<PrivateImplementationDetails>` con tipos `InlineArray2`/`InlineArray3` — la forma en
que el compilador de C# almacena inicializadores de `byte[]` literales (p. ej. una clave
o IV de AES escritos directamente en el código). No aparece ninguna cadena de texto
relacionada con AES/HMAC/RSA en el heap de strings, lo cual es consistente con que el
material esté como bytes crudos en vez de texto — pero esto no se pudo confirmar sin
descompilar el IL completo.

**Arreglo:** revisar directamente `Cryptography.cs` en el proyecto fuente; si contiene
una clave simétrica fija, moverla al servidor o derivarla por sesión en vez de
hardcodearla en el cliente.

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

## 7. Endpoints de backend confirmados (no es un hallazgo, es contexto)

Extraídos del heap de strings de `Puntada.dll`, todos por HTTPS:

```
https://api.yena.com.mx/mobile/v5.0
https://crm.datoslibres.mx/api/yena
https://webhook.yena.com.mx/coupon/
https://www.yena.com.mx / https://www.puntada.com.mx
```

Esto confirma que el dominio placeholder `your-api-domain.com` del punto 2 no es un
endpoint real usado por la app — es basura de plantilla sin limpiar, pero no expone nada
por sí sola.

---

## 8. [Informativo] Límite de esta pasada sobre el código .NET

Se extrajo y descomprimió `Puntada.dll` (el ensamblado propio de la app, dentro del
`AssemblyStore`) y se inspeccionaron sus tablas de metadatos y su heap de cadenas. Esto
permitió los hallazgos 0, 0.1 y 0.2 de arriba. Lo que **no** se hizo por falta de SDK de
.NET/ILSpy en este entorno (y el entorno por defecto no se amplió a los hosts de
descarga de .NET, a pedido del usuario) es una descompilación completa a C# legible con
cuerpos de método. Eso significa que:

- El punto 0 (clave de firma) se infiere por la posición de la cadena en el heap, no se
  vio el código exacto que la usa — hay que confirmarlo leyendo `RequestBase`/`Requests`
  en el proyecto fuente.
- El punto 0.2 (posible clave criptográfica en bytes crudos) no se pudo confirmar en
  absoluto, solo se señaló como punto a revisar.
- No se revisó dónde se guarda el token de sesión (`SecureStorage` vs `Preferences`) ni
  si hay *pinning* de certificado adicional, porque eso requiere ver cuerpos de método.

Para cerrar esto, lo más directo es abrir el proyecto original en Visual Studio/Rider (o
correr ILSpy/dotPeek sobre `Puntada.dll`, que ya quedó descomprimido y es un ensamblado
.NET válido) y revisar esas clases puntuales.

---

## Resumen de prioridad

| # | Hallazgo | Severidad |
|---|----------|-----------|
| 0 | Posible clave de firma de API hardcodeada (`cwi0206132q1`) | Alto |
| 1 | CA de usuario confiable en producción (`network_security_config`) | Alto |
| 0.1 | Pantalla "Developer" (token FCM, crash log) viva en producción | Medio |
| 2 | Dominio placeholder con cleartext permitido | Medio |
| 3 | `MainActivity` exportada, acción sin protección | Medio |
| 4 | `FirebaseMessagingService` duplicado y exportado sin permiso | Medio |
| 0.2 | Posible clave criptográfica en bytes crudos (sin confirmar) | Bajo |
| 5 | Claves de Google sin confirmar restricción | Bajo |
| 6 | `minSdkVersion` muy antiguo | Bajo |
| 8 | Código .NET sin descompilar completo (limitación de esta pasada) | Informativo |
