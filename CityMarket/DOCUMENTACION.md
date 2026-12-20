# City Market 19.0.14 — Documentación de la decompilación

## 1. Origen
- Entrada: `City_Market_19.0.14` en ZIP dividido (`.z01`, `.z02`, `.z03`, `.zip`, ~92 MB).
- Se concatenó y se descomprimió (deflate) el único archivo interno: `City Market_19.0.14.apks`, un paquete de APKs (app bundle) con:

| Archivo | Tamaño | Contenido |
|---|---|---|
| `base.apk` | 77 MB | Código DEX, manifiesto, recursos, assets Flutter |
| `split_config.arm64_v8a.apk` | 43 MB | Librerías nativas arm64 (motor Flutter, `libapp.so`) |
| `split_config.es.apk` | 29 KB | Recursos de idioma español |
| `split_config.xxhdpi.apk` | 100 KB | Recursos de densidad xxhdpi |

## 2. Herramienta y resultado
- jadx 1.5.6 (`--no-debug-info`), 11.451 clases, 14.698 archivos `.java`, 110 errores de conversión (normal en código ofuscado).
- Salida: `CityMarket/base/sources` (Java) y `CityMarket/base/resources` (manifiesto, recursos, assets).
- Solo se decompiló `base.apk`. Los splits no contienen código Java y no se procesaron.

## 3. Identificación de la app
- Paquete: `com.citymarket.nuevaapp`
- Versión: 19.0.14 (versionCode 2030)
- minSdk 26 · targetSdk 36 · compileSdk 36
- Requiere splits: ABI y densidad (`isSplitRequired=true`), por eso `base.apk` no se instala solo.

## 4. Arquitectura
- **Flutter**: hay `assets/flutter_assets` y el embedding Flutter. La lógica de negocio de la app está en Dart, compilado a código nativo en `libapp.so` (dentro de `split_config.arm64_v8a.apk`). **El Java decompilado es sobre todo plugins y SDKs, no la lógica de la app.** Para analizarla haría falta una herramienta de ingeniería inversa de Dart AOT (p. ej. blutter o reFlutter) sobre `libapp.so`.
- Código propio ofuscado: paquetes con nombres cortos (`A`, `A0`, `p000a0`…). Paquetes legibles: `com.citymarket`, `mx.openpay`, `com.vinneren`.
- Protección de licencia de Google Play (`com.pairip`).

## 5. Permisos
Internet, notificaciones, ubicación (aproximada y precisa), micrófono, Bluetooth (+admin, connect), biometría, vibración, arranque al encender (`RECEIVE_BOOT_COMPLETED`).

## 6. Componentes del manifiesto
- **Actividades**: `MainActivity`, `WebViewActivity`, `AuthActivity`, `ChallengeActivity`, `PermissionsActivity`, formularios Medallia, `NotificationOpenedActivity*`, `UsdkPromptActivity`, `LicenseActivity`.
- **Servicios**: mensajería push (Firebase, OneSignal, Emarsys, Huawei HMS), geolocalización (`GeolocatorLocationService`), WorkManager, búsqueda por voz/selección (`OnSearchService`, `OnSelectService`), Firebase Sessions.
- **Receivers**: arranque, geovallas (`GeofenceBroadcastReceiver`, `RegisterGeofencesOnBoot…`), notificaciones, WorkManager, AppMeasurement.
- **Providers**: `ShareFileProvider`, inicializadores de Firebase y ML Kit, Huawei AGConnect.

## 7. SDKs y bibliotecas de terceros detectadas
| Área | Biblioteca |
|---|---|
| Analítica / errores | Firebase Analytics, Crashlytics (con NDK), AppsFlyer |
| Push / marketing | Firebase Messaging, OneSignal, Emarsys, Huawei Push |
| Encuestas | Medallia |
| Pagos | Openpay (`mx.openpay`), Mastercard |
| Seguridad / antifraude | BehavioSec, USDK (+ nimbusds), biometría |
| Mapas / ubicación | Google Maps, Geolocator, geovallas |
| Visión | ML Kit (códigos de barras) |
| Red | OkHttp, Retrofit, Okio, Jackson (`fasterxml`) |
| Otros | Dagger, Kotlin/coroutines, WorkManager, voz a texto (`csdcorp`), compartir (`dexterous`/share_plus) |

## 8. Estructura de salida
```
CityMarket/
├── DOCUMENTACION.md
└── base/
    ├── sources/      # Java decompilado (jadx)
    └── resources/    # AndroidManifest.xml, res/, assets/ (flutter_assets…)
```

## 9. Cómo reproducir
```bash
# 1. Unir y extraer el ZIP dividido
cat .z01 .z02 .z03 .zip > full.zip      # luego inflar la entrada (zip -FF / script) y obtener el .apks
unzip City_Market.apks -d apks
# 2. Decompilar
jadx -d CityMarket/base --no-debug-info apks/base.apk
```
(`unzip` clásico no maneja ZIP dividido; aquí se concatenaron los volúmenes y se descomprimió el flujo deflate con Python.)

## 10. Limitaciones y siguientes pasos
- La lógica Dart no está decompilada (ver sección 4).
- 110 métodos/clases con errores de conversión; revisar `jadx.log`.
- Posibles análisis siguientes: endpoints de API en `libapp.so`/assets, flujo de autenticación (`AuthActivity`, USDK), integración de pagos Openpay.
- Nota legal: decompilar software de terceros es para análisis y aprendizaje; no redistribuir el código ni publicar el repositorio con él si no tienes autorización.
