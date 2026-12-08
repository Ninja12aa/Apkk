# Vulnerabilidad: Exposición de datos de tarjeta (número, fecha, CVV) — Chapur Android 6.6.58

**Paquete:** `chapur.imasd.com.chapurandroid`
**Versión analizada:** 6.6.58
**Tipo de análisis:** Estático, sobre el APK público (decompilación con jadx). No se realizaron pruebas dinámicas ni peticiones contra el backend de producción.

---

## Resumen

El número completo de tarjeta se entrega **en la propia respuesta del login**, sin que el usuario lo solicite, y queda cacheado sin cifrar en el dispositivo desde el primer segundo de la sesión. La fecha de expedición se obtiene después mediante una consulta adicional sin ningún control de acceso. El CVV sí tiene un control de acceso, pero es débil: biometría validada únicamente en el propio dispositivo, o la misma contraseña que ya pudo haber sido comprometida. El resultado es que, con una sola sesión robada, un atacante obtiene el conjunto completo de datos necesarios para fraude de tarjeta no presente (CNP) en compras en línea.

---

## 1. Login — el número de tarjeta ya viaja aquí

**Endpoint:** `Auth/Login` (POST)
**Archivos:** `LoginRequest.java`, `AuthenticateViewModel.java`, `UserResponse.java`

```java
// Petición
POST Auth/Login
body: {
  "username": "<usuario>",
  "password": "<password>",
  "versionApp": "...",
  "typeApp": "..."
}
```

La respuesta (`UserResponse`) es un objeto con más de 30 campos, que se guarda **completo** en `SharedPreferences` bajo la clave `UserSession` (ver hallazgo de almacenamiento sin cifrar, `VULNERABILIDADES.md` §3). Entre esos campos:

```java
@SerializedName("numero_tarjeta") private String cardNumber;        // número de tarjeta COMPLETO
@SerializedName("fechavigencia")  private final String validityDate; // fecha de vigencia
@SerializedName("numiden")        private final int numiden;
@SerializedName("tiene_nip")      private boolean hasNip;
@SerializedName("id_device")      private String deviceId;
@SerializedName("conekta_id")     private String conektaId;
// ... + email, teléfono, cvetar, fecha_corte, etc.
```

**Punto clave:** el número de tarjeta no se obtiene en una pantalla dedicada bajo control de acceso — ya está presente en la respuesta de autenticación, igual que cualquier otro dato de perfil. Queda persistido en texto plano en `/data/data/chapur.imasd.com.chapurandroid/shared_prefs/` desde el momento del login, sin que el usuario haya interactuado con ninguna pantalla de "mi tarjeta".

---

## 2. Fecha de expedición — consulta posterior sin control de acceso

**Endpoint:** `OperacionesCuenta/obtener-infoGral...` (GET, vía `StatementOfAccountViewModel.getGeneralInfo()`)
**Archivos:** `GeneralInfoResponse.java`, `GeneralInfoTitularesResponse.java`, `InfoMyCardModel.java`, `DigitalCardDetailFragment.java`

```java
// GeneralInfoTitularesResponse
@SerializedName("numTarjetaTit")      private final String numTarjetaTit;      // coincide con cardNumber del login
@SerializedName("fechaExpedicionTit") private final String fechaExpedicionTit; // FECHA de expedición
@SerializedName("tieneNip")           private Boolean tieneNip;
```

```java
// InfoMyCardModel se construye con estos dos valores
// y DigitalCardDetailFragment.populateCardInfo() los muestra directo:
tvCardNumber.setText(separateCardNumber(model.getCardNumber(), 4, " "));
Date date = toDate(model.getExpeditionCard(), "yyyy-MM-dd");
tvExpedicion.setText(format(date, "MM/yy"));
```

**Requisito de acceso:** únicamente sesión activa (el token `sToken` persistido tras el login). No hay biometría, contraseña ni ningún segundo factor para ver número de tarjeta + fecha de expedición en esta pantalla.

---

## 3. CVV — el único dato con control de acceso (y es débil)

**Endpoint:** `v1/tramite-digital/tarjetas/cvv` (POST)
**Archivos:** `DigitalCardDetailFragment.java`, `DigitalCreditSharedViewModel.java`, `GetCardCvvUseCase.java`, `ViewCardCvvRequest.java`, `CardCvvResponse.java`

```
Usuario toca "Ver CVV" → handleDisplayCvvClick()
   ├─ isAppBiometricEnabled() == true
   │     → navigateToAuthBiometricFragmentCvv()
   │       (huella/rostro del propio Android — verificación LOCAL al dispositivo,
   │        el servidor no participa ni emite un token adicional)
   │
   └─ isAppBiometricEnabled() == false
         → navigateToLoginUserFragmentCvv()
           (reingresar la MISMA contraseña de la cuenta)

Tras pasar cualquiera de las dos rutas → onCvvAccessAuthorized()
   → requestCardCvvFromDigitalCredit()
   → DigitalCreditSharedViewModel.getCardCvv(model.getCardNumber())
   → GetCardCvvUseCase.invoke(ViewCardCvvRequest(claveTarjeta = cardNumber))

POST v1/tramite-digital/tarjetas/cvv
  body:     { "claveTarjeta": "<numero_tarjeta, el mismo del login>" }
  response: { "cvv": "123", "expiraEn": "..." }
```

