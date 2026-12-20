# 01 — Overview

## Identidad

| Campo | Valor |
|---|---|
| Paquete | `com.speedymovil.wire` |
| Nombre visible | Mi Telcel |
| versionName | 15.5 |
| versionCode | 1602 |
| minSdk / targetSdk | 29 / 36 |
| compileSdk | 36 |
| Clase Application | `com.speedymovil.wire.MainApplication` |
| Actividad principal | `com.speedymovil.wire.MainActivity` (`singleTask`, `clearTaskOnLaunch`) |
| Deep link scheme | `mitelcel://` (vía `DmaDeeplinkActivity`) |
| `allowBackup` | `false` |
| `extractNativeLibs` | `false` |

El nombre interno del paquete (`com.speedymovil.wire` / "SpeedyMovil") es
distinto del nombre comercial ("Mi Telcel"): es habitual en apps de operadoras
mexicanas que la marca visible no coincida con el `applicationId` original del
desarrollador/integrador.

## Propósito

App de autoservicio completo para clientes Telcel: consulta de saldo/consumo,
gestión de paquetes y servicios activos, pago de factura/recarga, cambio de
esquema de pago (prepago/pospago), gestión de cuenta (datos personales, borrar
cuenta, factura electrónica/paperless), más un asistente conversacional
("TelcelBot") y, de forma integrada, un SDK completo de identificación y
bloqueo de llamadas.

## Capas de código propio

Build "compose" (sufijo de variant `composeApp_googleMobileServicesRelease`
visible en metadata de varias clases serializables) — es decir, la UI está
construida en Jetpack Compose y existe al menos una variante sin servicios de
Google (coherente con el mercado mexicano, donde se distribuyen builds con y
sin Google Mobile Services).

Tres capas identificables en `com.speedymovil.wire.*`:

1. **`feature/*`** (~30 módulos) — la capa de producto: `auth`, `onboarding`,
   `myAccount`, `packages`, `activePackages`, `activeServices`,
   `balanceRechargeFrame`, `paymentScheme`, `savedCardsFrame`,
   `telcelBilling`, `telcelBot`, `security`, `phoneNip`, `deleteAccount`,
   `paperless`, `receiptDownload`, `statementDownload`,
   `technicalServiceStatus`, `packageHistory`, `adminLine`, `lineServices`,
   `search`, `sideMenu`, `notifications`, `personalInfo`, `darkMode`,
   `experiences`, `b2f`, `pinkPunk`, `updateApp`.
2. **`data/remote/network`** y **`data/remote/services/*`** — la capa de
   acceso a red compartida: cliente HTTP (`HttpApiClient`, basado en Ktor, no
   Retrofit), manejo de sesión/SSO (`SpeedyRepository`, `ServerRepository`),
   y data sources de servicios transversales: `sso`, `accessToken`, `otp`,
   `userInfo`, `getProfile`, `registryAction` (tracking CDR),
   `notificationAuth`, `mobileFirst` (registro/alta de usuario vía IBM
   MobileFirst), `getStatus`.
3. **`v2/*`** — una segunda generación de arquitectura (Clean/MVP: `domain`,
   `data/repository`, `presenter`) que convive con la anterior para varias
   features (`login`, `servicesOffer`, `updatePassword`, `banner`,
   `telmexBillPayment`, `miCurrentPlan`) — indicio de una migración
   arquitectónica incremental, no completada al 100% en esta versión.

## SDKs/librerías de terceros con huella relevante

- **`org.mbte.dialmyapp`** ("DialMyApp") — identificación y bloqueo de
  llamadas: `CallScreeningService`, `CallRedirectionService`, overlay de
  perfil en llamada entrante/saliente, SMS Retriever, chat propio, WebView
  propio y deep links a `dialmyapp.com`.
- **`amazonia.iu.com.amlibrary`** / **`amazonia.iu.com.gpmanager`**
  ("Amazonia") — anuncios intersticiales/video in-app, incluida publicidad
  mostrada durante llamadas telefónicas.
- Firebase (Analytics, Cloud Messaging, Measurement/Crashlytics-adyacentes).
- Qualtrics — encuestas in-app (`QualtricsSurveyActivity`).

Ver [05-security-notes.md](05-security-notes.md) para el detalle de
implicaciones de privacidad de estos dos SDKs de llamadas/ads y de los
permisos que requieren.
