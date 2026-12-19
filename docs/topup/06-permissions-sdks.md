# Permisos y SDK

## Permisos (AndroidManifest)
`INTERNET`, `ACCESS_NETWORK_STATE`, `AD_ID` y `ACCESS_ADSERVICES_AD_ID` (publicidad/atribución), `POST_NOTIFICATIONS`, `READ_CONTACTS` / `WRITE_CONTACTS` (para el dialer y Caller ID), `WAKE_LOCK`, `USE_BIOMETRIC` / `USE_FINGERPRINT`, `com.android.vending.BILLING` (compras in-app), `RECEIVE_BOOT_COMPLETED`, `FOREGROUND_SERVICE`, `REORDER_TASKS`, `com.android.vending.CHECK_LICENSE`.

Notablemente **no** pide `ACCESS_FINE_LOCATION`/`CAMERA` (a diferencia de Petco) — coherente con que es una app de telecomunicaciones/recargas, no de e-commerce físico con escaneo ni tiendas.

## SDK de terceros detectados
| Área | SDK |
|---|---|
| Analítica / crash | Firebase (Analytics, Crashlytics — por confirmar alcance exacto) |
| Login | Google Sign-In / Credentials Manager, Apple (login nativo propio, sin SDK de Apple visible en el árbol revisado) |
| Pagos | **Google Play Billing** (`com.android.billingclient`) — coherente con `createGoogleOrder` en la API |
| Imágenes | **Coil** (en vez de Glide) |
| Red | Retrofit + OkHttp + **kotlinx.serialization** (no Gson/Moshi) |
| Persistencia | Room (catálogos locales) + Jetpack DataStore (preferencias/sesión) |
| UI | Jetpack Compose + Navigation |
| Protección | Pairip (igual que Petco) |
| Varios | `org.chromium.support_lib_boundary` (WebView), `com.facebook` (presente en el árbol, alcance no confirmado) |

## Nota
Este análisis es menos exhaustivo que el de Petco en permisos/SDK — se priorizó mapear la API y la autenticación, que era lo pedido. Si se necesita, se puede profundizar en los SDK de analítica/publicidad y en el flujo de Google/Apple Sign-In.
