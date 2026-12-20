# 05 — Autenticación y cabeceras

Esta app combina **tres mecanismos de autenticación distintos**, uno por capa:

## 1. OAuth2 (SDK `transfer.sdk`, genérico)

`oAuthApi` / `SignInApi.getOAuthToken` → `POST oauth/token`, `@FormUrlEncoded`.

Se observaron **dos variantes** de parámetros en el código (probablemente usadas en
distintos puntos del ciclo de vida de la sesión):

```
# Variante "authorization_code" (login inicial)
client_id=...
client_secret=...
grant_type=authorization_code   (o similar)
code=...
redirect_uri=...

# Variante "refresh_token" (renovación)
Authorization: <header>
client_id=...
client_secret=...
grant_type=refresh_token
refresh_token=...
```

No se encontraron `client_id`/`client_secret` como literales en `strings.xml` ni en el
`AndroidManifest`. Es probable que se obtengan de la configuración remota descrita en
03-backends.md (el esquema `UrlConfigurationApi` incluye explícitamente campos `password`,
`secretKey`, `salt` por API) o de un punto de construcción no resuelto en este análisis
estático (quedó bajo clases `o.*` fuertemente ofuscadas — ver 02-architecture.md).

## 2. Registro/alta (`register/*`, SDK `transfer.sdk`)

Flujo de alta observado en `SignInApi`:

1. `register/getConsumerData` — `@FormUrlEncoded`, campos: `externalId`, `msisdn`,
   `latitude`, `longitude`, `appVersion`, `os`, `osVersion`, `osType`, `imei`, `hashApp`,
   `channelRouting`, `deviceId`, `appId`. `hashApp` es el valor fijo de
   `com.transfer.sdk.core.network.app_hash` del manifest.
2. `register/getTC` — obtiene términos y condiciones.
3. `register/newPin` — alta del NIP (PIN bancario) con `externalId`, `msisdn`, `pin`,
   `birthday`, etc.
4. `register/setDeviceInfo` — registra el dispositivo (`deviceId`, `imei`, `deviceInfo`).
5. `register/updateTC` — acepta T&C.
6. `customerIndexRest/VerifyAccountN2` — verificación de identidad con cabeceras
   `x-api-key`, `Authorization`, `cp-bi`, `cp-bv`, `cp-so` y body `CustomerIndexRequest`.
7. `saveTermsInbursa` — guarda el consentimiento específico de Inbursa, con cabecera
   `x-api-key` (muy probablemente el valor de `claro_id_api_key` del manifest).

## 3. Login al banco (`inbursa/login`, SDK `com.claropay.sdk.inbursa`)

`CreateTokenApi.getToken` → `POST inbursa/login`, con cabecera `Authorization` (valor no
resuelto — probablemente Basic con el `secretKey`/`password` del API manager) y body
`CreateTokenRequest { claroid, telefono }`.

Es decir: **el login al banco no usa usuario/password directo**, sino el `claroid` (la
identidad ya autenticada en ClaroID/el SDK genérico) más el número de teléfono. El PIN se
valida aparte con `app/validatePin` cuando la operación lo requiere (transferencias,
cambios sensibles).

`RefreshTokenApi` reutiliza el mismo endpoint `inbursa/login` para refrescar el token.

## Cabeceras personalizadas `cp-bi` / `cp-bv` / `cp-so`

Presentes en la mayoría de los endpoints de la capa 1 y en varios de la capa 2
(`ClarificationApi`, `SaveOtpApi`, `CardApi`, `CardManagementApi`,
`TransferPaymentApi`, `PaymentsApi`, `SignInApi`...). Por el patrón de nombre (consistente
con "cp" = Claro Pay) y su presencia junto a `Authorization`, son casi con certeza
metadatos de build/plataforma del cliente (build info / build version / sistema
operativo) — análogas a las cabeceras `X-App-Flavor`/`X-App-Build-Number` de TopUp o al
`App-Version` de Petco. No se encontró en el código estático decompilado la construcción
exacta de sus valores (quedó en clases `o.*` muy ofuscadas); se documenta el patrón, no
los valores.

## `x-api-key`

Usado en `customerIndexRest/VerifyAccountN2`, `saveTermsInbursa`, `GetOtpApi`,
`WithdrawalApi` y otros. Lo más probable, por nombre y contexto, es que su valor sea
`com.transfer.sdk.core.network.claro_id_api_key` o `validate_otp_api_key` (ambos
hardcodeados en el `AndroidManifest`, ver 03-backends.md y 07-security-notes.md) según el
endpoint. No se intentó una llamada real para confirmarlo.
