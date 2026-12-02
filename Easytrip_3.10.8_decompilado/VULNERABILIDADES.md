# Revisión de seguridad — Easytrip 3.10.8 (`com.easytrip.user`)

App nativa de Android (Java/Kotlin), **no ofuscada** a nivel de nombres de paquete/clase
bajo `com.easytrip.user` — se pudo leer el código real igual que con Chedraui. Es la app
mexicana de pago de peaje/RFID de Easytrip (procesa pagos con tarjeta vía Stripe,
recargas por SPEI/Banxico, y maneja los tags/etiquetas RFID de los vehículos).

---

## 1. [Alto] El `client_secret` de OAuth de Google está hardcodeado y se usa directo desde el celular

En `Constants.java`:

```java
CLIENT_ID_GOOGLE_SERVICE     = "895326648776-6q3v0...apps.googleusercontent.com";
CLIENT_SECRET_GOOGLE_SERVICE = "[REDACTADO — prefijo real: GOCSPX-...]";
GRANT_TYPE_GOOGLE_SERVICE    = "authorization_code";
URL_TOKEN_GOOGLE             = "https://accounts.google.com/o/oauth2/token";
```

Y se confirma el uso real en `GetTokenGoogleRequest` (el cuerpo exacto que se manda):

```java
public final class GetTokenGoogleRequest {
    @SerializedName("grant_type")    private final String grantType;
    @SerializedName("code")          private final String code;
    @SerializedName("client_id")     private final String clientId;
    @SerializedName("client_secret") private final String clientSecret;   // ← el secreto, en el body
    @SerializedName("redirect_uri")  private final String redirectUri;
}
```

Esto se manda con un POST directo a `accounts.google.com/o/oauth2/token` **desde la app**,
para intercambiar el código de autorización de "Iniciar sesión con Google" por un token,
incluyendo el `client_secret` en el cuerpo de la petición.

**Por qué es un problema:** Google diseñó el flujo de OAuth para apps instaladas
(móvil/desktop) precisamente para que **no necesiten un `client_secret`** — porque una
app distribuida públicamente no puede guardar un secreto de verdad (cualquiera la
descompila, como se hizo aquí). El prefijo `GOCSPX-` indica que el client fue registrado
como tipo "Aplicación web" (que sí tiene secreto) en vez de tipo "Android"/"Aplicación
instalada" (que no lo tiene), y luego ese secreto se metió en el cliente de todas formas.

Con el `client_id` + `client_secret` extraídos del APK, cualquiera puede:
- Hacerse pasar por la aplicación cliente de Easytrip frente a los servidores de Google
  para cualquier intercambio de código de autorización (dentro de lo que `redirect_uri`
  permita).
- Si en algún momento se obtiene o intercepta un `code` de autorización por otra vía (p.
  ej. algo tan simple como que el `redirect_uri` registrado sea predecible/público),
  completar el intercambio por un token sin necesitar nada más que este secreto.

**Arreglo (prioritario):**
- En Google Cloud Console, revocar/rotar este `client_secret` de inmediato.
- Reconfigurar el login de Google en la app usando un cliente de tipo **Android** (sin
  secreto) con el SDK de Credential Manager / Google Sign-In, que hace todo el
  intercambio de forma segura sin necesitar un `client_secret` en el cliente.
- Si el backend de Easytrip necesita completar el intercambio de código por token (por
  ejemplo para crear la sesión del usuario en su propio sistema), eso debe hacerlo el
  **servidor** de Easytrip, no la app — el `client_secret` debe vivir solo ahí.

---

## 2. [Medio] `android:allowBackup="true"` declarado explícitamente

```xml
<application android:allowBackup="true" ... >
```

A diferencia de las otras apps revisadas (que lo ponen en `false`), aquí está puesto
**explícitamente en `true`**. Esto permite extraer los datos privados de la app (lo que
sea que guarde en `SharedPreferences`/bases de datos locales — sesión, datos de la
tarjeta/tag RFID en caché) mediante `adb backup` en los dispositivos que lo permiten, sin
necesitar el teléfono rooteado.

**Arreglo:** cambiar a `android:allowBackup="false"`, o si se necesita backup para algo
específico, usar `android:dataExtractionRules` (Android 12+) para excluir explícitamente
cualquier archivo con tokens de sesión o datos de pago.

---

## 3. [Bajo] Tráfico en claro permitido hacia un subdominio de pruebas (`beta.easytrip.com.mx`)

```xml
<!-- res/xml/network_security_policy.xml -->
<domain-config cleartextTrafficPermitted="true">
    <domain includeSubdomains="true">beta.easytrip.com.mx</domain>
</domain-config>
```

El dominio de producción real (`BASE_URL_API = "https://easytrip.com.mx/"`) no está en
este build apuntando a `beta.*`, así que esto no afecta al tráfico normal de esta
versión. Pero la regla sigue compilada en el APK: si algún flujo, build futuro, o
configuración remota llega a apuntar a `beta.easytrip.com.mx`, ese tráfico viajaría sin
cifrar, interceptable por cualquiera en la misma red.

**Arreglo:** quitar esta excepción de la configuración de red de producción; si el
ambiente beta necesita cleartext, que sea solo en el build de desarrollo/debug, nunca en
el que se publica en la tienda.

---

## 4. [Informativo] Claves públicas presentes (no son el problema de fondo)

- `STRIPE_PUBLIC_KEY` (`pk_live_...`): es la clave **publicable** de Stripe, diseñada
  para ir en el cliente — no es un secreto (no permite cobrar ni acceder a la cuenta). No
  se encontró ninguna clave secreta de Stripe (`sk_live_`) en la app, que sí sería grave.
- `googlePlacesKey` / `google_api_key` (`AIzaSy...`): igual que en las otras apps,
  normal que estén en el cliente, hay que confirmar que estén restringidas por paquete y
  SHA-1 en Google Cloud Console.
- `BUILD_TYPE = "release"`, `DEBUG = false`: confirmado que es el build de producción.

---

## Resumen

| # | Hallazgo | Severidad |
|---|----------|-----------|
| 1 | `client_secret` de OAuth de Google hardcodeado y usado desde la app | **Alto** |
| 2 | `allowBackup="true"` explícito | Medio |
| 3 | Cleartext permitido hacia `beta.easytrip.com.mx` | Bajo |
| 4 | Claves públicas (Stripe publishable, Google) — normal, verificar restricciones | Informativo |
