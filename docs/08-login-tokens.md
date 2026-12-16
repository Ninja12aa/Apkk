# Flujo de login y tokens

Basado en `Services/a.java` (interfaz Retrofit), `Services/e.java` (orquestador), la clase `t` (persistencia) y el paquete `auth/` (AppAuth). Solo análisis estático: no se hizo ninguna petición real.

## Dos mecanismos en paralelo

### 1. OAuth2 Resource Owner Password Credentials (SAP Commerce / Hybris)

Es el que dispara la pantalla "Soy miembro" (`LogIn/SoyMiembro`).

**Token de invitado** (`grant_type=client_credentials`), para navegar sin cuenta:
```
POST https://{api-hybris}/authorizationserver/oauth/token
Authorization: Basic base64(consumer_key_*_guest : consumer_secret_*_guest)
grant_type=client_credentials
```

**Token de usuario** (`grant_type=password`), al loguearse con usuario/contraseña:
```
POST https://www.petco.com.mx/authorizationserver/oauth/token   (prod)
POST https://ecqa.petco.com.mx/authorizationserver/oauth/token  (QA)
Authorization: Basic base64(consumer_key_* : consumer_secret_*)
grant_type=password&username={email}&password={password}
```
(`Services/a.java` método `w1`, invocado desde `Services/e.java:305`).

**Refresco**: `grant_type=refresh_token&refresh_token={...}` (`Services/a.java` método `b3`).

El token resultante se usa luego como cabecera `Authorization: Bearer {access_token}` en el resto de endpoints (`users/{userId}/...`, carrito, pedidos, etc.).

### 2. AppAuth + PKCE (`com/wallia/petco/auth`)

- `RedirectUriReceiverActivity`: recibe el redirect de un navegador externo y lo reenvía a `net.openid.appauth.AuthorizationManagementActivity`.
- `PkceTokenExchangeActivity`: intercambia el `authorization_code` por un token usando PKCE (code verifier/challenge), vía la librería **AppAuth** de Google.

Es el flujo OAuth2 recomendado actualmente (login en navegador, la app nunca ve la contraseña). No se determinó con certeza en qué pantalla se activa; convive con el flujo 1, posiblemente en migración o para un proveedor de identidad específico.

## Persistencia de los tokens

En `t` (clase de preferencias), sin cifrar, en `SharedPreferences` normales:

| Clave | Contenido |
|---|---|
| `pref_access_token` | Access token del usuario logueado |
| `pref_access_token_without_credentials` | Access token de invitado |
| `pref_refresh_token` | Refresh token |
| `petco_pref_file` → objeto `ResponseGetToken` | Respuesta completa serializada (access_token, refresh_token, expires_in) |
| `preferenceName` → `expire_time` | Timestamp de expiración calculado |

**Observación de seguridad**: no se usa `EncryptedSharedPreferences` ni Android Keystore. En un dispositivo rooteado (o con acceso ADB a una build debuggable), el token se puede leer directamente del XML de preferencias de la app, sin necesidad de descifrarlo.

## Credenciales de cliente OAuth hardcodeadas

`res/values/strings.xml` define un client id + client secret por entorno (producción, desarrollo, QA, "thor") para el cliente "normal" y el "guest" — recursos `consumer_key_*` / `consumer_secret_*`. Son credenciales de la *aplicación* (identifican "esta app Android" ante el servidor OAuth), no de un usuario. No se reproducen aquí sus valores por ser secretos activos; están en texto plano en el APK de producción y cualquiera puede extraerlos decompilándolo, como se hizo en este análisis.

Es una práctica de riesgo (secreto compartido embebido en un binario público) que conviene que el equipo de Petco revise y, si corresponde, rote — sobre todo si ese client secret tiene algún privilegio adicional en el servidor más allá de identificar al cliente "app Android".

## Resumen del riesgo
- Contraseña del usuario viaja en un POST directo app→servidor (flujo *password grant*), en vez de un flujo de navegador — práctica obsoleta pero no rota si va sobre TLS.
- Tokens guardados sin cifrar en el dispositivo.
- Client secrets de OAuth embebidos en el binario de producción (valores no publicados en este documento).
- Pendiente de verificar: si hay *certificate pinning* que mitigue intercepción en redes hostiles (no se encontró evidencia de él en el código revisado).
