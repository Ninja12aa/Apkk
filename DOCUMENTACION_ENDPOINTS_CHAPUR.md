# Documentación de peticiones — App Chapur Android (v6.6.58)

> **Método de obtención:** extracción de cadenas (`strings`) de los 7 archivos
> `classes*.dex` del APK. No se logró decompilar a Java/Kotlin (jadx no pudo
> instalarse en este entorno por restricciones de red), así que esta guía
> distingue entre:
> - 🟢 **Confirmado**: la cadena existe literalmente en el binario.
> - 🟡 **Inferido**: deducido por convención de nombres / prácticas estándar
>   de Retrofit+OkHttp+JWT, pero no verificado contra el código fuente real.
>
> Antes de usar esto en pruebas reales, valida con un proxy intermedio
> (Burp/mitmproxy) capturando tráfico real de la app.

Paquete: `chapur.imasd.com.chapurandroid`

---

## 1. Convenciones generales de la API 🟢/🟡

### 1.1 Selección de host base (🟢 confirmado — múltiples entornos)
La app trae **hosts hardcodeados** para distintos ambientes; el build de
producción debería apuntar solo a uno de ellos vía `BuildConfig`/flavor:

| Ambiente | Host base |
|---|---|
| Producción (Wallet V3) | `https://chapur63.chapur.com/ServicioAPP.PCCRE_V3/` |
| Producción (EDTCA) | `https://chapur63.chapur.com/ServicioAPP.PCCRE_V3_EDTCA/` |
| Producción (PrimeBoot V2) | `https://chapur63.chapur.com/ServicePrimeBootV2/WS/Servicio/Rest/` |
| QA | `http://chapur63.chapur.com/WSRF.PCCRE_QA/` · `https://chapur63.chapur.com/WSRF.PCCRE_QA_V2/` |
| QA Wallet | `http://chapur63.chapur.com/WS_WALLET_QAPREPROD/WS/Servicio/Rest/` · `https://chapur63.chapur.com/WS_WALLET_QA_V2/WS/Servicio/Rest/` |
| DEV | `https://chapur63.chapur.com/WSRF.PCCRE_DEV_V2/` · `https://chapur63.chapur.com/WS_WALLET_DEV_V2/WS/Servicio/Rest/` |
| DEV interno (IP) | `http://10.2.91.46:8080/WS_WALLET_DEV/WS/Servicio/Rest/` · `http://10.3.8.87:8080/WSRF.PCCRE/` |
| Mock | `https://chapur-wallet.free.mockoapp.net` |

⚠️ **Hallazgo de seguridad**: los hosts DEV/QA (incluyendo IPs internas) viajan
en el APK de producción. Deben eliminarse del build release (usar
`buildConfigField` por *build type/flavor* y excluir URLs internas del APK
firmado).

### 1.2 Cabeceras HTTP (🟢 confirmadas en el binario)

Toda petición autenticada debe incluir, como mínimo:

```http
Authorization: Bearer <access_token>
Content-Type: application/json
Accept: application/json
User-Agent: <definido por OkHttp/el cliente>
```

Cabeceras adicionales **confirmadas** por string literal en el código,
usadas en distintos módulos (no necesariamente todas en la misma llamada):

| Cabecera | Uso probable |
|---|---|
| `X-Device-Id` / `deviceId` | identificador del dispositivo |
| `X-Secret-Key` | clave compartida cliente-servidor (🟡 probablemente HMAC o firma de petición) |
| `X-Transaction-Token` | token de una transacción de pago en curso (Multiva/Conekta) |
| `clientId` | id de cliente/app registrada en el backend |
| `apiKey` | llave de API del cliente móvil |
| `checksum` | verificación de integridad del payload (🟡 algoritmo no confirmado) |
| `appVersion` / `app_version` | versión de la app que origina la petición |
| `platform` / `os_version` | metadatos de plataforma |
| `refreshToken` / `RefreshToken` | token de refresco de sesión |

Cabeceras de terceros (Didit/DigID, KYC — 🟢 confirmadas, se envían solo
contra `verify(.staging).didit.me` / `digidmexico.com.mx`):

```
X-Didit-Device-Model
X-Didit-FP-Hash
X-Didit-FP-Legacy
X-Didit-FP-V2
X-Didit-PID
X-Didit-SSAID
X-Didit-Widevine
```

### 1.3 Envoltura de respuesta (🟢 confirmada por nombres de campo)

