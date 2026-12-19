# Interceptor de cabeceras y autenticación

Clase: `com.keepcalling.core.datasources.remote.retrofit.InterceptorForHeaders` (interceptor de OkHttp, se ejecuta en cada petición antes de enviarla).

## Cabeceras que agrega a toda llamada

| Cabecera | Valor | Origen |
|---|---|---|
| `Authorization` | `Basic base64("android:<password>")` | **Credencial fija embebida en el código**, igual para todas las marcas y todos los usuarios — no depende de quién esté logueado |
| `X-Session-Token` | Token de sesión del usuario actual | Guardado en Jetpack DataStore tras un `authenticate` exitoso (ver [04-endpoints.md](04-endpoints.md)); vacío si no hay sesión |
| `X-App-Language` | Idioma seleccionado en la app | DataStore |
| `X-App-Flavor` | Marca/flavor (`topup`, `keepcalling`, `mobilerecharge`, ...) | Build flavor, ver [01-overview.md](01-overview.md) |
| `X-App-Build-Number` | `versionCode` de la app | `getAppVersionCode()` |
| `User-Agent` | User-Agent propio de la app | `getUserAgent()` |

## Hallazgo: Basic Auth de aplicación hardcodeada

```java
byte[] bytes = "android:<password_embebida>".getBytes(...);
String basic = "Basic " + Base64.encodeToString(bytes, 0);
```

Es una única pareja usuario/contraseña (`android` + una contraseña fija) compilada directamente en el APK, igual en cada instalación de cada una de las once marcas. Cualquiera que decompile el binario (como se hizo en este análisis) la extrae sin esfuerzo adicional. Cumple el mismo rol que los `consumer_secret` de Petco: es el "pase de entrada" de la *aplicación* como cliente ante el backend, no una credencial de usuario — pero a diferencia de Petco (OAuth2 con client credentials por entorno), aquí es una sola Basic Auth fija que viaja en **todas** las peticiones, incluidas las que no requieren sesión. El valor real no se reproduce en este documento ni en el repositorio por tratarse de una credencial potencialmente activa; ver la nota de la conversación de análisis para su ubicación exacta en el código (`InterceptorForHeaders.a()`).

**Recomendación**: tratar esta credencial como comprometida (es trivial de extraer del APK público) y, si el backend la usa para algo más que identificar "es la app oficial", considerar un esquema que no dependa de un secreto estático compartido por todos los clientes.

## El token de sesión (`X-Session-Token`)

A diferencia del `Bearer {access_token}` de OAuth2 que usa Petco, aquí la sesión del usuario viaja en una cabecera personalizada, `X-Session-Token`, cuyo valor se obtiene de la respuesta del método `authenticate` (modelo `AuthenticationInfo`) y se persiste en Jetpack DataStore (más seguro por diseño que `SharedPreferences` en texto plano, aunque no se confirmó si DataStore está cifrado en este caso — ver [07-security-notes.md](07-security-notes.md)).

## Reescritura a sandbox

El mismo interceptor decide, por cada petición, si debe cambiarla de `BASE_URL` a `SANDBOX_URL` según un flag local (ver [03-backends.md](03-backends.md)) — no es el servidor quien decide el entorno, es el cliente.
