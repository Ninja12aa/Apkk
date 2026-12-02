# Revisión de seguridad — Gascard 1.0.87 (`mx.apto.gascard`)

## Antes de los hallazgos: qué tan a fondo se pudo revisar esta app (importante)

Esta app está hecha con **Flutter**, y el código Dart real está compilado a código
máquina nativo dentro de `lib/arm64-v8a/libapp.so` (el "AOT snapshot"), no a algo
legible como pasó con el C# de Puntada o el JavaScript de Chedraui. jadx solo
descompiló la capa delgada de Java que conecta Flutter con Android, y además con los
nombres ofuscados por R8 (clases como `AbstractActivityC0630d`, sin ningún significado).

**Esto significa que, a diferencia de las dos apps anteriores, aquí NO se pudo leer la
lógica real de la app (qué header manda cada petición, si valida algo antes de guardar
un dato, etc.).** Lo que se hizo fue extraer las cadenas de texto planas que sobrevivieron
dentro de `libapp.so` (`strings` sobre el binario) — eso da URLs, nombres de rutas de la
API, claves visibles y algunos textos de la interfaz, pero **no el código que decide cómo
se usan**. Los hallazgos de aquí son, por lo tanto, más limitados y más "a confirmar" que
los de Puntada/Chedraui: mapean la superficie de ataque (qué existe) pero no prueban por
sí solos que algo esté roto.

---

## 1. Mapa de la API (contexto, no es un hallazgo en sí)

Backend real confirmado: **`https://backendv2.gascard.mx/api`**

Rutas encontradas como texto dentro de `libapp.so` (rutas relativas a esa base):

```
/auth/login
/auth/socialMedia
/auth/forgetPassword/sendCode
/auth/forgetPassword/validationCode
/auth/forgetPassword/changePassword
/auth/renewPassword
/auth/resetPassword

/customers/profile
/customers/wallet
/customers/updateCustomerWallet
/customers/points
/customers/points/validateEmail
/customers/points/checkPasswordTransfer
/customers/updatePhone
/customers/updatePhone/sendCode
/customers/updateCardAccount
/customers/updateCardAccount/sendCode
/customers/validateCardAccount
/customers/token
/customers/fcmToken
/customers/deactivate
/customers/movements
/customers/exchanges
/customers/redemptions
/customers/tickets
/customers/referralCode
/customers/passkit
/customers/car, /customers/car/brands, /customers/car/insurance, /customers/car/models
/customers/cart, /customers/cart/registerOrder
/customers/campaigns, /customers/locations, /customers/notifications
/customers/wishlist, /customers/products, /customers/products/suggest
/customers/allConsumption, /customers/how, /customers/responsible
```

## 2. [Positivo — a diferencia de Chedraui] Cambiar teléfono y vincular la tarjeta exigen un código de verificación primero

Esto responde directo a lo que preguntaste en la revisión de Chedraui: **en esta app sí
existe una ruta dedicada para cambiar el teléfono**, y no es un solo paso:

```
POST /customers/updatePhone/sendCode   ← primero pide un código (OTP)
POST /customers/updatePhone            ← luego aplica el cambio, presumiblemente con ese código
```

Lo mismo para vincular/actualizar la cuenta de la tarjeta GasCard:

```
POST /customers/updateCardAccount/sendCode
POST /customers/updateCardAccount
```

Ese es el patrón correcto para una operación sensible: pedir una prueba de que quien
cambia el dato lo controla (su teléfono, su correo) *antes* de aplicar el cambio — justo
lo que le faltaba al endpoint de borrado de cuenta de Chedraui. **No se pudo verificar
si el servidor en verdad exige ese código** (el código Dart que llama a estas rutas no
es legible desde aquí), pero que la propia app esté diseñada con este flujo de dos pasos
es una señal positiva, a diferencia de lo que se vio en las otras apps.

## 3. [Mixto — matiza el punto anterior] Hay almacenamiento cifrado, pero el perfil y la tarjeta parecen guardarse en una base local SIN cifrar

Aparece la clase `FlutterSecureStoragePlatform` en el binario — es el paquete
`flutter_secure_storage`, que guarda datos usando el Keystore/Keychain del sistema
(cifrado real). Eso sigue siendo positivo para lo que sea que guarde ahí (probablemente
el token de sesión).

Pero al mapear los nombres de archivo del proyecto (`package:gascard/...`, que
sobrevivieron en el binario) aparece **otro** mecanismo de almacenamiento local, separado
del anterior:

```
domain/entities/local_storage/customer_entity_hive.dart
domain/entities/local_storage/point_card_entity_hive.dart
infrastructure/datasources/hive_local_storage.datasource.dart
```

