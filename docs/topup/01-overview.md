# Visión general

| Campo | Valor |
|---|---|
| Nombre comercial analizado | TopUp |
| Paquete (manifest) | `com.topup.ui` |
| Paquete real del código | `com.keepcalling.*` |
| Versión | 3.2.16 (versionCode 246) |
| Empresa | KeepCalling (telecomunicaciones: recargas internacionales, VoIP, eSIM) |
| Formato original | `.apks` (App Bundle): `base.apk` + splits `arm64_v8a`, `en`, `es`, `xxhdpi` |
| Código fuente | ~1200 archivos Kotlin/Java propios (+ librerías), ofuscado con R8 |
| Protección | Pairip (igual que en el análisis de Petco) |

## App multi-marca (white-label)
El proyecto se llama internamente **`DialerTopUpProject`** (módulo de datos: `data-module`). Un mismo binario/código sirve para varias marcas de la misma empresa, seleccionadas por "flavor" de compilación:

| Flavor (`X-App-Flavor`) | Marca |
|---|---|
| `callindia` | CallIndia |
| `globotel123` | Globotel |
| `hablacuba` | HablaCuba |
| `hablamexico` | HablaMexico |
| `keepcalling` | KeepCalling |
| `mobilerecharge` | MobileRecharge |
| `mobilesim` | MobileSim |
| `phoneclub` | PhoneClub |
| `pingo` | Pingo |
| `tello` | Tello |
| `topup` | TopUp |

Cada marca tiene su propio `client_id` de Google Sign-In (`google_client_id_CI`, `_GT`, `_HC`, `_HM`, `_KC`, `_MR`, `_MS`, `_PC`, `_TE`, `_TP` en `strings.xml`), pero comparten el mismo backend, la misma API y el mismo secreto de Basic Auth (ver [05-headers-auth.md](05-headers-auth.md)).

## Qué hace la app
- **Recarga de saldo móvil** internacional (Mobile Recharge) a otros países.
- **Llamadas VoIP** con un dialer propio (historial de llamadas, Caller ID).
- **eSIM / Travel SIM**: activación, gestión de dispositivos, recarga de datos.
- **Tarjetas de regalo** (Gift Cards).
- Promociones, tarifas por destino, destinos populares.
- Cuenta propia + **Google y Apple Sign-In**, biometría, **Google Play Billing** (compras in-app), notificaciones push, acceso a contactos del teléfono.
