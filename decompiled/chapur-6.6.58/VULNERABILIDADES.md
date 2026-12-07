# Reporte de hallazgos de seguridad — Chapur Android 6.6.58

**Paquete:** `chapur.imasd.com.chapurandroid`
**Versión analizada:** 6.6.58
**Tipo de análisis:** Estático, sobre el APK público (decompilación con jadx). No se realizaron pruebas dinámicas ni peticiones contra el backend de producción.
**Fecha:** diciembre 2026

---

## Resumen ejecutivo

Chapur es una app de tarjeta de crédito / monedero prepago con onboarding digital (KYC). El análisis estático del APK encontró una cadena de hallazgos que, combinados, representan un riesgo alto:

1. Tráfico HTTP sin cifrar permitido globalmente, con URLs de producción, QA, DEV y PREPROD embebidas en el mismo build.
2. Endpoints que devuelven el **CVV** y el **NIP (PIN)** de la tarjeta.
3. Toda la información de sesión (token, estado de 2FA, deviceId, datos de tarjeta cacheados) se guarda en `SharedPreferences` sin cifrar.
4. El mecanismo de "detección de nuevo dispositivo" depende de un valor (`deviceId` = `ANDROID_ID`) auto-reportado por el cliente, sin atestación server-side verificable, y ese mismo estado vive en el almacenamiento sin cifrar del punto 3.

Ninguno de estos hallazgos fue verificado contra el backend real — son observaciones de diseño confirmadas por el código, no explotaciones probadas en producción.

---

## 1. Cleartext (HTTP sin cifrar) habilitado globalmente

**Archivo:** `res/xml/network_security_config.xml`

```xml
<base-config cleartextTrafficPermitted="true">
    <trust-anchors><certificates src="system"/></trust-anchors>
</base-config>
<domain-config cleartextTrafficPermitted="true">
    <domain includeSubdomains="false">chapur63.chapur.com</domain>
    <domain includeSubdomains="false">192.168.1.213</domain>
</domain-config>
```

- El `base-config` permite HTTP sin cifrar para **cualquier dominio**, no solo uno específico.
- `chapur63.chapur.com` (dominio real de backend) está explícitamente habilitado para cleartext.
- Una **IP privada interna** (`192.168.1.213`) está hardcodeada en el build de producción — probablemente residuo de un entorno de desarrollo.

**Evidencia de uso real en código** (strings extraídas de los `.dex`):
```
http://chapur63.chapur.com/ServicePrimeBootV1/WS/Servicio/Rest/
http://chapur63.chapur.com/ServicioAPP.PCCRE_V3/
http://chapur63.chapur.com/ServicioAPP.PCCRE_V3_EDTCA/
http://chapur63.chapur.com/WSRF.PCCRE_QA/
http://chapur63.chapur.com/WS_WALLET_QAPREPROD/WS/Servicio/Rest/
```

**Exposición de entornos no productivos** en el mismo binario:
```
WSRF.PCCRE_QA          WSRF.PCCRE_QA_V2        WSRF.PCCRE_DEV_V2
WS_WALLET_QAPREPROD    WS_WALLET_DEV_V2        WS_WALLET_QA_V2
https://chapur-wallet.free.mockoapp.net   (servicio público de mocking)
```

**Impacto:** cualquier endpoint que use las URLs `http://` viaja sin cifrado — interceptable por cualquiera en la misma red (Wi-Fi pública, red corporativa, etc.), sin necesitar MITM con certificado falso. Los entornos QA/DEV/PREPROD expuestos amplían la superficie de ataque y suelen tener controles más débiles que producción.

**Clasificación:** CWE-319 (Cleartext Transmission of Sensitive Information).

---

## 2. Endpoints que devuelven CVV y NIP de la tarjeta

**Archivo:** `data/remote/endpoint/api/ApiEndPoints.java`

```java
// clase ManageNip
public static final String DISPLAY_NIP = "Security/App/GetPin/{cardNumber}/{phone_number}";   // GET

// clase StatementAccount
public static final String DISPLAY_CVV     = "Security/App/Get-CVV/{cardNumber}/{phone_number}"; // GET
public static final String DISPLAY_CVV_ADI = "Security/App/Get-CVV/{cardNumber}";                 // GET, sin phone_number

// clase TramiteDigital (crédito digital)
public static final String CARD_CVV = "v1/tramite-digital/tarjetas/cvv";  // POST
```