Estas clases usan **Hive**, una base de datos local de Dart que, por defecto, **guarda
los datos en un archivo sin cifrar** en el almacenamiento de la app — a menos que se
configure explícitamente con un `HiveAesCipher`. Se buscó esa configuración
(`HiveAesCipher`, `encryptionCipher`) en todo el binario y **no aparece en ningún
lado**, lo que sugiere que Hive se está usando en su modo por defecto, sin cifrar.

Los nombres de las entidades (`customer_entity_hive`, `point_card_entity_hive`) indican
que ahí se cachea localmente **el perfil del cliente y los datos de la tarjeta/puntos**
— es decir, el mismo tipo de dato sensible, pero guardado de forma distinta y menos
segura que el token de sesión.

**Arreglo:** si `flutter_secure_storage` ya está integrado en el proyecto, usar
`HiveAesCipher` con una clave derivada y guardada vía `flutter_secure_storage` para
cifrar la base de Hive también — no solo el token, sino cualquier caja (`box`) de Hive
que contenga datos personales o de la tarjeta.

---

## 3.1 [Medio] Falta `android:allowBackup="false"` — el default de Android es dejarlo en `true`

A diferencia de Puntada y Chedraui (que sí lo declaran explícitamente en `false`), el
`<application>` de Gascard no incluye el atributo `allowBackup` en absoluto:

```xml
<application
    android:label="Gascard"
    android:name="com.pairip.application.Application"
    ...
    <!-- no hay android:allowBackup aquí -->
>
```

Cuando no se declara, **Android usa `true` por defecto**. Eso permite que los datos
privados de la app (incluida la base de Hive del punto 3, si no se cifra) se puedan
extraer mediante `adb backup` en dispositivos que lo permitan, o mediante mecanismos de
respaldo del fabricante — sin necesitar root.

**Arreglo:** agregar `android:allowBackup="false"` explícitamente en el
`AndroidManifest.xml` (o, si de verdad se necesita backup, usar
`android:dataExtractionRules`/`android:fullBackupContent` para excluir específicamente
los archivos de Hive y cualquier dato sensible).

## 4. [Bajo] DSN de Sentry expuesto (riesgo menor, es el diseño normal de Sentry)

```
https://[REDACTADO — clave pública de 32 caracteres hex]@o1297621.ingest.us.sentry.io/4511253683961856
```

Un DSN de Sentry está pensado para ir en el cliente — solo permite *enviar* eventos de
error a ese proyecto, no leer nada que ya esté ahí. El riesgo real es menor: alguien
podría mandar eventos falsos para llenar de ruido el proyecto de Sentry de Gascard
(molestia, no una fuga de datos). Vale la pena confirmar que la configuración de Sentry
no esté mandando datos personales sin querer (`sendDefaultPii`) y que tenga algún límite
de tasa.

## 5. [Bajo] Claves de Google expuestas (igual que en las otras apps)

```
Maps:     [REDACTADO — AIzaSy... presente en AndroidManifest.xml, meta-data com.google.android.geo.API_KEY]
Firebase: [REDACTADO — AIzaSy... presente en res/values/strings.xml, google_api_key]
```

Mismo caso que en Puntada y Chedraui: normal que estén en el cliente, hay que confirmar
en Google Cloud Console que estén restringidas por paquete (`mx.apto.gascard`) y SHA-1
de firma de release.

## 6. [Informativo] No se encontró nada relacionado con procesamiento de tarjetas de crédito/débito

Se buscó explícitamente CVV, pasarelas de pago conocidas (Conekta, OpenPay, Stripe,
MercadoPago) y no apareció nada — consistente con que "GasCard" es una tarjeta de
lealtad/monedero propia (se registra un número de tarjeta física/digital, no se captura
una tarjeta bancaria dentro de la app). Esto reduce el alcance de PCI-DSS relevante para
esta app en particular, hasta donde se pudo ver.

---

## Resumen

| # | Hallazgo | Severidad |
|---|----------|-----------|
| 2 | Cambiar teléfono/tarjeta exige código previo (control positivo, sin confirmar servidor) | — |
| 3 | Perfil y tarjeta cacheados en Hive sin cifrar (mientras la sesión sí usa secure storage) | Medio |
| 3.1 | Sin `android:allowBackup="false"` — el backup de la app queda permitido por default | Medio |
| 4 | DSN de Sentry expuesto | Bajo |
| 5 | Claves de Google sin confirmar restricción | Bajo |

**Limitación central de esta revisión:** no se pudo leer el código Dart real (está
compilado a nativo), así que no hay hallazgos del tipo "este endpoint no pide token" como
en Chedraui — eso requeriría descompilar/analizar el binario ARM64 con herramientas
mucho más especializadas (p. ej. `blutter`, Ghidra con el plugin de Dart), que no están
disponibles en este entorno, o probar directamente contra el backend
`backendv2.gascard.mx` con autorización explícita para eso.
