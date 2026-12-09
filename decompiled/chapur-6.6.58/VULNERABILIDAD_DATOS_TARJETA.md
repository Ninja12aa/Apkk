# Vulnerabilidad: Exposición de datos de tarjeta (número, fecha, CVV) — Chapur Android 6.6.58

**Paquete:** `chapur.imasd.com.chapurandroid`
**Versión analizada:** 6.6.58
**Tipo de análisis:** Estático, sobre el APK público (decompilación con jadx). No se realizaron pruebas dinámicas ni peticiones contra el backend de producción.

---

## Resumen

El número completo de tarjeta se entrega **en la propia respuesta del login**, sin que el usuario lo solicite, y queda cacheado sin cifrar en el dispositivo desde el primer segundo de la sesión. La fecha de expedición se obtiene después mediante una consulta adicional sin ningún control de acceso. El CVV sí tiene un control de acceso, pero es débil: biometría validada únicamente en el propio dispositivo, o la misma contraseña que ya pudo haber sido comprometida. El resultado es que, con una sola sesión robada, un atacante obtiene el conjunto completo de datos necesarios para fraude de tarjeta no presente (CNP) en compras en línea.

---

## 1. Login — el número de tarjeta ya viaja aquí

**Endpoint:** `POST WS/App/Servicio/Login` (operación `loginUser`, interfaz `IAuthEndpoint.java`)
**Archivos:** `UserLoginRequest.java`, `AuthenticateViewModel.java`, `UserResponse.java`

Confirmado con una respuesta real capturada (anonimizada abajo — se removieron nombre, teléfono, email, número de tarjeta completo, IDs de Conekta/FEMSA y tokens JWT reales, sustituidos por placeholders; la estructura y los nombres de campo son exactos):

```json
{
  "id": 0,
  "tokenSpring": "<JWT>",
  "refreshTokenSpring": "<uuid>",
  "resultado": "OK",
  "estatus": 1,
  "datos": {
    "numiden": 000000,
    "nombre": "<NOMBRE COMPLETO DEL TITULAR>",
    "cvetar": 000000000,
    "telefono": "<teléfono>",
    "cv": 1,
    "estado": 3,
    "fechavigencia": "2021-10-16T05:00:00.000+00:00",
    "femsaId": "cus_xxxxxxxxxxxxxxxx",
    "numcorte": 17,
    "fecha_corte": "2026-11-17",
    "idtipocliente": 2,
    "tipocliente": "CLASICA",
    "numero_tarjeta": "6484XXXXXXXX7207",
    "conekta_id": "cus_xxxxxxxxxxxxxxxx",
    "fcm_token": "<token FCM>",
    "idtipotarjeta": 2,
    "pin_timeout": 180,
    "tiene_nip": true,
    "id_device": "<device id>",
    "isCardBlocked": false,
    "formato_tarjeta": 1
  },
  "sToken": "<JWT>",
  "sTokenExpire": "09-12-2026 01:14:02"
}
```

**Punto clave confirmado con tráfico real:** el número de tarjeta COMPLETO (`numero_tarjeta`, 16 dígitos) viaja en texto plano en la respuesta del login, junto con `conekta_id`, `femsaId`, `id_device`, y los JWT de sesión (`tokenSpring`/`sToken`) y de refresh (`refreshTokenSpring`). No se obtiene en una pantalla dedicada bajo control de acceso — ya está presente en la respuesta de autenticación, igual que cualquier otro dato de perfil. Queda persistido en texto plano en `/data/data/chapur.imasd.com.chapurandroid/shared_prefs/` desde el momento del login, sin que el usuario haya interactuado con ninguna pantalla de "mi tarjeta".

**Corrección sobre `fechavigencia`:** en un principio se documentó este campo como "fecha de vigencia/vencimiento de la tarjeta". La respuesta real capturada lo desmiente: el valor observado (`2021-10-16`) es **más de 4 años anterior a la fecha de captura**, mientras la cuenta sigue activa (`estado: 3`, `isCardBlocked: false`). Si fuera el vencimiento real de la tarjeta, ya estaría caducada — no es consistente. `fechavigencia` es, con alta probabilidad, una fecha administrativa interna (p. ej. inicio de vigencia del formato de tarjeta o del contrato actual), **no el MM/AA impreso en la tarjeta física**. Tampoco `cv` corresponde al CVV: es un entero pequeño (`1`), evidentemente una bandera/flag, no un código de seguridad de 3-4 dígitos. Y `fecha_corte` es la fecha de corte del estado de cuenta (ciclo de facturación), otro dato distinto.

**No se identificó, con la evidencia disponible, ningún endpoint que devuelva la fecha de vencimiento real (MM/AA) impresa en la tarjeta física.** Búsqueda ampliada confirmada a nivel de bytecode (ver §2.1): no es un campo que esté solo "sin revisar", sino que, con alta probabilidad, no existe como tal en la API de Chapur para la tarjeta propia emitida por Chapur.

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

**Dato relevante — el label de pantalla es honesto:** el recurso de strings asociado a `tvExpedicion` es `item_statement_of_account_my_card_expedicion` → `"Fecha de expedición"` (`res/values/strings.xml`). Es decir, aunque el valor se formatea como `MM/yy` (el mismo formato con el que una tarjeta física muestra su vencimiento), la UI nunca lo presenta como fecha de vencimiento — lo rotula correctamente como fecha de expedición. El dato viene de `generalInfoTitularesResponse.getFechaExpedicionTit()` (línea ~1476 de `StatementOfAccountFragment.java`), poblado por `StatementOfAccountViewModel.getGeneralInfo()`.