---

## 4. Cadena completa, de principio a fin

```
Auth/Login
   │
   ├─► UserResponse.cardNumber ────────────────► CARD disponible de inmediato,
   │   (persistido sin cifrar en SharedPreferences)   sin pantalla ni control dedicado
   │
GeneralInfo (sesión activa, sin gate adicional)
   │
   └─► fechaExpedicionTit ──────────────────────► FECHA de expedición, mostrada sin control

   cardNumber (ya obtenido arriba) se reutiliza como "claveTarjeta"
   │
   gate débil:
     • biometría LOCAL (no reconfirmada por el servidor), o
     • la misma contraseña que ya pudo estar comprometida
   │
   ▼
POST tarjetas/cvv
   └─► CVV + fecha real de expiración (expiraEn)
```

Con los tres datos (número, fecha de expiración/vigencia y CVV) un atacante tiene el conjunto exacto que piden la mayoría de comercios en línea para una compra "card not present" — ver detalle de impacto en `VULNERABILIDADES.md` §2.

---

## 5. Por qué es una vulnerabilidad

### 5.1 — El dato más sensible (número de tarjeta) no tiene control de acceso propio
Se entrega como parte de los datos generales de sesión (login y consulta de información general), al mismo nivel que el nombre o el teléfono del usuario. No existe una verificación específica antes de exponerlo, a diferencia del CVV.

### 5.2 — El control de acceso al CVV no involucra al servidor
La biometría se valida con la API local de Android (`BiometricPrompt`/`BiometricHelper`); el resultado "autenticado" se queda en el cliente y dispara directamente la petición HTTP. No hay un token de atestación, OTP enviado por SMS/correo, o cualquier verificación que el backend pueda confirmar de forma independiente (ver también `VULNERABILIDAD_DEVICE_ID.md`, mismo patrón de "confianza en el cliente").

### 5.3 — La alternativa al biométrico no agrega ningún factor nuevo
Si no hay biometría configurada, se pide la misma contraseña de la cuenta. Si la sesión ya fue comprometida por robo de credenciales, pedir la misma contraseña no detiene al atacante — solo repite el primer factor.

### 5.4 — Todo el conjunto queda cacheado sin cifrar
El número de tarjeta, dentro de `UserSession`, vive en `SharedPreferences` en texto plano (ver `VULNERABILIDADES.md` §3) — accesible directamente desde el archivo XML en un dispositivo rooteado, sin necesidad de pasar por ninguno de los controles anteriores.

---

## 6. Clasificación

- **CWE-200** — Exposure of Sensitive Information (número de tarjeta expuesto sin control de acceso dedicado).
- **CWE-312** — Cleartext Storage of Sensitive Information (número de tarjeta en `SharedPreferences` sin cifrar).
- **CWE-290** — Authentication Bypass by Spoofing (gate de CVV basado en verificación local no atestada por el servidor).

## 7. Recomendación de remediación

1. No incluir el número de tarjeta completo en las respuestas generales de sesión (login, info general) — devolver una versión enmascarada (ej. últimos 4 dígitos) y exponer el número completo únicamente bajo el mismo control de acceso que protege al CVV.
2. Sustituir la verificación biométrica "local únicamente" por un esquema donde el resultado de la biometría desbloquee una clave en Android Keystore que firme la petición, de forma que el servidor pueda verificar criptográficamente que la biometría ocurrió — no solo confiar en que el cliente reporte "autenticado = true".
3. Para la ruta sin biometría, exigir una verificación de un canal independiente (OTP por SMS/correo) en vez de reutilizar la misma contraseña ya usada para iniciar sesión.
4. Migrar `UserSession` (incluyendo `cardNumber`) a `EncryptedSharedPreferences` con respaldo de Android Keystore.
5. Aplicar rate-limiting y alertas de uso anómalo sobre el endpoint `tarjetas/cvv` del lado del servidor, dado que es el paso final que convierte una sesión comprometida en datos de tarjeta completos y utilizables.

---

## Alcance y limitaciones

Hallazgo obtenido exclusivamente por análisis estático del código decompilado. No se interceptó tráfico real ni se probaron peticiones contra el backend de producción de Chapur. No se verificó si el servidor aplica controles adicionales no visibles desde el cliente (rate-limiting, detección de anomalías, validación de que `claveTarjeta` pertenezca al usuario autenticado). Se recomienda que el equipo de seguridad de Chapur confirme cada punto contra su propio backend antes de priorizar remediación.
