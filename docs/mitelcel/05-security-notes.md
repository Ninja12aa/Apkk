# 05 — Notas de seguridad

Hallazgos de análisis estático únicamente. Ninguno fue confirmado con tráfico
real; se listan como candidatos a revisar en una prueba autorizada.

## 1. Endpoint de desarrollo/simulado hardcodeado en producción (media-alta)

`SpeedyRepository.i(ServerConfig)` fija, sin condición ni *flag* de build,
la operación `getPinPuk` a:

```
https://mi-telcel-lite-fb-dev-default-rtdb.firebaseio.com/version_11/simulatedApis/pinPuk/success.json
```

El propio nombre del host (`-fb-dev-`, "firebase dev") y de la ruta
(`simulatedApis/.../success.json`) indican que es infraestructura de
**desarrollo** que devuelve una respuesta simulada siempre exitosa, pero está
compilada en el build de producción (`composeApp_googleMobileServicesRelease`)
sin ningún mecanismo visible para sustituirla por un endpoint real. Si la
funcionalidad de PIN/PUK depende de esta llamada, el usuario de producción
recibe una respuesta de prueba; si además esta base de Firebase no requiere
autenticación para lectura, es trivial de descubrir y consultar directamente
desde fuera de la app.

## 2. Hosts con tráfico en claro permitido explícitamente (media)

`network_security_config.xml` marca `cleartextTrafficPermitted="true"` para
`apk.ctn.smapps.mx`, `cntest.smapps.mx` y `mtl.smapps.mx` — el mismo patrón ya
documentado en Claro Pay y Portal Express. El nombre `cntest` sugiere, de
nuevo, un host de pruebas ("content test") embebido en la política de red del
build de producción.

## 3. Contraseña transportada en un mapa de texto plano hacia la capa de red (informativo / diseño)

`SsoRemoteDataSource.authorizeLogin` arma `{"USERNAME": "52"+usuario,
"PASSWORD": password}` y lo pasa tal cual a `ServerRepository.d(...)`. No se
observó hashing/cifrado de la contraseña en el cliente antes de esa llamada
— lo cual es aceptable **si y solo si** el transporte es HTTPS de extremo a
extremo (no se detectó excepción de cleartext para el host de login,
`mi-telcel.smapps.mx`, así que presumiblemente viaja bajo TLS). Se documenta
como nota de diseño, no como vulnerabilidad confirmada, ya que no se
interceptó tráfico real.

## 4. Superficie de privacidad ampliada por SDKs de terceros integrados (media-alta, informativo)

Mi Telcel integra dos SDKs con permisos y comportamiento considerablemente
más invasivos que el resto de apps de esta serie:

- **DialMyApp** (`org.mbte.dialmyapp`): requiere y usa en runtime
  `READ_PHONE_STATE`, `CALL_PHONE`, `ANSWER_PHONE_CALLS`, `READ_CALL_LOG`,
  `PROCESS_OUTGOING_CALLS`, `RECEIVE_SMS`-equivalente (SMS Retriever), para
  mostrar un overlay de "¿quién llama?" en cada llamada entrante/saliente, un
  chat propio y sincronización de perfil con `dialmyapp.com`. Esto significa
  que, en la práctica, instalar "Mi Telcel" habilita un sistema de
  interceptación/anotación de **todas** las llamadas del teléfono, no solo
  las relacionadas con Telcel.
- **Amazonia** (`amazonia.iu.com.amlibrary`/`gpmanager`): muestra anuncios
  intersticiales y de video, incluida publicidad **durante llamadas
  telefónicas** (`InAppVideoActivity`, `InterstitialAdProgressActivity` con
  `taskAffinity` dedicado). Combinado con el permiso `ACCESS_BACKGROUND_LOCATION`
  y `ACCESS_FINE_LOCATION`, el perfilado publicitario resultante puede ser
  significativo.

Ninguno de los dos es exclusivo de esta app (son SDKs comerciales de terceros
usados por varias apps de telco en LatAm), pero su alcance de permisos no es
evidente para un usuario que instala "Mi Telcel" esperando solo
funcionalidades de autoservicio de cuenta.

## 5. Ausencia de Retrofit / routing centralizado dependiente de config remota (informativo)

Toda request de negocio pasa por `SpeedyRepository`, que resuelve la URL real
a partir de una clave de operación y una configuración descargada en runtime
(`ServerConfig`). Si ese endpoint de configuración (`url_configuration`
remoto, no identificado por nombre exacto en este análisis) fuera manipulable
por un atacante con control de red o de DNS, podría redirigir operaciones
sensibles (login, pago, OTP) a un host arbitrario — el mismo patrón de riesgo
ya señalado para Claro Pay con `url_configuration.json`. No se intentó
obtener ni manipular este config remoto; se documenta como superficie a
revisar en una prueba autorizada (¿el cliente valida el dominio recibido
contra una lista blanca antes de usarlo? ¿la respuesta está firmada?).

## Controles positivos observados

- `allowBackup="false"` — evita extracción de datos de la app vía backup de
  Android.
- `extractNativeLibs="false"`.
- Uso de excepciones tipadas y explícitas para estados de sesión
  (`AccessTokenExpiredException`, `SessionExpiredException`,
  `SsoMsisdnMismatchException`, etc.), lo que sugiere un manejo de sesión más
  cuidadoso que una simple comprobación de código HTTP.
- No se detectó ningún `TrustManager`/`HostnameVerifier` personalizado que
  deshabilite la validación TLS (a diferencia de buscarlo explícitamente en
  Claro Pay, aquí no se encontró ningún override de este tipo).

## Resumen de severidad

| # | Hallazgo | Severidad | Confirmado en tráfico real |
|---|---|---|---|
| 1 | Endpoint Firebase de desarrollo/simulado en build de producción (`getPinPuk`) | Media-Alta | No |
| 2 | Hosts con cleartext explícitamente permitido (`cntest.smapps.mx` et al.) | Media | No |
| 3 | Contraseña en mapa de texto plano hacia la capa HTTP | Informativo | No |
| 4 | SDKs de llamadas/ads con permisos amplios (DialMyApp, Amazonia) | Media-Alta (privacidad) | N/A (hallazgo de diseño, no de red) |
| 5 | Routing de endpoints dependiente de config remota sin verificación conocida | Informativo | No |

Todo lo anterior requiere pruebas dinámicas autorizadas (tráfico real,
entorno de prueba del equipo de seguridad de Telcel) para confirmarse como
vulnerabilidad explotable; aquí se documentan como candidatos surgidos del
análisis estático del código.
