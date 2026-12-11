# Vulnerabilidades (candidatas) — Scorpion 1.5.34

**App:** Scorpion (`mx.blimp.scorpion`)
**Tipo de app:** Android nativo (Java/Kotlin) — app de **punto de venta móvil (mPOS)** para comercios: integra SDKs de fabricantes de lectores de tarjeta Bluetooth/chip (**bbPOS**, **Landicorp**/VanStone VM30), mensajería financiera **jPOS** (ISO-8583) y una pasarela de pagos de terceros, **MexPago** (`com.mexpago.vm30sdk`).
**Fuente:** decompilación con jadx (10,904 archivos Java) + lectura directa de `AndroidManifest.xml`/`res/xml`.
**CWE principales:** CWE-798 (Use of Hard-coded Credentials), CWE-319 (Cleartext Transmission of Sensitive Information), CWE-326 (Inadequate Encryption Strength / auth débil en la operación más sensible).

## Resumen ejecutivo

Esta es la app con el hallazgo más grave de toda la serie analizada hasta ahora: **las credenciales de producción de la cuenta comercial de la pasarela de pagos MexPago (usuario, contraseña y llave privada de API) están embebidas en texto plano dentro del APK**, y se confirmó que se usan activamente para firmar peticiones reales contra `https://www.mexpago.com`. Además, la URL base principal de la API propia de Scorpion viaja por **HTTP sin cifrar**, y las llamadas de procesamiento/cancelación de transacciones hacia MexPago usan un esquema de autenticación más débil (un blob Blowfish con la hora actual) que el usado para la operación de "enviar recibo por correo" (firma HMAC con llave pública/privada reales) — una inconsistencia que sugiere que la protección de las operaciones más sensibles no fue pensada con el mismo cuidado que las menos sensibles.

Ninguno de estos hallazgos fue probado contra el backend real de MexPago o Scorpion — son observaciones confirmadas en el código del cliente, no explotaciones verificadas en producción. Dado que una de ellas implica credenciales reales de una cuenta comercial activa, se recomienda **rotar esas credenciales de inmediato** independientemente de cualquier prueba adicional.

---

## 1. Credenciales de producción de MexPago embebidas en texto plano (CRÍTICO)

**Archivo:** `mx/blimp/scorpion/Constants.java`

```java
public static final String MEXPAGO_AMBIENTE = "PROD";
public static final String MEXPAGO_PROD_ID_COMERCIO = "[REDACTED]";
public static final String MEXPAGO_PROD_ID_USUARIO = "[REDACTED]";
public static final String MEXPAGO_PROD_LLAVE_PRIVADA = "[REDACTED-UUID]";
public static final String MEXPAGO_PROD_LLAVE_PUBLICA = "[REDACTED-BASE64-UUID]";
public static final String MEXPAGO_PROD_LOGIN_CONTRASENA = "[REDACTED]";
public static final String MEXPAGO_PROD_LOGIN_USUARIO = "[REDACTED-EMAIL]";
public static final String MEXPAGO_PROD_NOMBRE_COMERCIO = "GRUPO SCORPION";
```

También existen credenciales de **desarrollo** igualmente embebidas (usuario/contraseña y par de llaves DEV, mismo patrón que las de producción — valores omitidos aquí por el mismo motivo).

**Uso confirmado en código real** (no es una constante muerta): `MexpagoUtil.java` construye una petición y la firma directamente con estas llaves de producción:

```java
// mx/blimp/util/MexpagoUtil.java
ConexionRest conexionRest = new ConexionRest(Constants.MEXPAGO_AMBIENTE, activity); // AMBIENTE = "PROD"
...
jSONObject = conexionRest.firma(jSONObject2, Constants.MEXPAGO_PROD_LLAVE_PUBLICA, Constants.MEXPAGO_PROD_LLAVE_PRIVADA);
```

Y en `ConexionRest.java` (dentro del propio SDK de MexPago, también decompilado del APK):

```java
public JSONObject firma(JSONObject jSONObject, String str, String str2) {
    return getRespuestaInterfaceKeys(this.urlHost + "firma", jSONObject, str, str2);
}
// ...
httpsURLConnection4.setRequestProperty("ACCESS-KEY", str2);      // la llave pública
httpsURLConnection4.setRequestProperty("ACCESS-TIME", valueOf);
httpsURLConnection4.setRequestProperty("ACCESS-SIGN", format);   // HMAC-SHA256 con la llave privada
```