El backend propio (`App/Servicio/...`, `Wallet/App/...`, `Security/App/...`)
responde con un sobre JSON común, aproximadamente:

```json
{
  "statusCode": 200,
  "success": true,
  "message": "OK",
  "codigo": "0000",
  "mensaje": "Operación exitosa",
  "data": { }
}
```

🟡 Los nombres exactos varían por endpoint (`StatusCode`/`statusCode`,
`Mensaje`/`mensaje`/`message`), parece que distintos equipos/servicios no
unificaron el contrato — conviene normalizarlo en un único DTO de respuesta.

### 1.4 Cifrado (🟡 inferido — hay soporte AES en el binario)

El APK incluye transformaciones `AES/CBC/PKCS7Padding`, `AES/GCM/NoPadding`,
etc. Es probable que algunos payloads sensibles (PIN, CVV, datos de tarjeta)
se cifren en el cliente antes de enviarse, o se desencripten al llegar. **No
se pudo confirmar el flujo exacto sin decompilar**; si vas a reimplementar
estas llamadas, verifica con tráfico capturado si el body va en claro o
cifrado dentro de un campo (`data`, `payload`, etc.).

---

## 2. Módulo Login / Sesión

```
POST {host}/App/Servicio/Login
POST {host}/App/Servicio/Seguridad
POST {host}/App/Servicio/SeguridadToken
POST {host}/App/Servicio/jwt/refreshToken
```

**Flujo recomendado (🟡 estándar JWT + 🟢 nombres de campo confirmados):**

1. `POST .../App/Servicio/Login` con credenciales → devuelve `token`
   (access) y `refreshToken`.
2. Cada petición subsecuente: `Authorization: Bearer <token>`.
3. Si el backend responde `401`/token expirado, llamar:
   ```
   POST {host}/App/Servicio/jwt/refreshToken
   Body: { "refreshToken": "<refreshToken>" }
   ```
   y reintentar la petición original con el nuevo `token`.
4. `App/Servicio/SeguridadToken` parece ser una validación adicional de
   token/sesión (🟡 posiblemente para operaciones sensibles tipo
   step-up auth).

**Buenas prácticas:**
- No loguear el `token`/`refreshToken` ni mandarlos por querystring.
- Invalidar el `refreshToken` en logout (`App/Servicio/Seguridad` podría
  cubrir logout/cambio de contraseña — confirmar con pruebas).
- Expirar el access token en ventanas cortas (15–30 min) y usar el refresh
  solo contra HTTPS.

---

## 3. Módulo Usuario / Cuenta

```
GET  {host}/App/Servicio/Usuario
GET  {host}/Account/GetUserData/{user_id}
```

- `{user_id}` es *path param* 🟢 confirmado.
- Requiere `Authorization: Bearer`.
- 🟡 Recomendación: el backend debe validar que el `user_id` del path
  coincida con el usuario del token (evitar IDOR — un usuario autenticado
  no debería poder leer `GetUserData/{otro_id}`).

---

## 4. Módulo Wallet (tarjeta / monedero)

```
GET  {host}/Wallet/App/ListServices            (también visto como walllet/list-services)
GET  {host}/Wallet/App/GetBalanceF2
GET  {host}/Wallet/App/ProductsList/{user_id}/{categoryType}
GET  {host}/Wallet/App/ProductDetailF2/{client_id}/{productId}/{productType}/{cardTypeId}/{productIdChapur}
GET  {host}/Wallet/App/ProductSummary
GET  {host}/Wallet/App/ProductMovements
POST {host}/Wallet/App/TransferBalanceF2
POST {host}/Wallet/App/DynamicCode
POST {host}/Wallet/App/BlockCard
```

- Todos requieren sesión activa (`Bearer`).
- `ProductDetailF2` concatena 5 parámetros en la ruta — 🟡 frágil ante
  cambios de orden; si se rediseña, mover a querystring con nombres
  explícitos (`?clientId=&productId=&productType=&cardTypeId=&productIdChapur=`).
- `DynamicCode` probablemente genera un código dinámico (CVV dinámico o
  código de un solo uso para el monedero) — tratar la respuesta como de
  **vida corta** y no cachear.
- `BlockCard` debe ser idempotente y **nunca** un `GET` (es destructivo) —
  confirmar que esté como `POST`/`PUT` en el código real.

**Recomendación de implementación correcta de una llamada:**

```http
GET /Wallet/App/ProductsList/123456/1 HTTP/1.1
Host: chapur63.chapur.com
Authorization: Bearer eyJhbGciOi...
Accept: application/json
X-Device-Id: <uuid-del-dispositivo>
appVersion: 6.6.58
platform: android
```

