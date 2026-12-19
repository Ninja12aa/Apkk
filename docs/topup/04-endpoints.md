# Catálogo de métodos de `mobile_app_api.php`

Extraído de `com/keepcalling/core/datasources/remote/retrofit/InterfaceAPI.java`. Un solo endpoint físico (`{BASE_URL}/{path}/mobile_app_api.php`); el método real va en `?method=` (lecturas) o dentro del body JSON `RequestGeneral` (escrituras). Ver [02-architecture.md](02-architecture.md) para el porqué del diseño.

## Lecturas (`GET`, `?method=...`)

| method | Modelo de respuesta | Uso |
|---|---|---|
| `getDashboard` | `SettingsResponse` / `VoiceProductResponse` / `ScreenResponse` / `MobileRechargeProductResponse` / `MobileSimProductResponse` / `CurrencyResponse` | Pantalla principal; se reutiliza con distinto parseo según qué dato necesita cada pantalla |
| `getMobileRechargeDetails` | `OperatorsResponse` / `MrPopularDestinationsResponse` / `RechargeDetailsResponse` / `LocalAmountResponse` | Operadores, destinos, detalle y monto local de una recarga |
| `getGiftCardDetails` | `OperatorsResponse` / `MrPopularDestinationsResponse` | Tarjetas de regalo |
| `getTravelSimDetails` | `ESimProductsResult` / `SimTopUpDataResponse` / `DevicesResult` / `SimStatusResponse` | Datos de eSIM / Travel SIM |
| `doTravelSimActions` | `EditESIMResult` / `DeleteSimResult` | Acciones sobre la eSIM (editar, borrar) |
| `getOneAppPendingOrder` | `PendingOrder` | Orden pendiente |
| `getOneAppCountriesAndStates` | `List<CountryDataDto>` | Catálogo de países/estados |
| `getRateListForNumbers` | `List<RatesDto>` | Tarifas por número |
| `getVoiceCreditRates` | `VoiceCreditRatesResponse` | Tarifas de crédito de voz |
| `getTranslations` | `List<TranslationResult>` | Textos traducidos |
| `getMenu` | `List<MoreMenuDto>` | Menú "más opciones" |
| `getAppMessages` | `List<CustomMessageDto>` | Avisos/mensajes de la app |
| `getNotifications` | `List<NotificationItemModel>` | Notificaciones del usuario |
| `getCustomer` | `BillingInfoDto` | Datos de facturación |
| `getProvisioningWithPinDetails` | `ProvisioningWithPin` | Aprovisionamiento/PIN |
| `checkLastCallerIDVerification` | `CallerIdResult` | Estado de verificación de Caller ID |
| `validateCallerIDCode` | `CallerIdResult` | Valida el código de verificación |
| `setCallerID` | `CallerIdResult` | Fija el Caller ID |
| `removeCallerID` | `CallerIdResult` | Quita el Caller ID |

## Escrituras (`POST`, método dentro del body `RequestGeneral{method, params}`)

| method | Modelo de respuesta | Uso |
|---|---|---|
| `authenticate` | `AuthenticationInfo` | **Login** |
| `createAccount` | `AuthenticationInfo` | Registro de cuenta |
| `recoverPassword` | `ForgotPasswordDto` | Recuperar contraseña |
| `createGoogleOrder` | `CreateGoogleOrderResponse` | Crear orden de Google Play Billing (este va con el `method` en la URL, no en el body, ver abajo) |
| `saveNotificationToken` | `ResultNotificationToken` | Guardar token push |
| `refreshNotificationToken` | `ResultNotificationToken` | Refrescar token push |
| `logNotificationEvent` | `ResultNotificationToken` | Registrar evento de notificación |
| `handleNotificationSubscription` | `ResultNotificationToken` | (Des)suscripción a notificaciones |
| (genérico, sin nombre confirmado) | `Boolean` | Una llamada `POST` genérica adicional (`InterfaceAPI.k`), probablemente un "ping"/acción simple |

`createGoogleOrder` es la excepción: en vez de ir dentro del `RequestGeneral`, el nombre del método está codificado directamente en la URL (`?method=createGoogleOrder`) aunque la petición siga siendo `POST` con un body.

## Cabeceras comunes a toda llamada
Ver [05-headers-auth.md](05-headers-auth.md): `Authorization: Basic ...` (fija, de la app), `X-Session-Token` (del usuario), `X-App-Language`, `X-App-Flavor`, `X-App-Build-Number`, `User-Agent`.
