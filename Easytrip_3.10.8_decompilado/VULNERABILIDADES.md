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

## 1.1 [Medio] El token de sesión se guarda en `SharedPreferences` sin cifrar — y además se puede sacar por backup (ver punto 2)

```java
// TokenManager.java
public final void persistTokenData(String tokenValue, String username) {
    this.persistData.setPreferenceBooleanByKey("isAuthenticated", true);
    this.persistData.setPreferenceStringByKey(SDKConstants.PARAM_ACCESS_TOKEN, tokenValue);
    this.persistData.setPreferenceStringByKey("userNameKey", username);
}
```

`PersistData` usa `PreferenceManager.getDefaultSharedPreferences(context)` — es decir,
**`SharedPreferences` normal, no `EncryptedSharedPreferences`** ni nada respaldado por el
Keystore de Android. El token de acceso completo queda en un archivo XML plano dentro del
almacenamiento privado de la app.

En un dispositivo normal (sin root) esto no es alcanzable por otras apps. Pero
combinado con el punto 2 de abajo (`allowBackup="true"`), significa que **el token de
sesión completo sale tal cual en un `adb backup`**, sin que haga falta ni rootear el
teléfono ni ningún exploit — solo acceso físico/USB al dispositivo desbloqueado (o backup
en la nube si el fabricante lo permite).

**Arreglo:** migrar el token (y cualquier dato de sesión) a `EncryptedSharedPreferences`
o al Android Keystore directamente, y corregir el punto 2 (`allowBackup`).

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

## 3.1 [Positivo] La API exige explícitamente el header de Authorization en todas las rutas

Se revisó `ApiService.java` completo (más de 70 endpoints: cuentas, tags RFID, tarjetas,
recargas por tarjeta/SPEI/PayPal/OXXO, direcciones, facturación). **Todas y cada una**
de las funciones reciben `@Header("Authorization") String` como parámetro obligatorio
del método — a diferencia de Chedraui, donde varios endpoints simplemente omitían el
token por completo en el código. Aquí, para que una llamada salga sin token, alguien
tendría que pasar explícitamente una cadena vacía — el diseño no lo deja pasar por
omisión. Esto no prueba que el servidor valide bien ese token en cada ruta (eso ya es
responsabilidad del backend), pero el lado del cliente está hecho de forma consistente.

También se buscó manejo de JWT (hay una librería, Nimbus JOSE+JWT, entre las
dependencias) por si el token se decodificaba o verificaba de forma insegura en el
cliente — el único uso encontrado es una importación (`JWKParameterNames`) que no se
usa en ningún lado del código propio de la app; no hay verificación ni decodificación de
JWT hecha a mano. No es un hallazgo, se descarta explícitamente.

---

## 3.2 [Medio / a verificar] Activar un tag RFID solo requiere conocer su "PAN", sin ningún código de verificación adicional

Para vincular un tag físico nuevo a la cuenta (`ActiveNewTagFragment`), el campo clave es
`tagPan`:

```java
// se puede escribir a mano...
fragmentActiveNewTagBinding4.tagPanInput.setError(...)
// ...o llenar escaneando un código de barras del propio tag:
fragmentActiveNewTagBinding.tagPanInput.setText(barcode.getDisplayValue());
```

y se manda así al backend:

```java
@POST("api/v1/tags/assign")
activeNewTag(Authorization, ActiveNewTagRequest{ tagPan, vehicleAlias, vehicleClass, ... })

@POST("api/v1/tags/activate")
activeTag(Authorization, ActiveTagRequest{ tags: [tagPan, ...] })
```

No hay ningún campo adicional (PIN, código de activación, prueba de compra) — solo el
`tagPan` y la sesión del usuario que hace la petición. Si el `tagPan` es un identificador
secuencial o de poca entropía (algo común en numeración de tags RFID de fábrica, que
además suele imprimirse visible en el empaque y pasa por manos de distribuidores antes de
llegar al cliente), alguien con sesión válida en la app podría, en teoría, intentar
reclamar/activar un tag que todavía no le pertenece probando valores cercanos al suyo.

No se pudo confirmar el formato real del `tagPan` (longitud, si es aleatorio o
secuencial) ni si el servidor valida la propiedad del tag antes de aceptar la activación
— esto requiere verificarlo contra el backend real o con la documentación del fabricante
del tag.

**Arreglo:** si el `tagPan` no es ya un identificador de alta entropía, el servidor debe
exigir una prueba adicional de posesión física (p. ej. un código de activación impreso
aparte del número visible del tag, o vincular la activación a la compra registrada de
ese tag específico) antes de asociarlo a una cuenta.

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
| 1.1 | Token de sesión en `SharedPreferences` sin cifrar | Medio |
| 2 | `allowBackup="true"` explícito (agrava el 1.1: el token sale por backup) | Medio |
| 3 | Cleartext permitido hacia `beta.easytrip.com.mx` | Bajo |
| 3.1 | Toda la API exige Authorization explícito por diseño (control positivo) | — |
| 3.2 | Activar un tag RFID solo requiere el `tagPan`, sin código adicional (a verificar formato/entropía) | Medio (a confirmar) |
| 4 | Claves públicas (Stripe publishable, Google) — normal, verificar restricciones | Informativo |
