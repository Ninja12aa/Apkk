# Endpoints y estructura de petición/respuesta — Chapur Android 6.6.58

**Paquete:** `chapur.imasd.com.chapurandroid`
**Fuente:** `ApiEndPoints.java` + modelos `data/remote/models/request|response/*` + interfaces Retrofit (`IStatementOfAccountEndPoint`, `IStatementOfAccountAltEndPoint`), todo obtenido por decompilación estática (jadx).

Convención: cuando un campo no se pudo confirmar (clase no decompilada o no localizada), se marca `// no confirmado`.

---

## 1. Autenticación / Sesión

### `POST Auth/Login`
```json
// Request (LoginRequest)
{ "username": "...", "password": "...", "versionApp": "...", "typeApp": "..." }

// Response (UserResponse) — ~30 campos, los relevantes:
{
  "numero_tarjeta": "...", "fechavigencia": "...", "numiden": 0,
  "tiene_nip": true, "id_device": "...", "conekta_id": "...",
  "nombre": "...", "email": "...", "telefono": "...",
  "fecha_corte": "...", "cvetar": 0, "isCardBlocked": false,
  "formato_tarjeta": 0, "idtipotarjeta": 0, "sessionType": 0, ...
}
```

### `POST Auth/RefreshToken`
```json
// Request (RefreshTokenRequest)
{ "email": "...", "isRefreshToken": true }
```

### `POST Auth/RegisterDevice`
```json
// Request (SaveLoginDeviceRequest)
{ "deviceID": "<ANDROID_ID>", "isNew": true, "numiden": "..." }

// Response (SaveLoginDeviceResponse)
{ "success": true }
```

### `POST Auth/Register`
```json
// Request (RegisterRequest)
{
  "sTipo": "...", "codigo_tarjeta": "...", "cv": "...", "email": "...",
  "direccion_ip": "...", "es_tarjetahabiente": "...", "login": "...",
  "notificacion": "...", "pass": "...", "phone_number": "...",
  "privacidad": "...", "promo": "...", "emailpromo": "...",
  "norecordar": "...", "starjetatoken": "...", "idweb_peridod": "..."
}
```

### `POST Auth/SendTokenNonCardHolder`
Petición no decompilada por completo. // no confirmado

### `GET Account/GetUserData/{user_id}`
Sin body (parámetro de ruta `user_id`).

---

## 2. Usuario / Alta (onboarding sin tarjeta)

```
POST User/DoOcrINE
POST User/GenerateId
POST User/Prequalification
POST User/RegisterNonCardHolder
POST User/ValidateContactInfo
GET  User/GetCardNumber
```
Modelos de request específicos no localizados en esta pasada (`// no confirmado` — requieren búsqueda adicional).

---

## 3. Seguridad / NIP / CVV

### `GET Security/App/GetPin/{cardNumber}/{phone_number}`
```json
// Request (ViewNIPRequest) — viaja en la URL, no en body
{ "cardNumber": "...", "tel": "..." }

// Response (ViewNIPResponse) — no decompilado por completo // no confirmado
```

### `POST Security/App/AssignPin`
```json
// Request (RegisterNIPRequest)
{ "cardId": "...", "clientId": "...", "pin": "...", "pinConfirmed": "...", "tel": "..." }
```

### `PUT Security/App/EditPin`
```json
// Request (UpdateNIPRequest)
{ "card": "...", "clientId": "...", "pin": "<pin ACTUAL>", "newPin": "<pin nuevo>", "newPinConfirmed": "...", "tel": "..." }
```

### `GET Security/App/Get-CVV/{cardNumber}/{phone_number}`
### `GET Security/App/Get-CVV/{cardNumber}`
Mismo patrón GET en URL, sin modelo de request propio confirmado (parámetros de ruta directos).

### `POST v1/tramite-digital/tarjetas/cvv`
```json
// Request (ViewCardCvvRequest)
{ "claveTarjeta": "<numero_tarjeta>" }

// Response (CardCvvResponse)
{ "cvv": "123", "expiraEn": "MM/YY" }
```

---

## 4. Doble autenticación (2FA)

```
POST Seguridad/CDobleAutentificacionEmail
POST Seguridad/CDobleAutentificacionSms
POST Seguridad/CValidaDobleAutentificacionEmail
POST Seguridad/CValidaDobleAutentificacionSms
```
Modelos no localizados en esta pasada. // no confirmado