**Por qué es crítico:** cualquiera que descargue el APK público (lo que se hizo aquí, de forma trivial, con jadx) obtiene el usuario, la contraseña y la llave privada de la cuenta comercial real **"GRUPO SCORPION"** (ID comercio real) en el ambiente de **producción** de MexPago. Con esto, un atacante puede:
- Autenticarse directamente contra la API de MexPago como el comercio Scorpion, sin pasar por la app ni por ningún dispositivo de un usuario legítimo.
- Firmar peticiones válidas (HMAC-SHA256 con la llave privada real) para cualquier endpoint que use ese esquema de autenticación.
- Potencialmente consultar o manipular transacciones, recibos y datos asociados a la cuenta comercial, dependiendo de qué operaciones expone la API de MexPago bajo esas credenciales.

**Clasificación:** CWE-798 (Use of Hard-coded Credentials). Severidad: **crítica** — son credenciales reales de una cuenta de producción con acceso a una pasarela de pagos.

**Recomendación inmediata:** rotar el usuario/contraseña y regenerar el par de llaves pública/privada de MexPago para ese comercio, y mover cualquier operación que requiera la llave privada al backend propio de Scorpion (nunca al cliente).

---

## 2. Autenticación más débil en el procesamiento de transacciones que en el envío de recibos

**Archivo:** `com/mexpago/vm30sdk/app/peticiones/ConexionRest.java`

El mismo SDK define dos patrones de autenticación distintos para distintas operaciones:

| Operación | Método | Autenticación |
|---|---|---|
| `firma` (enviar recibo por correo) | `getRespuestaInterfaceKeys(...)` | Llave pública como `ACCESS-KEY` + firma `HMAC-SHA256` con la llave privada (`ACCESS-SIGN`) + timestamp (`ACCESS-TIME`) |
| `procesarTransaccion` / `procesarCancelacion` (**procesar y cancelar el cobro real con tarjeta**) | `getRespuestaInterface(...)` | Solo un campo `"key"` con un blob Blowfish (clave fija embebida, ver hallazgo 3) del timestamp actual |
| `validaMPOS` / `validaLogin` / `asignarSucursal` | `getRespuestaInterface(...)` | Igual, solo el blob Blowfish |

**Por qué es un problema:** la operación de **negocio más sensible** (cobrar o cancelar un cargo real con tarjeta) usa el esquema de autenticación **más débil** de los dos disponibles en el propio SDK — un valor derivado de cifrar la hora actual con una clave simétrica fija, sin involucrar ninguna llave específica del comercio ni una firma por petición. En cambio, la operación de menor criticidad (reenviar un recibo por correo) sí usa firma HMAC con llaves de comercio reales. Esto sugiere que el diseño de autenticación no fue pensado en función de la sensibilidad real de cada operación.

**Clasificación:** CWE-326 (Inadequate Encryption Strength) / diseño de autenticación inconsistente.

---

## 3. Clave Blowfish fija ocultada en una librería nativa (ofuscación, no secreto real)

```java
// com/mexpago/vm30sdk/utils/ApiKeyUtil.java
public native String getBlowKey();
private ApiKeyUtil() { System.loadLibrary("api_keys"); }
```

El valor que protege *todas* las llamadas del SDK de MexPago que no usan HMAC (incluyendo procesar/cancelar transacciones) es una clave Blowfish fija, pero en vez de estar en el código Java (donde sería trivial de leer, como las credenciales del hallazgo 1), se movió a una librería nativa (`libapi_keys.so`) — el mismo patrón de "ocultar el secreto en código nativo en vez de no tener un secreto compartido" visto en el análisis de CuentaMonedero. No se extrajo el valor concreto en esta pasada (requeriría el mismo tipo de análisis con Ghidra hecho para CuentaMonedero), pero el patrón arquitectónico —un secreto estático compartido por todas las instalaciones de la app, protegiendo la operación de cobro— es en sí mismo el problema de fondo, independientemente de cuánto cueste extraerlo.

**Clasificación:** CWE-798 / CWE-656 (Reliance on Security Through Obscurity).

---

## 4. Tráfico HTTP sin cifrar habilitado para la API principal de Scorpion