---

## 5. Módulo Seguridad de tarjeta (PIN/CVV)

```
POST {host}/Security/App/AssignPin
POST {host}/Security/App/EditPin
GET  {host}/Security/App/GetPin/{cardNumber}/{phone_number}
GET  {host}/Security/App/Get-CVV/{cardNumber}
GET  {host}/Security/App/Get-CVV/{cardNumber}/{phone_number}
```

⚠️ **Crítico — manejo de datos de tarjeta:**
- `cardNumber` y `phone_number` **viajan en la URL** (path params) en las
  variantes `GET`. Esto es una mala práctica: las URLs se registran en logs
  de servidores, proxies, CDN y herramientas de monitoreo. Deben:
  - Migrarse a `POST` con el PAN/teléfono en el **body** (y body cifrado en
    tránsito con TLS 1.2+ como mínimo, ya que HTTP plano fue visto en hosts
    DEV/QA).
  - Nunca se debe exponer el **PAN completo**; usar PAN enmascarado o un
    token de tarjeta en vez del número real cuando sea posible.
  - El PIN **nunca** debe transmitirse ni almacenarse en claro ni loguearse;
    si hay cifrado AES disponible en el cliente (confirmado en el APK), debe
    aplicarse ANTES de armar el request, con una clave de sesión, no una
    estática embebida en el APK.
- Respuesta esperada: usar el mismo sobre (`statusCode`, `success`,
  `data`), sin incluir el PIN/CVV en el log de la petición ni respuesta en
  claro más tiempo del necesario para mostrarlo en pantalla.

---

## 6. Pagos — Conekta (tarjetas bancarias)

```
POST {host}/conekta/add-payment-card
POST {host}/conekta/default-card
POST {host}/conekta/generate-order
GET  {host}/conekta/ListarTarjetasPorUsuario/{conekta_id}
POST {host}/conekta/EliminarTarjeta/{id}/{conekta_id}
GET  {host}/conekta/AddCardResponse
```

Terceros: `https://api.conekta.io` (API oficial de Conekta), SDK web
`https://conektaapi.s3.amazonaws.com/v0.5.0/js/conekta.js`.

**Flujo correcto (estándar de tokenización de Conekta 🟡 + rutas propias 🟢):**
1. El **cliente** tokeniza la tarjeta directamente contra Conekta
   (`api.conekta.io`) usando la **llave pública** de Conekta — así el PAN
   nunca toca el backend de Chapur. Esto es justamente para qué sirve el
   SDK de Conekta.
2. El cliente recibe un `token`/`card_id` de Conekta y lo envía al backend
   propio:
   ```
   POST {host}/conekta/add-payment-card
   Body: { "conekta_id": "...", "token": "..." }
   ```
3. El backend de Chapur usa su **llave privada** de Conekta (server-side,
   nunca en el APK) para asociar la tarjeta al cliente y, luego, generar
   cargos:
   ```
   POST {host}/conekta/generate-order
   ```
4. **Verificar**: la llave pública de Conekta puede estar embebida en el
   APK (es diseño normal de Conekta), pero la llave **privada** no debe
   aparecer en ningún `.dex`/recurso — si apareciera, sería una fuga grave.

---

## 7. Pagos — Multiva

```
POST {host}/multiva/payment
POST {host}/multiva/paymentWithCard
GET  {host}/multiva/paymentProvider/{numiden}
GET  {host}/multiva/cardList/{numiden}
POST {host}/multiva/cardDefault/{numiden}
POST {host}/multiva/deleteCard/{numiden}/{id}
POST {host}/multiva/cancelDialogue/{numiden}
POST {host}/multiva/updatePaymentInProgress/{transaccionId}
```

- `numiden` (número de identificación del cliente) es *path param* en casi
  todas las rutas — 🟡 recomendación: el backend debe atar `numiden` al
  usuario autenticado (no debe poder consultarse/operarse el `numiden` de
  otra persona solo por conocerlo — comprobar control de autorización, no
  solo autenticación).
- `updatePaymentInProgress/{transaccionId}` sugiere un patrón de
  "transacción en progreso" (típico 3DS/redirección bancaria): el cliente
  debe sondear o recibir callback antes de confirmar éxito. Implementar
  con **idempotencia** (reintentos no deben duplicar el cargo) usando
  `transaccionId` como clave de idempotencia.

---