---

## 5. Tarjetas (Conekta / Multiva)

```
POST conekta/add-payment-card
GET  conekta/ListarTarjetasPorUsuario/{conekta_id}
DEL  conekta/EliminarTarjeta/{id}/{conekta_id}
POST conekta/default-card
GET  multiva/cardDefault/{numiden}
GET  multiva/cardList/{numiden}
DEL  multiva/deleteCard/{numiden}/{id}
```
Modelos de request/response específicos de Conekta no localizados en esta pasada (la librería Conekta Android maneja parte de esto vía SDK nativo). // no confirmado para los bodies exactos

---

## 6. Pagos (abono de saldo a tu tarjeta Chapur)

### `POST multiva/payment`
```json
// Request (PagosRequest)
{
  "fComision": "...", "fTotal": "...", "providerCustomerId": "...",
  "sCorreo": "...", "sMovimientos": [ { "fMonto": "...", "iConcepto": "...", "iTipoMovimiento": "...", "sConcepto": "..." } ],
  "sNTarjeta": "<numero de tarjeta EXTERNA que paga>",
  "sNombre": "...", "sOperacion": "...", "sOrigenPago": "...",
  "sSrcIdTarjeta": "...", "sTarjetaChapur": "<tarjeta Chapur que recibe>",
  "sTelefono": "...", "sTipo": "...", "sTipoDatos": "...",
  "sToken": "...", "sTokenConekta": "...", "serviceProvider": "...", "sIdUsuario": "..."
}

// Response (CreatePaymentMultivaResponse)
{ "status": 0, "message": "...", "transaccionId": "...", "pagoUrl": "..." }
```

### `POST multiva/paymentWithCard`
Mismo `PagosRequest` que arriba →
```json
// Response (CreatePaymentMultivaCardResponse)
{ "status": 0, "message": "...", "reference": "...", "amount": 0.0, "affiliateInfo": "..." }
```

### `POST conekta/generate-order`
Usa el mismo `PagosRequest` + `sTokenConekta` (token generado por el SDK de Conekta).

### Pago en OXXO (ligado a `getPagoOXXO`, ruta no directa en `ApiEndPoints` — vía `multiva/payment` con `sOrigenPago`/`femsaId` distinto)
```json
// Request (PagosOxxoRequest) — igual a PagosRequest + :
{ "femsaId": "..." }

// Response (OxxoPayResponse) — no decompilado por completo // no confirmado
```

### `PUT multiva/updatePaymentInProgress/{transaccionId}`
```json
// Request (PaymentProgressRequest)
{ "transaccionId": "..." }

// Response (PaymentProgressResponse) — no confirmado
```

### `GET multiva/paymentProvider/{numiden}`
Sin body, parámetro de ruta.

### `PUT multiva/cancelDialogue/{numiden}`
```json
// Request (CancelPaymentProviderRequest)
{ "numiden": "..." }
```

---

## 7. Wallet / Productos

### `GET Wallet/App/ProductsList/{user_id}/{categoryType}`
Sin body, parámetros de ruta. Respuesta: lista de productos (ver `ProductWalletDetailResult` abajo).

### `GET Wallet/App/ProductDetailF2/{client_id}/{productId}/{productType}/{cardTypeId}/{productIdChapur}`
```json
// Response (ProductWalletDetailResult) — 31 campos, los relevantes:
{
  "productID": 0, "productType": "...", "name": "...", "balance": 0.0,
  "image": "...", "vigency": "...", "vigencyText": "...",
  "startDate": "...", "dueDate": "...", "folio": "...", "barCode": "...",
  "qrCode": "...", "numFolios": 0,
  "showFolio": true, "showQR": true, "showBarCode": true,
  "showVigency": true, "showSummary": true, "showMovements": true, "showTransferButton": true,
  "termsOfSvcs": "...", "loyaltyCard": true, "loyaltyPoints": "...",
  "totalPurchases": "...", "loyaltyCurrency": "...", "loyaltyTag": "...",
  "loyaltyLevels": [ /* LoyaltyLevel[] */ ],
  "cvetar": 0, "agreementDescription": "...", "agreementFolio": "...", "agreementActiveOnlyDescription": "..."
}
```

### `GET Wallet/App/ProductSummary`
No se confirmó modelo propio de request/response en esta pasada. // no confirmado

