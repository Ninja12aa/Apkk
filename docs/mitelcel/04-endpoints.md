# 04 — Endpoints

Fuente principal de esta versión: `assets/.../files/generalConfs.json`,
empaquetado dentro del propio APK como configuración de *fallback* local —
contiene el mapa real `operación → ruta`, así que casi todas las rutas de
abajo son **literales confirmadas**, no solo nombres de operación inferidos.

Host base para la tabla de "Catálogo principal":
**`https://mi-telcel.smapps.mx`** (puerto 443).

## Catálogo principal (`serverConfig.apis.functionalities`, 45 operaciones)

| Operación | Ruta |
|---|---|
| `get_configs` | `/conf/1.0.0/api/v2/configuration` |
| `validateUserInformation` | `/users/1.0.0/v2/info/validate` |
| `saldo` | `/factura/1.0.0/saldo` |
| `balance` | `/users/1.0.0/balance` |
| `myPlan` | `/users/plan/2.0/details` |
| `miPlan` | `/users/1.0.0/miPlan` |
| `store` | `/services/1.0.0/store` |
| `validateAppUpdate` | `/app/1.0.0/v2/update/validate` |
| `consumption` | `/users/1.0.0/consumption` |
| `consumptionDetails` | `/users/1.0.0/consumption/details` |
| `serviceStatus` | `/services/1.0.0/status` (también existe una v2: `/services/1.0.0/v2/status`, misma clave repetida dos veces en el JSON) |
| `paperless` | `/billing/1.0.0/paperless` |
| `telcel_bot` | `/chatbot/1.0.0/session/createChatbotSession` |
| `token` | `/security/1.0.0/v2/token` |
| `tokenAK` | `/security/1.0.0/v1/tokenAK` |
| `updatePersonalInf` | `/users/1.0.0/updateMail` |
| `getPinPuk` | `/users/1.0.0/getPinPuk` (ruta real de producción; el *fallback* en código usa en cambio la URL de Firebase dev — ver 03/05) |
| `sendDeleteEmail` | `/users/1.0.0/sendDeleteEmail` |
| `getTelmexURL` | `/services/1.0.0/v1/getTelmexURL` |
| `packageOffering` | `/packages/1.0.0/v2/offering` |
| `packages` | `/packages/1.0.0/v1/list` |
| `activePackages` | `/packages/1.0.0/v1/active/list` |
| `historicalPackages` | `/packages/1.0.0/v3/historical/list` |
| `cancelRecurringPackage` | `/packages/1.0.0/v3/recurrence/cancel` |
| `billingPaymentFrame` | `/IFrames/1.0.0/frames/v2/billing-payment/build` |
| `transactionsFrame` | `/IFrames/1.0.0/frames/transactions/build` |
| `savedCardsFrame` | `/IFrames/1.0.0/v1/saved-cards/build` |
| `balanceRechargeFrame` | `/IFrames/1.0.0/v1/balance-recharge/build` |
| `electronicBillEmail` | `/services/1.0.0/v3/electronicBillEmail` |
| `accountBalance` | `/services/1.0.0/v1/accountBalance` |
| `telcelBilling` | `/services/1.0.0/v1/telcelBilling` |
| `paymentComplements` | `/services/1.0.0/v1/paymentComplements` |
| `changeScheme` | `/services/1.0.0/v3/changeScheme` |
| `getProfile` | `/services/1.0.0/v1/getProfile` |
| `deleteAccount` | `/users/1.0.0/v3/deleteAccount` |
| `downloadPdf` | `/services/1.0.0/v2/downloadReceipts` |
| `managementServices` | `/services/1.0.0/v3/managementServices` |
| `servicesOffer` | `/services/1.0.0/v4/servicesOffer` |
| `updateTaxData` | `/services/1.0.0/v1/updateTaxData` |
| `getTransactionReceipts` | `/services/1.0.0/v1/getTransactionReceipts` |
| `userNotification` | `/users/1.0.0/v1/notification` |
| `usergetStatusUser` | `/users/1.0.0/v1/getStatusUser` |
| `registryAction` | `/stats/1.0.0/v2/action` |
| `subscriptionsGuest` | `/guests/1.0.0/subscriptions` |

