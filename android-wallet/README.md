# Mi Wallet – app nativa Android (Kotlin + Jetpack Compose)

Pantalla Wallet con pestañas *Mis Tarjetas* / *Promociones*, jalar para actualizar, y un botón QR que abre el **Pase** con el código y un contador en vivo (5 min). Hoy usa datos de prueba; el backend se conecta cambiando una línea.

## Abrir y ejecutar
1. Abre la carpeta `android-wallet` con **Android Studio** (Ladybug o más nuevo).
2. Espera el Gradle sync y pulsa ▶ Run (emulador o teléfono).
3. APK por consola: `./gradlew assembleDebug` → `app/build/outputs/apk/debug/app-debug.apk`

## Estructura
| Archivo | Qué hace |
|---|---|
| `data/ApiConfig.kt` | **Interruptor mock/backend** y URL base |
| `data/WalletApi.kt` | Contrato (interfaz) con el backend |
| `data/FakeWalletApi.kt` | Datos de prueba |
| `data/RemoteWalletApi.kt` | Cliente HTTP real (JSON) |
| `ui/WalletViewModel.kt` | Estado y lógica |
| `ui/WalletScreen.kt` | Pantalla principal, pestañas, navegación |
| `ui/QrSheet.kt` | Panel del pase: QR 206 dp + contador |
| `ui/QrCode.kt` | Dibuja el QR (ZXing, corrección M) |

## Conectar el backend
En `ApiConfig.kt`: `USE_MOCK = false` y `BASE_URL = "https://tu-servidor/api"`.
(En el emulador, tu PC es `http://10.0.2.2:PUERTO`; el HTTP sin cifrar solo está permitido en *debug*.)

Endpoints que espera la app:

| Método | Ruta | Respuesta |
|---|---|---|
| GET | `/cards` | `[{"id":"1","title":"Tarjeta Oro","number":"**** 4821","points":1250}]` |
| GET | `/promos` | `[{"id":"1","title":"10% off","description":"..."}]` |
| POST | `/pass/token` | `{"token":"abc123","expires_in":300}` |

- El texto del QR es el `token` que devuelva el servidor; el servidor debe validarlo y caducarlo.
- `expires_in` está en segundos; el contador se calcula con él.
- Autenticación: asigna `authToken` en `RemoteWalletApi` y se envía como `Authorization: Bearer …`.

## Siguientes pasos sugeridos
Pantalla de login, guardar sesión, resto de pestañas (Tienda, Crédito, Servicios), notificaciones (campana) e ícono de la app.