### `GET Wallet/App/GetBalanceF2`
Sin body confirmado (requiere sesión); respuesta no decompilada por completo. // no confirmado

### `GET Wallet/App/ProductMovements`
No confirmado en esta pasada (distinto del legacy `WS/App/Servicio/Usuario`). // no confirmado

### `PUT Wallet/App/BlockCard`
```json
// Request (BlockCardRequest)
{ "locked": true, "cardNumber": "...", "numiden": "..." }
```

### `POST Wallet/App/DynamicCode`
No se localizó modelo de request propio. // no confirmado

### `POST Wallet/App/TransferBalanceF2`
```json
// Request (TransferBalanceRequest)
{
  "destinationProductId": 0, "destinationProductType": "...",
  "folio": ["..."], "numFolio": 0, "numiden": 0
}

// Response (TransferBalanceResponse)
{ "reason": "...", "message": "...", "result": { "folio": "..." } }
```

### `GET Wallet/App/ListServices`
```json
// Response (ServiceListResponse)
{
  "chapurServiceId": 0, "chapurServiceType": "...", "image": "...",
  "isActive": 0, "message": "...", "name": "...", "order": 0, "serviceLink": "..."
}
```

### `POST Folios/vincular-cliente`
No se localizó modelo de request propio. // no confirmado

---

## 8. Lealtad (loyalty)

```
GET  Loyalty/TermsAndConditions
POST Loyalty/SignUp
```
Modelos no localizados en esta pasada. // no confirmado

---

## 9. Notificaciones

```
POST Notifications/ChangeOS
POST Notifications/DeleteNotification
POST Notifications/DeleteAllNotifications
GET  Notifications/GetAllNotifications
GET  Notifications/HasNotification
POST Notifications/UpdateNotifReadStatus
```
Modelos no localizados en esta pasada. // no confirmado

---

## 10. Parámetros generales

```
GET GeneralParams/MultipleParams
GET GeneralParams/{parameter_key}
```
Sin body (GET); respuesta no decompilada. // no confirmado

---

## 11. Trámite digital (KYC / solicitud de crédito nuevo)

Módulo extenso (24 endpoints), orientado al proceso de apertura de una tarjeta de crédito nueva vía KYC digital (incluye SDKs de terceros Didit y DigiD México, ya documentados en el análisis de Play Integrity). Los modelos de request/response específicos de cada paso (domicilio, datos laborales, OCR de INE, buró de crédito, firma de contrato) no se decompilaron en detalle en esta pasada — quedan fuera del alcance porque no están directamente ligados a los hallazgos de CVV/NIP/device-id ya reportados. Si se requiere, se puede hacer una pasada dedicada a este módulo.

```
POST v1/tramite-digital/presolicitudes/inicia-presolicitud
GET  v1/tramite-digital/presolicitudes/{idPreRequest}
PUT  v1/tramite-digital/presolicitudes/{idPreRequest}/datos-cliente
POST v1/tramite-digital/presolicitudes/{idPreRequest}/domicilio
POST v1/tramite-digital/presolicitudes/{idPreRequest}/documentos
GET  v1/tramite-digital/presolicitudes/{idPreRequest}/consulta-kyc
POST v1/tramite-digital/presolicitudes/{idPreRequest}/evaluaciones-kyc
GET  v1/tramite-digital/presolicitudes/{idPreRequest}/consultas-buro
GET  v1/tramite-digital/presolicitudes/{idPreRequest}/validaciones-elegibilidad
POST v1/tramite-digital/presolicitudes/{idPreRequest}/cancelar
POST v1/tramite-digital/solicitudes/{idPreRequest}
PUT  v1/tramite-digital/solicitudes/{idSolicitud}/decision
POST v1/tramite-digital/solicitudes/{idSolicitud}/firmas-contratos
POST v1/tramite-digital/solicitudes/linea-credito
POST v1/tramite-digital/credito/sesion-kyc
GET  v1/tramite-digital/credito/sesion-kyc/{sessionKyc}/datos-ocr
PUT  v1/tramite-digital/credito/{numiden}
POST v1/tramite-digital/credito/{numiden}/domicilios
GET  v1/tramite-digital/credito/{numiden}/requiere-kyc
POST v1/tramite-digital/credito/evaluacion-kyc
GET  v1/tramite-digital/actividades-laborales
GET  v1/tramite-digital/parentescos
GET  v1/tramite-digital/estados
GET  v1/tramite-digital/tiendas
PUT  v1/tramite-digital/presolicitudes/{id}/datos-laborales
```