**Archivo:** `res/xml/network_security_config.xml`

```xml
<domain-config cleartextTrafficPermitted="true"><domain includeSubdomains="true">scorpionapps.mx</domain></domain-config>
<domain-config cleartextTrafficPermitted="true"><domain includeSubdomains="true">caltec.mx</domain></domain-config>
<domain-config cleartextTrafficPermitted="true"><domain includeSubdomains="true">70.32.94.86</domain></domain-config>
<domain-config cleartextTrafficPermitted="true"><domain includeSubdomains="true">servermysql.epsolutions.mx</domain></domain-config>
<domain-config cleartextTrafficPermitted="true"><domain includeSubdomains="true">refil.com.mx</domain></domain-config>
```

**Uso real confirmado** (`mx/blimp/scorpion/Constants.java`):
```java
public static final String IMAGE_URL_FORMAT = "http://70.32.94.86/imagenes/%s.jpg";
public static final String IMAGE_URL_FORMAT_2 = "http://scorpionapps.mx:8080/api/promocion/imagen2/%s";
public static final String I_BASE_URL = "http://scorpionapps.mx:8080/";              // base URL de la API principal de Scorpion
public static final String I_BASE_URL_CANCELAR = "http://servermysql.epsolutions.mx/"; // endpoint de cancelación
```

**Por qué es un problema:** `I_BASE_URL`, la URL base de la API propia de Scorpion (puerto 8080, sin TLS), viaja en claro. Cualquier petición hecha contra esa base (probablemente incluye login, datos de promociones/club de comerciante, y quizás el flujo de cancelación vía `I_BASE_URL_CANCELAR`) es interceptable por cualquiera en la misma red, sin necesitar MITM con certificado falso. El nombre del dominio `servermysql.epsolutions.mx` sugiere además una exposición directa o cercana a una base de datos a través de HTTP sin cifrar — no se profundizó en qué expone exactamente ese endpoint.

**Clasificación:** CWE-319 (Cleartext Transmission of Sensitive Information).

---

## 5. `allowBackup="true"`

**Archivo:** `AndroidManifest.xml` — `android:allowBackup="true"`.

Permite extraer los datos de la app (SharedPreferences, bases de datos locales, posibles tokens de sesión cacheados) vía `adb backup` en dispositivos con depuración USB habilitada, sin necesitar root. No se profundizó en qué datos sensibles quedarían expuestos por esta vía en este análisis — queda como punto a verificar junto con el almacenamiento local de la app.

**Clasificación:** CWE-312 (Cleartext Storage, en combinación con lo que se almacene localmente) — por sí solo, severidad baja/media.

## 6. Flujo de OTP de registro — sin límite visible de intentos de validación (no confirmado)

`VerificacionOtpActivity.java` limita a **3 reenvíos** del código OTP (`reintentosOtp >= 3`), pero no se observó, del lado del cliente, ningún contador equivalente para **intentos fallidos de validación** del código de 6 dígitos (`validarCodigoOtp()` se puede invocar repetidamente sin límite visible en esta clase). Si el backend tampoco aplica un límite de intentos de validación (no verificado), un código de 6 dígitos sería potencialmente fuerza-bruteable en la ventana de vigencia del OTP. Requiere tráfico real para confirmar si el servidor aplica throttling/lockout.

**Clasificación:** CWE-307 (Improper Restriction of Excessive Authentication Attempts) — candidato, no confirmado.

## Alcance y limitaciones

- Análisis 100% estático sobre el APK decompilado con jadx. No se interceptó tráfico real (HAR) ni se probó nada contra los backends de Scorpion o MexPago.
- No se profundizó en el flujo completo de captura de datos de tarjeta vía el lector Bluetooth (SDKs bbPOS/Landicorp/VM30) ni en el contenido exacto de los mensajes ISO-8583 (jPOS) — queda como superficie adicional a revisar si se continúa el análisis.
- No se extrajo el valor real de la clave Blowfish embebida en `libapi_keys.so` (requeriría el mismo tipo de análisis nativo con Ghidra hecho para CuentaMonedero).
- El hallazgo 1 (credenciales de producción) es el más urgente de confirmar y remediar de todos los documentos de esta serie: a diferencia de los candidatos a IDOR en otras apps, aquí no hace falta tráfico real para confirmar el impacto — las credenciales están literalmente en el binario.