**Modelos confirmados** (`ViewCardCvvRequest` / `CardCvvResponse`):
```json
// Request
{ "claveTarjeta": "<identificador de tarjeta>" }

// Response
{ "cvv": "123", "expiraEn": "..." }
```

**Por qué es grave:**
- `GetPin`/`Get-CVV` son peticiones **GET**: el número de tarjeta (y en `GetPin`, también el teléfono) viaja en la URL, quedando expuesto en logs de servidor, proxies, CDNs y herramientas de monitoreo.
- `Get-CVV/{cardNumber}` (variante sin `phone_number`) reduce el "secreto" necesario a un solo dato: el número de tarjeta.
- El estándar PCI-DSS prohíbe la posibilidad de **recuperar** el CVV/CVV2 o el NIP después de la autorización inicial de la tarjeta, bajo cualquier circunstancia. La sola existencia de un endpoint `GetPin` que devuelve el NIP contradice ese principio sin excepción posible.
- El campo `expiraEn` en la respuesta de CVV sugiere que podría tratarse de un CVV dinámico/temporal (mitiga parcialmente, no elimina el riesgo).

**No verificado:** si `claveTarjeta`/`cardNumber` requiere una sesión autenticada válida y si el servidor valida que la tarjeta pertenezca al usuario del token (riesgo de IDOR adicional, no confirmado).

**Impacto concreto — por qué esto es monetizable directamente:**
Con número de tarjeta + fecha de vencimiento (visibles ya dentro de la app) + CVV recuperado vía este endpoint, un atacante tiene el conjunto completo de datos que piden la mayoría de los comercios en línea para una compra "card not present" (CNP) — sin requerir 3D Secure/OTP del banco, sin necesitar la tarjeta física ni acceso al teléfono de la víctima. Esto permite:
- Compras directas en tiendas en línea, streaming, marketplaces.
- Suscripciones recurrentes (cargos recurrentes que pasan desapercibidos).
- Recargas de saldo en otras plataformas (otro wallet, apuestas) — vector común para "lavar" el uso antes de que el banco detecte el fraude.

El NIP, por su parte, habilita fraude con la tarjeta física/clonada (retiro en cajero, pago con tarjeta y NIP) y la posibilidad de autorizar cambios de seguridad sobre la cuenta (cambiar NIP, desbloquear tarjeta) que normalmente requieren el NIP actual como prueba de posesión.

El requisito previo en ambos casos es una sesión autenticada como la víctima (robo de sesión, SIM swap, o spoofing del `deviceId`, ver hallazgo 4) — pero una vez dentro de la sesión, estos endpoints convierten "acceso a la cuenta de la app" en "control total de la tarjeta de crédito para gasto en línea", que es un salto de impacto mucho mayor al que debería permitir un wallet comprometido.

**Clasificación:** CWE-200 (Exposure of Sensitive Information), violación directa de PCI-DSS req. 3.2.

---

## 3. Almacenamiento local sin cifrar de sesión, token y datos de tarjeta

**Archivo:** `core/di/{ApplicationModuleKt,HomeModuleKt,LoginModuleKt,SecurityModuleKt,ServicesModuleKt,StatementOfAccountModuleKt}.java`

```java
SharedPreferences sharedPreferences =
    context.getSharedPreferences(context.getPackageName(), 0); // MODE_PRIVATE, sin cifrar
```

Ningún módulo de inyección de dependencias usa `EncryptedSharedPreferences` (Jetpack Security) ni respaldo de Android Keystore.

**Claves confirmadas que se guardan en texto plano** (`SharedPreferencesDataSource.java`):

| Clave | Contenido |
|---|---|
| `UserSession` | objeto `UserResponse` completo, incluye `deviceId` |
| `STATUS_TWO_FACTOR` | estado de 2FA (`AuthTwoFactorDeviceModel.successFactor`) |
| `sToken` | token de sesión/autenticación activo |
| `CREDIT_CARD_INFORMATION` | información de tarjeta cacheada |
| `sTokenConekta` | token de la pasarela de pagos Conekta |

