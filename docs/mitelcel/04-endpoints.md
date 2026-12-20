# 04 — Endpoints / claves de operación

Como se explica en `03-backends.md`, el path real de la mayoría de estas
operaciones se resuelve contra una configuración remota: lo que sigue es el
catálogo de **claves de operación y rutas confirmadas en el código**
(literal, vía `grep` sobre el código decompilado), agrupadas por módulo. Las
tres filas con ruta completa están marcadas como tales; el resto son solo la
clave con la que la app pide la URL al mapa de configuración.

## Rutas completas confirmadas (literales en el APK)

| Clave de operación | Ruta / URL completa | Archivo |
|---|---|---|
| `validateUserInformation` (fallback) | `{protocol}://{domain}/users/1.0.0/info/validate` | `SpeedyRepository.java` |
| `billingPaymentFrame` (fallback) | `{protocol}://{domain}/IFrames/1.0/frames/v2/billing-payment/build` | `SpeedyRepository.java` |
| `getPinPuk` | `https://mi-telcel-lite-fb-dev-default-rtdb.firebaseio.com/version_11/simulatedApis/pinPuk/success.json` | `SpeedyRepository.java` |
| (tracking, no es llamada real) | `https://mi-telcel.smapps.mx/security2/1.0.0/v3/token` | `LoginCdrTracker.java` |

## SSO / Autenticación (`data/remote/services/sso`)

| Operación | Request model | Notas |
|---|---|---|
| Authorize (login) | `AuthorizeRequest` | `{"USERNAME": "52"+usuario, "PASSWORD": password}` |
| Token exchange | `TokenRequest` | Intercambia `code` por `access_token`/`refresh_token` |
| Refresh token | `RefreshTokenRequest` | — |
| `getAuthorize`, `getToken`, `getRefreshToken`, `getLogin`, `autoLogin`, `executePendingSessionRefresh` | — | Nombres de método/caso de uso confirmados vía grep |

## Acceso/estado de cuenta

| Clave / método | Módulo |
|---|---|
| `validateUserInformation` | `data/remote/services/userInfo` |
| `getUserInfo`, `UserInfo` | `data/remote/services/userInfo`, `getProfile` |
| `accessToken`, `accesToken`, `getAccesToken`, `getIdToken` | `data/remote/services/accessToken` |
| `getStatus` | `data/remote/services/getStatus` |
| `getPersonalInfo` | `feature/personalInfo` |
| `createAccount`, `getCreateAccount` | `mobileFirst/register` (alta vía IBM MobileFirst) |

## OTP

| Operación | Request/Response | Notas |
|---|---|---|
| `getSendOtp` / `OtpCreate` | `OtpCreateBody{"MiTelcelApp", params:[Version=Standar, DEVICE=Android\|IOS\|HMS, isTablet=FALSE]}` | `data/remote/services/otp` |
| `getResendOtp` | — | — |
| `getOtpValidate` / `OtpValidate` | — | — |

## Saldo, consumo, paquetes

| Clave | Módulo |
|---|---|
| `accountBalance` | `feature/statementDownload` |
| `consumption` | `appModules/definedModules/consumption` (body: `user`, `profile`, `region`) |
| `getConsumptionDetailsAccount` | `appModules/definedModules/consumptionDetails` |
| `getPackageOffering`, `PackageOffering` | `feature/packages` — body `PackageOfferingRequest{user, profile, region, name, account, email, suspension, packageOffer, gifting, mode}` |
| `cancelRecurringPackage` | `feature/activePackages` — body `CancelRecurringApiRequest{packageId, packageName}` |
| `getServiceStatusInfo`, `serviceStatus` | `feature/technicalServiceStatus` |
| `getChargingScheme`, `chargingScheme` | `feature/paymentScheme` — body `ChangeSchemeApiRequest{region, id, phone}` |
| `getDatosMiPlan`, `datosMiPlan`, `getNombrePlan`, `getFechaInicioPlan`, `getTitleMyPlan` | `appModules/definedModules/balance` (MiPlan) |
| `fetchMyCurrentPlan`, `getScreenConfigsOfMyCurrentPlan` | `v2/data/network/miCurrentPlan` |