### 2.1 Búsqueda a nivel de bytecode (dex) de un campo de vencimiento real

A petición del usuario se buscó directamente en los 7 archivos `.dex` del APK (no solo en el árbol ya decompilado por jadx), usando `androguard` para listar todos los campos (`fields`) declarados en cada dex y filtrando por nombres relacionados con expiración/vigencia de tarjeta. Resultado, por archivo:

- **`classes.dex`** → únicos campos que matchean (`CreditCardExpirationDate/Day/Month/Year`) pertenecen a `androidx/compose/ui/autofill/AutofillType` — es el enum nativo de Android Compose para autocompletado de formularios, **no un campo de red de Chapur**.
- **`classes4.dex` / `classes6.dex`** → campos `expMonth`/`expYear`/`validThru` pertenecen a `PaymentSource`, `TarjetaResponse`, `DataTarjeta` (modelos para tarjetas de **terceros** agregadas vía tokenización Conekta — `io/conekta/conektasdk/Card`) y a `OcrDataDetails` (modelo de **OCR de INE**, no de tarjeta — campos como `curp`, `electoralCode`, `mrz`, `barcode` lo confirman). Ninguno corresponde a la tarjeta propia de Chapur.
- **`classes4.dex`** también contiene el string `"MM/yy"`, usado por `DigitalCardDetailFragment.populateCardInfo()` — es exactamente el caso ya documentado arriba: formatea `fechaExpedicionTit`, no una fecha de vencimiento.
- **`classes2.dex`, `classes3.dex`, `classes5.dex`, `classes7.dex`** → sin coincidencias.

Con esta verificación a nivel de bytecode (más exhaustiva que una búsqueda sobre el código ya decompilado, porque cubre también clases cuyos métodos jadx no pudo decompilar), **se cierra la pregunta**: no existe, en los endpoints alcanzables desde la app, un campo que entregue el MM/AA real de vencimiento de la tarjeta física emitida por Chapur. Los únicos campos de "expiración" presentes en el APK pertenecen a (a) el framework de autofill de Android, (b) tarjetas de terceros vía Conekta, y (c) OCR de identificación oficial — ninguno es la tarjeta Chapur.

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
  response: { "cvv": "123", "expiraEn": "<timestamp ISO-8601 cercano al momento actual>" }
```

**Corrección sobre `expiraEn`:** se documentó inicialmente como "la fecha real de vencimiento de la tarjeta". Verificado en `CardCvvExpirationCalculator.java`, **no lo es**: el valor se parsea con `Instant.parse(...)` y se usa únicamente para calcular `remainingSecondsUntil(...)` — es decir, es la **expiración de la ventana en que el CVV se muestra en pantalla** (con un fallback de 300 segundos si no se puede parsear), no el MM/AA de la tarjeta. Sigue siendo un dato sensible porque viaja junto al CVV, pero no es "la fecha de vencimiento para pagos".

---

## 4. Cadena completa, de principio a fin

```
WS/App/Servicio/Login (loginUser)
   │
   ├─► numero_tarjeta (PAN completo) ───────────► disponible de inmediato,
   │   (persistido sin cifrar en SharedPreferences)   sin pantalla ni control dedicado
   │
GeneralInfo (sesión activa, sin gate adicional)
   │
   └─► fechaExpedicionTit ──────────────────────► FECHA de expedición, mostrada sin control
       (dato informativo, no confirmado como fecha de vencimiento para pagos)

   cardNumber (ya obtenido arriba) se reutiliza como "claveTarjeta"
   │
   gate débil:
     • biometría LOCAL (no reconfirmada por el servidor), o
     • la misma contraseña que ya pudo estar comprometida
   │
   ▼
POST tarjetas/cvv
   └─► CVV + ventana de expiración de la visualización (expiraEn, NO es el vencimiento de la tarjeta)
```

Con el número completo de tarjeta ya expuesto en login, y el CVV obtenible mediante un gate débil (biometría local o la misma contraseña), un atacante que compromete una sesión tiene dos de los tres datos típicos para fraude "card not present" (CNP). **No se confirmó un tercer endpoint que entregue el MM/AA real de vencimiento** — ver corrección en §1 y §3. Esto no descarta el riesgo de fraude CNP (algunos comercios no exigen fecha de vencimiento, o el atacante podría obtenerla por otros medios, p. ej. la tarjeta física), pero la cadena documentada con evidencia directa queda en: PAN (login) + CVV (gate débil), ver impacto en `VULNERABILIDADES.md` §2.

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

La exposición del PAN completo en el login (§1) fue confirmada con una respuesta real de `WS/App/Servicio/Login` capturada por el usuario (anonimizada en este documento). El resto del análisis (gate de CVV, `expiraEn`, `fechaExpedicionTit`) se basa en análisis estático del código decompilado — no se interceptó tráfico real para esas partes. No se verificó si el servidor aplica controles adicionales no visibles desde el cliente (rate-limiting, detección de anomalías, validación de que `claveTarjeta` pertenezca al usuario autenticado). Tampoco se identificó, ni por código ni por tráfico capturado, un campo que corresponda al MM/AA de vencimiento real de la tarjeta física. Esta ausencia se verificó además a nivel de bytecode de los 7 archivos `.dex` del APK (ver §2.1), no solo sobre el árbol ya decompilado por jadx, por lo que la conclusión es más sólida: ningún endpoint alcanzable desde la app entrega esa fecha para la tarjeta propia de Chapur. Se recomienda que el equipo de seguridad de Chapur confirme cada punto contra su propio backend antes de priorizar remediación.