## 8. Trámite digital de crédito (alta de cliente + KYC + buró)

Prefijo común: `{host}/v1/tramite-digital/...`

### 8.1 Catálogos (sin datos sensibles, probablemente públicos tras login)
```
GET {host}/v1/tramite-digital/estados
GET {host}/v1/tramite-digital/parentescos
GET {host}/v1/tramite-digital/tiendas
GET {host}/v1/tramite-digital/actividades-laborales
```

### 8.2 Flujo de pre-solicitud
```
POST {host}/v1/tramite-digital/presolicitudes/inicia-presolicitud
GET  {host}/v1/tramite-digital/presolicitudes/{idPreRequest}
POST {host}/v1/tramite-digital/presolicitudes/{idPreRequest}/cancelar
POST {host}/v1/tramite-digital/presolicitudes/{idPreRequest}/datos-cliente
POST {host}/v1/tramite-digital/presolicitudes/{idPreRequest}/domicilio
POST {host}/v1/tramite-digital/presolicitudes/{id}/datos-laborales
POST {host}/v1/tramite-digital/presolicitudes/{idPreRequest}/consulta-kyc
GET  {host}/v1/tramite-digital/presolicitudes/{idPreRequest}/evaluaciones-kyc
GET  {host}/v1/tramite-digital/presolicitudes/{idPreRequest}/consultas-buro
GET  {host}/v1/tramite-digital/presolicitudes/{idPreRequest}/validaciones-elegibilidad
POST {host}/v1/tramite-digital/presolicitudes/{idPresolicitud}/documentos
```

**Orden lógico recomendado** (🟡 inferido del propio nombrado, es el flujo
estándar de un onboarding crediticio con KYC):

1. `inicia-presolicitud` → crea `idPreRequest`, úsalo en todo lo siguiente.
2. `datos-cliente`, `domicilio`, `datos-laborales` → completan el perfil
   (pueden ser pasos independientes, permitir guardar parcialmente).
3. `consulta-kyc` → dispara la verificación de identidad (ver sección 9,
   Didit/DigID).
4. `evaluaciones-kyc` → consulta el resultado del KYC (polling o callback).
5. `consultas-buro` → consulta en buró de crédito (dato sensible — exigir
   consentimiento explícito previo, requerido legalmente en México).
6. `validaciones-elegibilidad` → regla de negocio final de aprobación.
7. `documentos` → carga de archivos (identificación, comprobante de
   domicilio) — debe ir como `multipart/form-data`, nunca base64 dentro de
   JSON si los archivos son grandes.
8. `cancelar` → debe permitirse en cualquier punto antes de la decisión
   final; debe limpiar/anonimizar datos si el usuario cancela (por
   regulación de datos personales).

### 8.3 Solicitud formal (tras aprobar la pre-solicitud)
```
POST {host}/v1/tramite-digital/solicitudes/linea-credito
GET  {host}/v1/tramite-digital/solicitudes/{idPreRequest}
POST {host}/v1/tramite-digital/solicitudes/{idSolicitud}/decision
POST {host}/v1/tramite-digital/solicitudes/{idSolicitud}/firmas-contratos
```

- `decision` probablemente registra la decisión del motor de riesgo
  (aprobado/rechazado) — debe ser **solo del backend**, el cliente no
  debería poder "forzar" un valor de decisión (validar en servidor que esta
  ruta no acepte un campo `aprobado: true` enviado por el cliente sin
  pasar por el motor de riesgo real).
- `firmas-contratos` → firma electrónica de contratos; usar un proveedor de
  firma certificado y conservar evidencia (IP, hora, hash del documento
  firmado) por requerimientos regulatorios de crédito en México (CONDUSEF).

### 8.4 Crédito activo
```
GET  {host}/v1/tramite-digital/credito/{numiden}
GET  {host}/v1/tramite-digital/credito/{numiden}/domicilios
GET  {host}/v1/tramite-digital/credito/{numiden}/requiere-kyc
POST {host}/v1/tramite-digital/credito/sesion-kyc
POST {host}/v1/tramite-digital/credito/sesion-kyc/{sessionKyc}/datos-ocr
POST {host}/v1/tramite-digital/credito/evaluacion-kyc
GET  {host}/v1/tramite-digital/tarjetas/cvv
```

- `requiere-kyc` es un *gate* — el cliente debe consultarlo antes de pedir
  operaciones sensibles (p. ej. ver CVV) y redirigir a re-verificación KYC
  si el backend responde que sí se requiere.
