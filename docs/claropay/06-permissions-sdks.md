# 06 — Permisos, SDKs y librerías nativas

## Permisos declarados

| Permiso | Para qué (probable) |
|---|---|
| `CAMERA` | Captura de documento/selfie (Incode KYC), escáner QR/código de barras |
| `ACCESS_FINE_LOCATION` / `ACCESS_COARSE_LOCATION` | Geolocalización en registro (`getConsumerData`), antifraude |
| `READ_CONTACTS` / `WRITE_CONTACTS` | Enviar dinero a contactos (`ContactsApi`) |
| `READ_PHONE_STATE` / `READ_PRIVILEGED_PHONE_STATE` | Detección automática de MSISDN (número de línea Claro/Telcel) |
| `CALL_PHONE` | Llamar a soporte directamente |
| `GET_ACCOUNTS` | Google Sign-In / cuentas del dispositivo |
| `POST_NOTIFICATIONS` | Push (Firebase/Braze) |
| `HIDE_OVERLAY_WINDOWS` | Mitiga ataques de overlay/tapjacking — buena práctica para una app financiera |
| `READ_EXTERNAL_STORAGE` / `WRITE_EXTERNAL_STORAGE` | Adjuntar/descargar comprobantes, fotos |
| `com.google.android.gms.permission.AD_ID` / `ACCESS_ADSERVICES_*` | Publicidad/atribución (ver nota abajo) |
| `FOREGROUND_SERVICE`, `WAKE_LOCK`, `VIBRATE`, `CHANGE_NETWORK_STATE`, `ACCESS_WIFI_STATE` | Soporte general |

**Nota:** llama la atención la presencia de permisos de **publicidad** (`AD_ID`,
`ACCESS_ADSERVICES_AD_ID/ATTRIBUTION/TOPICS`) y del SDK de **Google Ads**
(`com.google.android.gms.ads.AdService`, `APPLICATION_ID` en el manifest) en una app
bancaria/de pagos. No es, por sí solo, un hallazgo de seguridad, pero sí de privacidad:
implica que la app participa en el ecosistema de atribución/publicidad de Google.

## SDKs de terceros identificados

| SDK | Uso |
|---|---|
| **Incode Welcome SDK** (`com.incode.welcome_sdk`) | KYC: captura/validación de documento, biometría facial, consentimientos |
| **ThreatMetrix** (`libTMXProfiling-8.0-82-jni.so`) | Device fingerprinting / prevención de fraude (LexisNexis Risk Solutions) |
| **Firebase** (Messaging, Analytics, Crashlytics/Sessions, Realtime Database) | Push, analítica, logging de sesiones |
| **Braze** (`com.braze.*`) | Marketing/push enriquecido |
| **Datadog RUM** (`com.datadog.android.rum`) | Monitoreo de performance/errores en producción, con sample rates configurables remotamente (ver 03) |
| **Google MLKit** (OCR, barcode) | Lectura de documentos/códigos |
| **Google Play Billing / Google Ads / Google Sign-In** | Pagos in-app (si aplica), publicidad, login social |
| **ironz.binaryprefs** + **netguru.kissme** | SharedPreferences cifradas — almacenamiento local protegido (mejor práctica que SharedPreferences planas) |
| **Picasso** | Carga de imágenes |
| **hbrecorder** (`com.hbisoft.hbrecorder`) | Grabación de pantalla (probablemente para soporte/sesiones de ayuda guiada) |
| **WorkManager / Room** | Tareas en segundo plano, base de datos local |
| **Singular SDK** (`com.singular.sdk`) | Atribución de marketing móvil |

## Librerías nativas (split `arm64-v8a`)

| Librería | Rol |
|---|---|
| `libRecogKitAndroid.so` | Motor nativo de reconocimiento biométrico/documental (Incode) |
| `libTMXProfiling-8.0-82-jni.so` | ThreatMetrix — fingerprinting de dispositivo |
| `libmlkit_google_ocr_pipeline.so` | OCR (MLKit) |
| `libconscrypt_jni.so` | Proveedor TLS/criptografía de Google (normal) |
| `libaca2.so`, `libb34540.so`, `libd15a.so` | Nombres genéricos/no descriptivos — consistentes con un **protector de app comercial** (ofuscación nativa / anti-tampering), coincide con el patrón de ofuscación de strings visto en el bytecode (ver 02-architecture.md) |

## Detección de root

Existe un diálogo dedicado, `com.globalhitss.claro.pay.ui.dialogs.RootAlertDialogFragment`,
que se muestra cuando se detectan condiciones de dispositivo rooteado/comprometido. No se
identificó con certeza la librería de detección (no se encontró RootBeer/scottyab por
nombre; probablemente implementada con el mismo protector nativo que ofusca el resto de
checks de seguridad).
