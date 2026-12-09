# Vulnerabilidades (candidatas) — Hidrosina 3.6.5

**App:** Hidrosina (`com.desarrollo.hidrosina.hidroapp`)
**Tipo de app:** Expo / React Native. Toda la lógica de negocio vive en el bundle Hermes (bytecode v98); el código Java propio son solo 4 clases estándar de boilerplate de RN (`MainActivity`, `MainApplication`, `R`, `BuildConfig`).
**Fuente:** `bundle.dec.js` (pseudo-JS reconstruido con hermes-dec a partir del bytecode Hermes v98, aproximado — v98 no está oficialmente soportada por la herramienta, pero el resultado es legible y suficiente para extraer construcción de peticiones literal).
**Backend:** mezcla de un servicio legacy tipo ASMX/.NET (`tarjetainteligente.hidrosina.com.mx/ApiBeneficios/api/*` y `hidrosina.com.mx/Servicios/api/Ws_*`) y Firebase Cloud Functions (`us-central1-hidrosina-2020.cloudfunctions.net/*`).
**CWE principales:** CWE-798 (Use of Hard-coded Credentials), CWE-620 (Unverified Password Change), CWE-639/862 (IDOR/BOLA).

## Resumen ejecutivo

El backend legacy de "tarjeta inteligente / beneficios" (`ApiBeneficios`) está protegido, en el cliente, por un **único secreto estático embebido en el código** (`Pss=H1d0SIAp9=!)5StB3f`) que se reutiliza igual en **cinco endpoints distintos**, incluido uno de **cambio de contraseña**. Además, varios endpoints de ese mismo backend reciben el **número de tarjeta** y el **ID de usuario** como parámetros de cliente planos, sin ningún token de sesión por-usuario visible en la petición. Esta combinación es la misma clase de problema que IDOR/BOLA en apps previas, pero agravada aquí porque uno de los endpoints afectados permite directamente **cambiar la contraseña de una cuenta**.

Ninguno de estos hallazgos fue probado contra el backend real — son observaciones de diseño confirmadas por el código del cliente, no explotaciones verificadas en producción. Se recomienda capturar tráfico real (HAR) para confirmar si el servidor aplica alguna validación adicional no visible desde el cliente.

---

## 1. Secreto estático compartido embebido en el cliente (`Pss=H1d0SIAp9=!)5StB3f`)

**Evidencia** (literal en `bundle.dec.js`, 5 apariciones):

```js
// Login
r29 = '?Pss=H1d0SIAp9=!)5StB3f&usuario=';
r28 = 'https://tarjetainteligente.hidrosina.com.mx/ApiBeneficios/api/Login';

// CambioPassword (cambio de contraseña)
r13 = '?Pss=H1d0SIAp9=!)5StB3f&nNum_Serie=&PTID=&Contra_ant=';
r12 = 'https://tarjetainteligente.hidrosina.com.mx/ApiBeneficios/api/CambioPassword';

// RecuperaPasswordWEB (recuperación de contraseña)
r13 = '?pss=H1d0SIAp9=!)5StB3f&usuario=';
r12 = 'https://tarjetainteligente.hidrosina.com.mx/ApiBeneficios/api/RecuperaPasswordWEB';

// Registro_Cuenta_Benefi (alta de cuenta de beneficios)
r19 = {'PSS': 'H1d0SIAp9=!)5StB3f', 'Nombre': null, 'Apellido': null, 'Correo': null, ...};
r17 = {'method': 'post', 'url': '.../ApiBeneficios/api/Registro_Cuenta_Benefi', ...};

// PreguntasFrecuentes (preguntas frecuentes)
r11 = 'https://tarjetainteligente.hidrosina.com.mx/ApiBeneficios/api/PreguntasFrecuentes?Pss=H1d0SIAp9=!)5StB3f';
```

**Por qué es un problema:** el mismo literal, idéntico byte a byte, se usa como "autenticación" de la app frente al backend en los cinco endpoints. No es un token por sesión, por usuario ni por dispositivo — es una constante de build que cualquiera puede extraer del APK público (como se hizo aquí, con solo decompilar el bundle JS). Quien tenga este valor puede invocar directamente cualquiera de esos endpoints sin pasar por la app, con cualquier cliente HTTP.

**Clasificación:** CWE-798 (Use of Hard-coded Credentials).

---

## 2. `CambioPassword` — cambio de contraseña con parámetros de cliente planos (candidato a account takeover)

**Evidencia:**

```js
r15 = '&ID_Usuario=';
r14 = '&Contra_nuev=';
r13 = '?Pss=H1d0SIAp9=!)5StB3f&nNum_Serie=&PTID=&Contra_ant=';
r12 = 'https://tarjetainteligente.hidrosina.com.mx/ApiBeneficios/api/CambioPassword';
```

Construcción final de la URL: `.../CambioPassword?Pss=<secreto_estatico>&nNum_Serie=<serie_tarjeta>&PTID=<ptid>&Contra_ant=<contraseña_actual>&ID_Usuario=<id_usuario>&Contra_nuev=<contraseña_nueva>`.