## Pagos / recarga / facturación

| Clave | Módulo |
|---|---|
| `balanceRechargeFrame`, `getBalanceRechargeFrame`, `BalanceRecharge` | `feature/balanceRechargeFrame` — construye un IFrame de pago |
| `billingPaymentFrame`, `getBillingPaymentFrame` | `feature/buildIFrame`, `appModules/.../balance` — body `BillingPaymentRequest{callbackUri, darkModeEnabled, information, line, payment, user, operationType}` |
| `getTransactionsFrame` | — |
| `cardOnlineStore`, `cardInfo` | `feature/savedCardsFrame`, `appModules/.../store` |
| `downloadTelcelBillDocument`, `fetchTelcelBilling`, `getPaymentComplements` | `feature/telcelBilling` |
| `fetchUpdateTaxData` | `feature/telcelBilling` (datos fiscales) |
| `fetchTelmexUrl` | `v2/data/network/telmexBillPayment` — body `TelmexBillingApiRequest{appRequestTime, action, arguments}` (pago de factura Telmex, empresa hermana de Telcel) |
| `fetchDownloadStatement`, `downloadStatement` | `feature/statementDownload` |
| `downloadReceipt` | `feature/receiptDownload` |

## Cuenta / cumplimiento

| Clave | Módulo |
|---|---|
| `deleteAccount` | `feature/deleteAccount` — body `DeleteAccountApiRequest{appRequestTime, arguments, requestType}` |
| `cdrTrack` | Tracking de la propia acción de borrado (`registryAction`) |
| `updateElectronicBillEmail`, `fetchElectronicBillStatus` | `feature/paperless` |
| `modifyUser`, `ModifyUserUseCase` | `mobileFirst/modify` |

## Servicios de línea / activos

| Clave | Módulo |
|---|---|
| `getActiveServices`, `getAdditionalServices` | `feature/activeServices` |
| `deactivateAdditionalService`, `deactivateTelcelService` | `feature/activeServices` |
| `getLineServices`, `activateService`, `getServicesOffer` | `v2/data/network/servicesOffer` |
| `consultFolio` | `feature/technicalServiceStatus` (consulta de folio de soporte) |
| `fetchHistoricalPackages` | `feature/packageHistory` |

## Notificaciones / bot

| Clave | Módulo |
|---|---|
| `sendNotification` | `data/remote/services/notificationAuth` |
| `deleteNotification` | `feature/notifications` |
| `fetchTelcelBotInfo`, `fetchAnonymousTelcelBotInfo` | `feature/telcelBot` — body `TelcelBotApiRequest{session, user, name, email, region, profile}` |

## Otros

| Clave | Módulo |
|---|---|
| `lookup`, `modify` (contraseña) | `v2/data/network/updatePassword` |
| `fetchUpdateApp` | `feature/updateApp` (forzar actualización) |
| `fetchOnlineStore` | `appModules/.../store` |
| `registryAction` | Tracking CDR genérico de acciones del usuario |
| `getSuccessStatus` | — |

**Nota metodológica:** esta tabla se construyó cruzando (a) los nombres de
clase/paquete de cada *feature*, (b) los campos de los modelos `*Request`
(`ServiceParams`), y (c) las claves de operación `String` encontradas
literalmente en el bytecode decompilado cerca de las llamadas al repositorio
de red. No se reconstruyó el *árbol de llamada* completo para cada feature (a
diferencia del login y el fallback de PIN/PUK, donde sí se rastreó la ruta
real) — algunas claves listadas arriba son nombres de método/caso de uso que
muy probablemente corresponden 1:1 a una operación de red, pero esto no se
verificó en cada caso individual.