---

## 12. Estado de cuenta (legacy — todos vía `POST WS/App/Servicio/Usuario`)

Todas las operaciones de este bloque comparten el mismo endpoint físico; el tipo de operación se indica con el campo `sOperacion` dentro del envoltorio `RequestBase`:

```json
// Envoltorio común (RequestBase<T>)
{ "DetOperacion": [ /* T, el objeto específico de cada operación */ ] }
```

### GeneralInfo (número de tarjeta + fecha de expedición)
```json
// Request (InfoGeneralRequest)
{
  "dtFechaAlta": "...", "dtFechaCorte": "...", "dtFechaCorteAnt": "...", "dtFechaCorteProx": "...",
  "iNumIden": "...", "situacion": "...", "sOperacion": "...", "sTarjeta": "...",
  "sTipoDatos": "...", "sToken": "..."
}

// Response (GeneralInfoResponse)
{
  "Titulares": [ { "numTarjetaTit": "...", "fechaExpedicionTit": "...", "idFormatoTarjeta": "...", "tieneNip": true } ],
  "Estado": [ /* GeneralInfoEstadoResponse[] */ ],
  "Adicionales": [ /* GeneralInfoAdicionalResponse[] */ ]
}
```

### Movimientos (estado de cuenta)
```json
// Request (MovementsByPeriodRequest)
{ "dtFechaCorte": "...", "dtFechaCorteAnt": "...", "iNumIden": "...", "sMovimientos": "...", "sOperacion": "...", "sTipoDatos": "...", "sToken": "..." }

// Response (MovimientosResponse)
{ "Detalle": [ /* ... */ ], "Estado": [ /* ... */ ] }
```

### Fechas de movimiento
```json
// Request (DetOperacionFechasRequest)
{ "dtFechaCorte": "...", "sOperacion": "...", "sTipoDatos": "...", "sToken": "..." }
```

### Otras variantes del mismo endpoint (sin modelo propio confirmado en esta pasada):
```
getPDF            (MovimientosRequest)            // no confirmado
getSaldoPago      (DetOperacionMovSaldosRequest)  // no confirmado
getMovsDespues    (DetOperacionMovRequest)        // no confirmado
getDetallePlan    (DetOperacionDetallesPlanRequest) // no confirmado
getInfoPago       (DetOperacionMovInfoRequest)    // no confirmado
```

### `POST WS/App/Servicio/ConsultasMovil` (Promociones)
```json
// Request (PromotionsRequest)
{ "dSaldo": "...", "iNumID": 0, "iUsuarioAccess": 0, "sOperacion": "..." }
```

### `POST WS/App/Servicio/Datos_Dinamicos` (variable de pago dinámica)
```json
// Request (MVariableConfiguracionRequest)
{ "sOperacion": "...", "sTipoDatos": "...", "sVariableConfiguracion": "..." }
```

### `GET OperacionesCuenta/obtener-infoGral-adicionales`
Misma estructura que `GeneralInfo`, usada cuando `sessionType == 2` (tarjetas adicionales).

---

## Resumen de alcance

- **Confirmados con payload exacto (modelo Java/Kotlin leído directamente):** Login, RefreshToken, RegisterDevice, Register, NIP (view/register/update), CVV (tramite-digital), Payments (multiva/conekta/oxxo/progress/cancel), BlockCard, TransferBalanceF2, ListServices, ProductDetailF2, GeneralInfo, MovementsByPeriod, DetOperacionFechas, Promotions, VariableConfiguracion.
- **Marcados `// no confirmado`:** User/* (onboarding), 2FA, Conekta card management, Loyalty, Notifications, GeneralParams, la mayoría de Trámite Digital (KYC), GetBalanceF2, ProductSummary, ProductMovements, DynamicCode, vincular-cliente. Estos existen como endpoints (confirmados en `ApiEndPoints.java`) pero su modelo de petición/respuesta no se localizó o no se decompiló correctamente en esta pasada — se puede profundizar en cualquiera de ellos a petición.

---

## Alcance y limitaciones

Documentación obtenida exclusivamente por análisis estático del APK decompilado (jadx). No se interceptó tráfico real ni se probaron peticiones contra el backend de producción — los valores de ejemplo (`"..."`, `0`, `true`) son placeholders de tipo, no datos reales observados.
