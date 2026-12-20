# 03 — Backends y configuración remota

## Hallazgo clave: configuración completa embebida en assets

Se encontró, dentro de `assets/composeResources/com.speedymovil.wire.generated.resources/files/`,
un archivo **`generalConfs.json`** (88 KB) empaquetado en el propio APK, que
contiene la configuración *fallback* local completa — incluido el mapa real
`operación → ruta` (`serverConfig.apis.functionalities`, 45 entradas) y
varios bloques de credenciales/endpoints de SSO (`sso`, `sso2`, `mobileFirst`,
`mobileFirst2`, `crud-B2F`). Esto permitió reemplazar casi todas las
"claves de operación sin ruta" documentadas en la versión anterior de este
documento por **rutas completas confirmadas**.

Hay además 8 archivos `confsContent<Perfil>.json` (`Amigo`, `Asignado`,
`Corporativo`, `Empleado`, `InternetEnCasa`, `Masivo`, `MasivoMix`,
`Unknown`) — se verificaron y **no** contienen endpoints de API, solo
contenido de UI (iconos, textos, secciones del home) por tipo de perfil de
cliente.

## Hosts

### Host principal de API (confirmado en `generalConfs.json`)

```json
"serverConfig": { "protocol": "https", "domain": "mi-telcel.smapps.mx", "port": "443", "timeout": 5000 }
```

### Host de contenido estático (CDN)

`mtcontenido.smapps.mx` — sirve iconos SVG, banners y páginas de
términos y condiciones (ej. `/mtlite/accessCards/icons/*.svg`,
`/mtlite/tyc/generales/CondicionesDeUso-EDC-Consumo.html`).

### Hosts con cleartext explícitamente permitido (`network_security_config.xml`)

| Host | Nota |
|---|---|
| `apk.ctn.smapps.mx` | — |
| `cntest.smapps.mx` | **"cntest"** sugiere *content test*: host de pruebas embebido en el build de producción. |
| `mtl.smapps.mx` | Reaparece como host del *callback* de SSO de prueba (`mtl.smapps.mx:1333/sso/callback`), ver abajo. |

### Hosts de identidad / SSO / MobileFirst (todos nuevos, confirmados en `generalConfs.json`)

| Host | Uso |
|---|---|
| `oid.telcel-id.com` (puertos 9000/9001) | Proveedor OpenID Connect de prueba: `authorize`, `token`, `otp/create` |
| `telcel.apps.ocp-prod.clarodigital.net` | Backend MobileFirst (IBM MFP) — alta/consulta/modificación de usuario SSO. El nombre del *adapter* usado es literalmente **`MX_DEVSSOManagementAdapter_JAuthV5`** — "DEV" en el nombre del adaptador, apuntando a un host cuyo propio subdominio dice `ocp-prod` ("producción"). |
| `api.gateway.telcel.wavebybemobi.com` | Gateway "B2F" (Wave/BeMobi) para `users`, `customers/{user}/modify`, `customers/{user}/change-password` |

### Fallback de desarrollo (ya documentado, confirmado también en código)

```
https://mi-telcel-lite-fb-dev-default-rtdb.firebaseio.com/version_11/simulatedApis/pinPuk/success.json
```

## Mapa completo de endpoints de producción (`serverConfig.apis.functionalities`)

Base: `https://mi-telcel.smapps.mx` (puerto 443). Ver tabla completa en
`04-endpoints.md`.

## SSO — configuración embebida con credenciales de prueba

El bloque `sso` de `generalConfs.json` (distinto del bloque `sso2`, que es
una plantilla con placeholders tipo `<client_id>`) trae **valores concretos**,
consistentes con un entorno de pruebas/QA del proveedor de identidad:

- `authorize` → `GET https://oid.telcel-id.com:9000/authorize`
  con `client_id` real, `redirect_uri=https://mitelcel.smapps.mx/sso/callback`,
  `scope=openid`, `state=state_test`, `nonce=nonce_test` (los valores
  `*_test` confirman que es config de pruebas).
- `token` → `POST https://oid.telcel-id.com:9000/token`, con
  `Authorization: Basic <client_id>:<client_secret>` — **se encontró un
  client_id y un valor con forma de client_secret en texto plano dentro del
  APK**. Ver `05-security-notes.md` (hallazgo de credenciales expuestas);
  aquí no se reproducen los valores.
- `sendOtp` → `POST https://oid.telcel-id.com:9001/provisioning/service/otp/create`.
- `verifyOtp` → `POST https://oid.telcel-id.com:9000/authorize` con
  `grant_type=otp_verify`.