**Impacto:** en un dispositivo rooteado, o mediante cualquier vector con acceso de lectura al directorio privado de la app, estos valores son legibles (y editables) directamente desde el archivo XML en `/data/data/chapur.imasd.com.chapurandroid/shared_prefs/`, sin necesidad de romper ningún cifrado adicional.

**Clasificación:** CWE-312 (Cleartext Storage of Sensitive Information).

---

## 4. Validador de "nuevo dispositivo" basado en un valor no verificable, cuyo estado vive en el almacenamiento del punto 3

### Flujo (confirmado en `AuthenticateViewModel.java` / `BaseViewModel.java`)

```
Login (Auth/Login)
   → servidor devuelve UserResponse.deviceId (el que tiene archivado)
Cliente calcula su propio deviceId:
   BaseViewModel.getDeviceId$app_googleRelease()
     → Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
isNewDevice(): compara ANDROID_ID local vs. deviceId remoto
   si son diferentes Y el 2FA ya se había aprobado antes (STATUS_TWO_FACTOR.successFactor == true):
       → se dispara push de cierre forzado de la otra sesión
       → se notifica al usuario "nuevo dispositivo detectado"
saveLoginDevice(): POST Auth/RegisterDevice
   body: { "numiden": userID, "deviceID": ANDROID_ID, "isNew": true }
   si success → se sobrescribe localmente UserSession.deviceId con el valor que el CLIENTE envió
                (el servidor no retorna su propio valor confirmado)
```

### Problemas identificados

1. **El identificador no está atestado.** `ANDROID_ID` es un valor leíble sin permisos especiales por cualquier proceso, y no existe ningún mecanismo de atestación de hardware (p. ej. Play Integrity) que lo respalde. El servidor confía en un dato auto-reportado por el cliente sin forma independiente de verificarlo.
2. **El estado que decide la alerta vive sin cifrar (ver hallazgo 3).** La condición completa (`deviceId` cacheado + `STATUS_TWO_FACTOR.successFactor`) está en `SharedPreferences` en texto plano. Quien pueda leer/escribir ese archivo puede alterar el resultado de la validación sin necesidad de interactuar con el servidor ni con la red.
3. **La actualización tras `RegisterDevice` es unidireccional y no confirmada por el servidor.** Solo se recibe `{"success": true/false}` — el valor que queda persistido localmente es el mismo que el cliente mandó, no uno confirmado por el backend.

**Clasificación:** CWE-290 (Authentication Bypass by Spoofing), combinado con CWE-312 del hallazgo 3.

---

## Recomendaciones de remediación

| Hallazgo | Remediación sugerida |
|---|---|
| Cleartext global | Quitar `cleartextTrafficPermitted="true"` del `base-config`; remover dominios QA/DEV/PREPROD y la IP interna del build de producción; separar configuración por flavor de build. |
| CVV/NIP recuperables | Eliminar la capacidad de recuperar CVV/NIP ya emitidos; si se requiere CVV dinámico, generarlo con vigencia corta y nunca transmitirlo por GET. |
| Almacenamiento sin cifrar | Migrar `SharedPreferencesDataSource` a `EncryptedSharedPreferences` con clave en Android Keystore para `UserSession`, `sToken`, `CREDIT_CARD_INFORMATION`, `STATUS_TWO_FACTOR`, `sTokenConekta`. |
| Validador de dispositivo | Sustituir el `deviceId` auto-reportado por una atestación verificable server-side (Play Integrity API u otro mecanismo con clave de hardware); hacer que el servidor sea la única fuente de verdad del estado de "dispositivo conocido", sin depender de un valor cacheado localmente para decidir si se alerta. |

---

## Alcance y limitaciones

Este reporte se basa exclusivamente en análisis estático del APK público (decompilación con jadx, extracción de strings de los archivos `.dex`). No se interceptó tráfico real, no se probaron peticiones contra el backend de producción, y no se verificó si existen controles de autorización adicionales del lado del servidor que mitiguen alguno de estos hallazgos (p. ej. validación de pertenencia de tarjeta, rate-limiting, requisitos de sesión). Se recomienda que el equipo de seguridad de Chapur verifique cada punto contra su propio backend antes de priorizar remediación.