## Estadísticas (`serverConfig.apis.statistics`)

| Operación | Ruta |
|---|---|
| `registry_views` | `/registryViews` |
| `registryAction` | `/stats/1.0.0/v2/action` |

## Servicios externos directos (`serverConfig.apis.externalServices`) — gateway B2F

Host: `https://api.gateway.telcel.wavebybemobi.com` (plantilla `{{user}}` =
MSISDN/identificador de usuario; nótese que viaja en el **path**, candidato
clásico de IDOR si el backend no valida que `{{user}}` coincide con el dueño
del token — no confirmado, requiere prueba autorizada):

| Operación | Ruta |
|---|---|
| `B2F-profile` | `GET /api/v1/users/{{user}}/profile` |
| `B2F-line` | `GET /api/v1/users/{{user}}/line` |

El bloque `crud-B2F` (plantillas de request, mismo host) agrega:

| Operación | Método + ruta |
|---|---|
| `users` | `POST /api/v1/users` |
| `modify` | `PATCH /api/v1/customers/{{user}}/modify` |
| `change-password` | `PATCH /api/v1/customers/{{user}}/change-password` |

## SSO / Identidad (hosts distintos al backend principal)

Ver detalle completo y credenciales en `03-backends.md` y
`05-security-notes.md`. Resumen de rutas:

| Operación | Método + URL |
|---|---|
| `authorize` | `GET https://oid.telcel-id.com:9000/authorize` |
| `token` | `POST https://oid.telcel-id.com:9000/token` |
| `sendOtp` / `otpCreate` | `POST https://oid.telcel-id.com:9001/provisioning/service/otp/create` |
| `verifyOtp` | `POST https://oid.telcel-id.com:9000/authorize` (`grant_type=otp_verify`) |
| `revoke` | `GET <Endpoint_sso>?token=...&token_type=revoke` (host no confirmado para este caso, viene en la plantilla `sso2`) |

## MobileFirst (alta/gestión de cuenta SSO vía IBM MFP)

Host: `https://telcel.apps.ocp-prod.clarodigital.net`
Adapter: `MX_DEVSSOManagementAdapter_JAuthV5` (ver nota sobre el nombre
"DEV" en `05-security-notes.md`).

| Operación | Método + ruta |
|---|---|
| `add` | `POST /mfp/api/adapters/MX_DEVSSOManagementAdapter_JAuthV5/resourceCrudSSO/Add` |
| `lookup` | `/mfp/api/adapters/MX_DEVSSOManagementAdapter_JAuthV5/resourceCrudSSO/Lookup` |
| `modify` | `/mfp/api/adapters/MX_DEVSSOManagementAdapter_JAuthV5/resourceCrudSSO/Modify` |
| `token` | `/mfp/api/adapters/TelcelLite_Oauth_AdapterV5/resource/Token` |

## Contenido estático (CDN)

Host: `https://mtcontenido.smapps.mx` — iconos de secciones/tarjetas de
acceso (`/mtlite/accessCards/...`, `/mtlite/sections/icons/...`), banners
(`/mtlite/servicios/banner/...`) y páginas de términos y condiciones
(`/mtlite/tyc/...`). No son endpoints de API, se listan por completitud ya
que están en el mismo archivo de configuración.

## Lo que ya no aplica de la versión anterior de este documento

En la primera pasada documenté varias *claves de operación sueltas* inferidas
solo de nombres de clase/método (`getDatosMiPlan`, `getNombrePlan`,
`getFechaInicioPlan`, etc., dentro del módulo `balance`/MiPlan). Esas siguen
siendo nombres de **casos de uso internos** de la UI, no necesariamente
operaciones de red 1:1 — la operación de red real que probablemente usan
todas ellas es `myPlan`/`miPlan` (arriba), con el desglose de campos
ocurriendo en el cliente sobre una sola respuesta. Se deja de listar esa
tabla extendida para no duplicar información ya resuelta por las rutas reales
de arriba.
