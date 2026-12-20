# 03 — Backends y configuración remota

## Hosts

De `network_security_config.xml` (dominios con `cleartextTrafficPermitted="true"`,
es decir, HTTP explícitamente permitido además de HTTPS):

| Host | Nota |
|---|---|
| `apk.ctn.smapps.mx` | — |
| `cntest.smapps.mx` | **"cntest"** sugiere *content test*: entorno de pruebas embebido en el build de producción, mismo patrón visto en Claro Pay (hosts UAT dentro del APK prod). |
| `mtl.smapps.mx` | — |

Host de producción confirmado **fuera** de esa lista (por tanto solo
accesible por HTTPS, sin excepción de cleartext) encontrado como literal en
código:

| Host | Dónde aparece |
|---|---|
| `mi-telcel.smapps.mx` | Literal en `LoginCdrTracker.java`, usado como etiqueta de tracking: `https://mi-telcel.smapps.mx/security2/1.0.0/v3/token` |

Además, un endpoint *fallback* apunta a infraestructura de **Firebase
Realtime Database de desarrollo**, hardcodeado en el build de producción (ver
hallazgo en `05-security-notes.md`):

```
https://mi-telcel-lite-fb-dev-default-rtdb.firebaseio.com/version_11/simulatedApis/pinPuk/success.json
```

## Resolución de endpoints: configuración remota (`ServerConfig`)

A diferencia de Petco/TopUp (endpoints fijos en interfaces Retrofit), Mi
Telcel resuelve cada endpoint en tiempo de ejecución contra un mapa
`operación → URL` que se construye así (`SpeedyRepository.i(ServerConfig)`):

```kotlin
// Pseudocódigo reconstruido del bytecode:
fun i(serverConfig: ServerConfig) {
    val protocol = serverConfig.protocol         // "https"
    val domain = serverConfig.domain             // host remoto, no hardcodeado
    val port = serverConfig.port                 // opcional
    for (apiObject in serverConfig.apis.functionalities +
                       serverConfig.apis.statistics +
                       serverConfig.apis.frames +
                       serverConfig.apis.sso2 +
                       serverConfig.apis.mobileFirst2) {
        operationMap[apiObject.key] = "$protocol://$domain$port${apiObject.value}"
    }
    // Fallbacks hardcodeados si el config remoto no trae la clave:
    operationMap.putIfAbsent("validateUserInformation",
        "$protocol://$domain$port/users/1.0.0/info/validate")
    operationMap.putIfAbsent("billingPaymentFrame",
        "$protocol://$domain$port/IFrames/1.0/frames/v2/billing-payment/build")
    operationMap["getPinPuk"] =
        "https://mi-telcel-lite-fb-dev-default-rtdb.firebaseio.com/version_11/simulatedApis/pinPuk/success.json"
}
```

Es decir: la gran mayoría de rutas **no están en el APK** — solo el *nombre*
de la operación (ej. `"validateUserInformation"`, `"billingPaymentFrame"`,
`"getPinPuk"`) y, para dos de ellas, una ruta de reserva por si el config
remoto no la trae. Este diseño es equivalente, en intención, al
`url_configuration.json` de Claro Pay. Cuando `SpeedyRepository.b(operación)`
no encuentra la clave en el mapa, lanza
`RuntimeException("OPERATION PATH NOT DEFINED FOR OP ID: ...")`.

**No se intentó obtener el `ServerConfig` real** (requeriría una petición de
red activa, fuera de alcance de este análisis estático), así que la mayoría
de rutas documentadas en `04-endpoints.md` son **claves de operación
confirmadas en el código**, no URLs completas — salvo las tres excepciones de
arriba, que sí son rutas literales.

## Headers comunes

Inyectados por el interceptor del cliente Ktor principal en cada petición:

| Header | Contenido |
|---|---|
| `App-Version` | Versión de la app |
| `Code-Version` | Código de versión |
| `Device-Id` | Identificador de dispositivo |
| `Os` | Sistema operativo |
| `Os-Version` | Versión de SO |
| `X-Channel` | Canal de distribución |
| `tipoRequest` | Fijo en `"1"` |

## Autenticación (SSO)

`SsoRemoteDataSource` implementa un flujo tipo OAuth2 con 5 pasos
identificados en el código (`authorizeLogin`, `fetchTokensLogin`, y métodos
internos `a`/`b`/`c`/`d`/`e`):

1. **`authorizeLogin(usuario, password)`** — antepone `"52"` (lada de México)
   al usuario (`"52" + usuario`) y arma un mapa `{"USERNAME": ..., "PASSWORD":
   ...}` que se envía vía `ServerRepository.d(...)`. La contraseña viaja en
   claro dentro de ese mapa hasta la capa de transporte (que es HTTPS, no se
   detectó envío por HTTP en este paso).
2. El resultado se parsea con `f(str, str2)` buscando `code=`, `error=` o
   `error_description=` en la respuesta (patrón de *redirect* típico de un
   *authorization code grant*).
3. **`c(code)`** intercambia el código por una respuesta de la que se extrae
   el token.
4. **`g(str)`** valida que la respuesta contenga `"access_token"` y la
   deserializa como `TokenApiResponse{accessToken, refreshToken, expiresIn}`.
5. El endpoint de token está etiquetado en el *CDR tracker* de login como
   `https://mi-telcel.smapps.mx/security2/1.0.0/v3/token` (ver arriba).

Excepciones tipadas que modelan los estados de sesión:
`AccessTokenExpiredException`, `SessionExpiredException`,
`SsoMsisdnMismatchException`, `SsoSessionNotFoundException`, `OtpException`,
`PasswordChangedException`, `MissingHeadersException`,
`AccountNotRegisteredException` — indican un esquema de sesión con *refresh*
de tokens (`SpeedyRepository.tryRefreshTokens`/`forceRefreshSession`) y
validación cruzada de MSISDN (número de línea) contra la sesión SSO.
