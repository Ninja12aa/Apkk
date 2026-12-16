# Permisos y SDK

## Permisos relevantes (AndroidManifest)
`ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION` (tiendas cercanas, dirección), `CAMERA` (escáner EAN/QR, AR), `READ_EXTERNAL_STORAGE`, `CALL_PHONE`, `READ_PHONE_STATE`, `POST_NOTIFICATIONS`, `USE_BIOMETRIC`/`USE_FINGERPRINT`, `INTERNET`, `RECEIVE_BOOT_COMPLETED`, `FOREGROUND_SERVICE`, `WAKE_LOCK`, `AD_ID` y permisos de Ad Services. Además un conjunto de permisos de *badge* de launchers (Samsung, HTC, Sony, Huawei, Oppo…), típico de las librerías de notificaciones.

## SDK de terceros detectados
| Área | SDK |
|---|---|
| Analítica / crash | Firebase Analytics, Crashlytics, Google Analytics, Tag Manager |
| Push / marketing | Firebase Cloud Messaging, **Emarsys** (`com.app`) |
| Pagos | **Adyen**, PayPal, PayU, Google Pay (`gms.pay`, `gms.wallet`), Fintoc |
| Login | Facebook SDK, Google Sign-In / Credentials, Huawei |
| Mapas / ubicación | Google Maps, Play Services Location |
| Publicidad | **Topsort** (retail media), Ad ID |
| Cámara / escaneo | ZXing (`journeyapps`), ARCore, Filament/gltfio |
| UI / otros | Glide, Retrofit/OkHttp (Square), Gson, Material, `com.canhub` (crop), `com.tencent` (MMKV), `scottyab` (RootBeer), `pairip` (protección Play) |

## Librerías nativas (split arm64-v8a)
`libarcore_sdk_c/jni.so`, `libfilament-jni.so`, `libgltfio-jni.so`, `libfilament-utils-jni.so`, `libandroidx.graphics.path.so`, `libdatastore_shared_counter.so`, **`libtoolChecker.so`** y `libeef0.so` (no identificadas; el nombre de la primera sugiere detección de herramientas de análisis/root).