**Por qué es grave:**
- `ID_Usuario` (a qué cuenta se le cambia la contraseña) viaja como parámetro de cliente, igual que `nNum_Serie`/`PTID` (identificadores de la tarjeta).
- La única pieza que el cliente no puede "adivinar" sin más es `Contra_ant` (contraseña actual) — **si** el servidor efectivamente la valida contra la cuenta identificada por `ID_Usuario`. Eso no se puede confirmar desde el cliente; es la hipótesis central a verificar con tráfico real.
- Si el backend solo valida que `Pss` sea correcto (el secreto estático compartido por todos los clientes) y que `Contra_ant` coincida con *alguna* contraseña válida del sistema — en vez de validar específicamente que `Contra_ant` sea la contraseña de la cuenta `ID_Usuario` indicada — se abre la puerta a tomar el control de cualquier cuenta cuyo `ID_Usuario` sea conocido o enumerable.
- Incluso en el caso más benigno (que el servidor sí ligue correctamente `Contra_ant` a `ID_Usuario`), el diseño en sí (enviar la contraseña actual y la nueva como parámetros de query/GET-style, protegidos solo por un secreto de app compartido) es una práctica de autenticación débil para una operación sensible como cambio de contraseña.

**Clasificación:** CWE-620 (Unverified Password Change) con un componente de CWE-862 (Missing Authorization) si `ID_Usuario` no se liga a la sesión autenticada.

---

## 3. `ConsultaSaldos` / `MovimientosBenefi` — número de tarjeta como parámetro directo (IDOR candidato)

**Evidencia — consulta de saldo:**
```js
r14 = '&ptid=&nNum_Serie=&nNum_Tarjeta=';
r13 = '?pss=';
r12 = 'https://tarjetainteligente.hidrosina.com.mx/ApiBeneficios/api/ConsultaSaldos';
```

**Evidencia — historial de movimientos (POST):**
```js
r17 = {'method': 'post', 'url': '.../ApiBeneficios/api/MovimientosBenefi', 'data': null};
r19 = {'pss': null, 'PTID': null, 'ID_Usuario': null, 'cNum_Tarjeta': null, 'Contador': null};
```

**Por qué es un problema:** el número de tarjeta (`nNum_Tarjeta`/`cNum_Tarjeta`) y el `ID_Usuario` viajan como campos de cliente, sin ningún token de sesión visible que los acompañe (el campo `pss` en estas dos llamadas específicas aparece vacío en el bundle — a diferencia de Login/CambioPassword donde sí lleva el secreto estático — lo que sugiere que estos dos endpoints podrían depender de otro mecanismo de sesión no capturado en este fragmento, o que directamente no están protegidos del mismo modo). Si el backend responde con el saldo/movimientos de **cualquier** tarjeta/usuario que se le pida, sin verificar que pertenezca a la sesión autenticada actual, es el mismo patrón IDOR/BOLA documentado para Farmacias del Ahorro: alguien podría enumerar números de tarjeta y consultar saldos/movimientos de otros clientes.

**No verificado:** si existe un header de autorización (JWT/Bearer) separado que sí se añade a nivel de cliente HTTP (axios/fetch) y por tanto no aparece en estos literales de query/body. Se requiere HAR real para confirmarlo.

**Clasificación:** CWE-639 (Authorization Bypass Through User-Controlled Key) / CWE-862.

---

## 4. Otros puntos observados (menor severidad / no profundizados)

- **Google Maps API key embebida en `app.config`** (`AIzaSyAnzerl2qTRAkvnt8fbYSV_MBOFOjiDyj0`, para iOS). Si esta key no está restringida por `bundleIdentifier`/dominio en Google Cloud Console, puede ser abusada por terceros para consumir cuota a nombre de Hidrosina. Impacto: bajo/medio (abuso de cuota, no de datos de usuario).
- **Familia de endpoints legacy `Ws_*`** (`GeneraFactura`, `GeneraFacturaSF`, `ActualizaDatos`, `RegistraCuenta`, `EnviaCorreo`, `DescargaDocumento`) en `hidrosina.com.mx/Servicios/api/` no se analizaron en profundidad en esta pasada — mismo estilo legacy que `ApiBeneficios`, por lo que convendría revisarlos con el mismo criterio (parámetros de cliente planos, posible reutilización del secreto estático) en una siguiente pasada.
- **Cloud Functions de Firebase** (`clientes/`, `compras`, `efectivo`, `paquetes`, `saldo`, `tarjetas`, `rappi-request`) no se analizaron en profundidad; convendría revisar si dependen de Firebase Auth (idToken) real o de algún otro esquema.

## Alcance y limitaciones

- Análisis 100% estático sobre el pseudo-JS reconstruido por hermes-dec de un bytecode Hermes v98 no oficialmente soportado por la herramienta — la reconstrucción es aproximada (nombres de variable genéricos `rN`, flujo reescrito a máquina de estados), pero los literales de string (URLs, nombres de parámetro, el secreto estático) se extraen de forma fiable porque son constantes literales del bytecode, no inferencias del decompilador.
- No se verificó ningún hallazgo contra el backend de producción real. No se interceptó tráfico (HAR) de la app corriendo.
- No se determinó si existe algún header `Authorization`/token de sesión añadido a nivel de cliente HTTP (axios/fetch interceptors) que no quedó capturado en los literales de query/body mostrados arriba — es la principal incertidumbre que HAR real resolvería.