- El bloque `sso2` (plantilla, sin valores reales) usa `mtl.smapps.mx:1333`
  como *callback* — indica que el mismo esquema de prueba también se montó
  alguna vez sobre ese host.

El bloque `mobileFirst2.token` trae igualmente un header `Authorization:
Basic <valor>` con forma de credencial Basic-Auth codificada en texto plano.
No se reproduce aquí; ver nota de seguridad.

## Resolución de endpoints: configuración remota + fallback local

`SpeedyRepository.i(ServerConfig)` construye el mapa `operación → URL` a
partir de un `ServerConfig` que normalmente llegaría de red (`get_configs`
→ `/conf/1.0.0/api/v2/configuration`), pero **el propio APK trae una copia
local completa de ese config** (`generalConfs.json`) para usar como
*fallback* sin depender de la red en el primer arranque — razón por la cual
pudimos extraer el mapa completo sin hacer ninguna petición real.

```kotlin
// Pseudocódigo reconstruido del bytecode:
fun i(serverConfig: ServerConfig) {
    val protocol = serverConfig.protocol         // "https"
    val domain = serverConfig.domain             // "mi-telcel.smapps.mx" (valor por defecto local)
    val port = serverConfig.port                 // "443"
    for (apiObject in serverConfig.apis.functionalities +
                       serverConfig.apis.statistics +
                       serverConfig.apis.frames +
                       serverConfig.apis.sso2 +
                       serverConfig.apis.mobileFirst2) {
        operationMap[apiObject.key] = "$protocol://$domain:$port${apiObject.value}"
    }
    // Fallbacks adicionales hardcodeados en el propio código (por si la clave no viene en ningún config):
    operationMap.putIfAbsent("validateUserInformation", ".../users/1.0.0/info/validate")
    operationMap.putIfAbsent("billingPaymentFrame", ".../IFrames/1.0/frames/v2/billing-payment/build")
    operationMap["getPinPuk"] = "https://mi-telcel-lite-fb-dev-default-rtdb.firebaseio.com/.../pinPuk/success.json"
}
```

Nota: las dos rutas de *fallback* del propio código (`/users/1.0.0/**info**/validate`
y `/IFrames/1.0/**frames**/v2/...`, sin el `/v2/` que sí tiene la ruta real
`/users/1.0.0/v2/info/validate` en `generalConfs.json`) son ligeramente
distintas de la ruta "real" que trae el JSON embebido — es decir, hay **dos
fuentes de verdad desincronizadas** dentro del mismo APK para la misma
operación. Esto no es explotable por sí mismo, pero es un indicio de deuda de
configuración.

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

## Autenticación (SSO) — flujo reconstruido (código + config embebida)

1. **`authorizeLogin(usuario, password)`** — antepone `"52"` (lada de México)
   al usuario (`"52" + usuario`) y arma `{"USERNAME": ..., "PASSWORD": ...}`,
   enviado a `GET https://oid.telcel-id.com:9000/authorize` (según config de
   prueba embebida) con `client_id`, `scope=openid`, `redirect_uri` al
   callback de la app.
2. El IdP redirige con `code=` (o `error=`/`error_description=`), extraído
   por `SsoRemoteDataSource.f(...)`.
3. **Intercambio de código por token**: `POST https://oid.telcel-id.com:9000/token`
   con `grant_type=authorization_code`, autenticado con `Authorization: Basic
   <client_id>:<client_secret>` (credenciales encontradas en claro en el
   APK, ver `05-security-notes.md`).
4. La respuesta se valida (`g(str)`) y se deserializa como
   `TokenApiResponse{accessToken, refreshToken, expiresIn}`.
5. El refresco usa el mismo patrón vía `grant_type=refresh_token` (bloque
   `sso2.refreshToken` de la config, con `client_credential` también como
   placeholder en la plantilla pero resuelto con un valor real en runtime).
6. El flujo de OTP (`sso.sendOtp`/`sso.verifyOtp` o `sso2.otpCreate`/
   `otpValidate`) sigue un patrón paralelo: crea un OTP contra
   `oid.telcel-id.com:9001/provisioning/service/otp/create` y lo valida
   reenviando `grant_type=otp_verify` al mismo endpoint `/authorize`.

Excepciones tipadas que modelan los estados de sesión:
`AccessTokenExpiredException`, `SessionExpiredException`,
`SsoMsisdnMismatchException`, `SsoSessionNotFoundException`, `OtpException`,
`PasswordChangedException`, `MissingHeadersException`,
`AccountNotRegisteredException`.