- `tarjetas/cvv` repite el riesgo de la sección 5: debe ser `POST`,
  autenticado, de vida corta, nunca cacheado ni logueado.

---

## 9. Verificación de identidad — Didit / DigID (KYC)

Hosts:
```
https://verify.didit.me              (prod)
https://verify.staging.didit.me      (staging)
https://verification.didit.me
https://verification.staging.didit.me
https://digidmexico.com.mx/api/      (prod)
https://pruebas.digidmexico.com.mx/api/  (QA)
```

Cabeceras propias del SDK (🟢 confirmadas):
```
X-Didit-Device-Model, X-Didit-FP-Hash, X-Didit-FP-Legacy, X-Didit-FP-V2,
X-Didit-PID, X-Didit-SSAID, X-Didit-Widevine
```

**Uso correcto (🟡 según documentación pública de Didit/DigID SDK):**
- Este es un SDK de terceros embebido (`com/digid/sdk/...` visto en las
  clases). El flujo típico es: el backend propio crea una "sesión KYC"
  (`sesion-kyc` en la sección 8.4), el SDK nativo abre su propia UI y hace
  sus llamadas directamente a `verify.didit.me`/`digidmexico.com.mx` con
  las cabeceras de fingerprinting del dispositivo, y al terminar devuelve
  un resultado que el cliente reporta de vuelta al backend de Chapur
  (`consulta-kyc`/`evaluaciones-kyc`).
- **No reimplementar** estas llamadas manualmente contra Didit/DigID — usar
  siempre el SDK oficial, documentado en:
  - `https://didit.me/terms/identity-verification`
  - `https://didit.me/terms/verification-privacy-notice`
- Asegurarse de que el entorno (staging vs prod) coincida con el de los
  hosts propios (`chapur63.chapur.com/...DEV/QA` → usar `staging.didit.me`;
  producción → `verify.didit.me` sin "staging"). Mezclar ambientes puede
  invalidar la verificación o filtrar datos de prueba a producción.

---

## 10. Checklist de implementación correcta (resumen)

- [ ] Un solo host base por *build type* (eliminar URLs DEV/QA/IP internas
      del APK de producción).
- [ ] Todo endpoint autenticado exige `Authorization: Bearer <token>`.
- [ ] Refrescar sesión vía `jwt/refreshToken` ante `401`, con reintento
      único (evitar loops infinitos de refresh).
- [ ] Nunca mandar `cardNumber`, `phone_number`, PIN o CVV en la URL
      (querystring/path) — migrar los `GET` con PAN en la ruta a `POST`
      con body cifrado sobre TLS.
- [ ] El backend debe validar que `user_id`/`numiden`/`conekta_id` del
      path/ body pertenezcan al usuario del token (anti-IDOR).
- [ ] Nunca loguear tokens, PAN, PIN, CVV ni respuestas de buró de crédito.
- [ ] Usar siempre HTTPS — los hosts `http://` vistos (DEV/QA) no deben
      existir ni como *fallback* en producción.
- [ ] `decision` de crédito y `evaluaciones-kyc` deben resolverse
      **solo en el servidor**; el cliente nunca debe poder inyectar un
      resultado de aprobación/KYC.
- [ ] Idempotencia en pagos (`Multiva`/`Conekta`) usando `transaccionId`/
      `conekta_id` para evitar cargos duplicados ante reintentos de red.
- [ ] Llave privada de Conekta solo en el servidor; en el cliente únicamente
      la llave pública.
- [ ] Unificar el contrato de respuesta (`statusCode`/`success`/`message`)
      en un único formato para todos los microservicios.

---

## 11. Limitación de esta documentación

Esta guía se construyó **sin acceso al código fuente decompilado** (jadx no
se pudo ejecutar en este entorno). Los métodos HTTP (`GET`/`POST`) de cada
ruta son una inferencia razonable por convención de nombres
(`Get*`/`List*` → `GET`; `Add*`/`Delete*`/`Transfer*`/`Block*`/`Assign*` →
`POST`), **no una confirmación línea por línea del código**. Antes de
construir integraciones o pruebas de seguridad formales sobre estos
endpoints, se recomienda:
1. Capturar tráfico real con un proxy (mitmproxy/Burp + certificado de CA
   confiable en un dispositivo de prueba), o
2. Decompilar el APK con jadx/apktool en un entorno con acceso de red
   completo, para confirmar método HTTP, forma exacta del body y el
   algoritmo de cifrado/checksum usado.
