# Hallazgos de seguridad — Yena! v5.3.8

App: `com.cimpsa.yena` ("Yena!"), construida en **.NET MAUI / Xamarin.Forms**
(no Java/Kotlin). Marca hermana visible en el propio código: "Puntada"
(`puntada.com`), y referencias a "Publifon" como proveedor de servicios.
Analizado extrayendo los ensamblados .NET del `libassemblies.arm64-v8a.blob.so`
(formato `XABA`/`XALZ`) y descompilando con ILSpy. No se hicieron peticiones
contra el servidor de producción.

API base: `https://api.yena.com.mx/mobile/v5.0`

---

## 1. [Crítico] El esquema de "firma" de las peticiones usa una clave fija embebida en el cliente

**Dónde:** `RequestsExtensions.Sign()`, `RequestsExtensions.PreparePreLogin()`,
`RequestsExtensions.PrepareApplicationValidation()`.

Toda petición a la API va "firmada" con tres campos: `UserName`, `Token` y
`Signature`. Así se calcula la firma:

```csharp
public static TRequest Sign<TRequest>(this TRequest sender, string apikey) where TRequest : IRequest
{
    ...
    sender.Token = Guid.NewGuid().ToString().ToLowerInvariant();
    sender.Signature = Cryptography.SHA1($"[{sender.UserName}][{sender.Token}][{apikey.Trim()}]");
    return sender;
}
```

```csharp
public static string SHA1(string input)
{
    // SHA1 plano, sin clave (NO es HMAC) — solo hashea el string concatenado
    byte[] bytes = Encoding.UTF8.GetBytes(input);
    return BitConverter.ToString(SHA1.Create().ComputeHash(bytes)).Replace("-", "");
}
```

Para las operaciones **antes de iniciar sesión** (login, registro,
recuperación de contraseña, validación de la app), el `apikey` que se usa es
un **string hardcodeado en el propio ensamblado**:

```csharp
// RequestsExtensions.PreparePreLogin() — usado para login, registro, recuperar contraseña
return sender.Sign("cwi0206132q1");

// RequestsExtensions.PrepareApplicationValidation()
return applicationValidationRequest.Sign("cwi0206132q1");
```

**Por qué esto rompe por completo la "firma":** los tres ingredientes de la
firma son, o bien controlados por el propio cliente, o una constante
pública:
- `UserName` — lo pone quien hace la petición; puede ser cualquier correo o
  usuario, no se verifica identidad en este paso.
- `Token` — un GUID que el propio cliente genera al azar; no lo asigna el
  servidor, no es un nonce de sesión.
- `apikey` — es literalmente el string `"cwi0206132q1"`, igual para
  cualquier instalación de la app, visible en el binario.

Es decir: **cualquiera que descompile la app (como hicimos aquí) puede
calcular `Signature = SHA1("[UserName][Token][cwi0206132q1]")` para
cualquier `UserName` y cualquier `Token` que invente**, y producir una
petición "firmada" válida de principio a fin para:
- `acceso/login` (intentos de login con cualquier usuario)
- Registro de cuenta nueva
- Recuperación de contraseña
- Validación de versión de la app

No hace falta interceptar nada ni usar un secreto filtrado de otra parte —
la clave está impresa en el propio código, exactamente como el JWT
hardcodeado de la app de Pakar Zapaterías, pero aquí reutilizada para
*todos* los flujos previos a autenticarse.

**Lo que no se puede confirmar sin el backend:** qué tan lejos llega esto
—si el servidor realmente usa esta "firma" como control de acceso real
(por ejemplo, para limitar intentos de login, o para aceptar peticiones de
recuperación de contraseña), entonces ese control queda anulado. Si solo
la usa como un filtro antibots débil, el impacto es menor pero la firma
sigue sin aportar ninguna garantía criptográfica real.

**Recomendación:** quitar la clave hardcodeada; usar HMAC con una clave que
viva solo en el servidor (o, mejor, autenticación estándar tipo OAuth/JWT
emitido por el servidor); y que el `Token`/nonce lo genere y valide el
servidor, no el cliente.

**Alcance ampliado:** este mismo binario sirve **dos marcas distintas**
(`BrandConfig.Brand`: `Yena` y `Puntada`), elegidas en tiempo de ejecución
por una variable de entorno (`APP_BRAND`). Ambas marcas comparten el mismo
`baseAddress` (`https://api.yena.com.mx/mobile/v5.0`) y la misma clave
`"cwi0206132q1"` — así que si la app "Puntada" usa el mismo backend (algo
que no pude confirmar sin esa APK, pero el código sugiere fuertemente que
sí), este hallazgo la afecta exactamente igual.

---

## 2. [Medio — informativo] Después del login, la "firma" usa la clave propia del cliente, pero sigue siendo solo un hash sin HMAC real

**Dónde:** `RequestsExtensions.GetSigningIdentity()` / `TryGetActiveUserData()`.

```csharp
private static ValueTuple<string, string> GetSigningIdentity(string operation)
{
    if (TryGetActiveUserData(out var userData))
        return new ValueTuple<string, string>(userData.UserName, userData.ApiKey);
    throw new InvalidOperationException(...);
}
```

Una vez logueado, el `apikey` usado para firmar ya no es el constante
global, sino el `ApiKey` propio de ese cliente (emitido por el servidor al
loguearse, guardado en `SecureStorage` — correcto, usa el almacén cifrado
del sistema, no `SharedPreferences` plano). Esto es mejor que el caso
anterior, pero el esquema de firma en sí (`SHA1([UserName][Token][ApiKey])`,
sin HMAC real, con `Token` generado por el cliente) sigue sin atar la
petición a nada que el servidor controle. Si ese `ApiKey` por cliente
llegara a filtrarse una sola vez (por ejemplo, si viaja en texto plano en
algún punto, o queda en un log), cualquiera podría volver a firmar
peticiones a nombre de ese cliente indefinidamente, porque el `ApiKey` no
cambia ni tiene fecha de expiración visible en este código.

**Recomendación:** mismo que el hallazgo 1 — usar HMAC real con clave
exclusiva del servidor, y nonces/timestamps validados server-side.

**Alcance ampliado:** el mismo esquema de firma débil (`Sign()`/SHA1) se
reutiliza para una integración con un **CRM de terceros**
(`https://crm.datoslibres.mx/api/yena`, usado por la función de botón de
pánico/emergencia "Publifon"). Si el `ApiKey` de un cliente llegara a
filtrarse, ese mismo valor sirve para forjar peticiones firmadas contra
ambos backends (el principal de Yena! y el CRM de Publifon), no solo uno.

---

## 3. [Alto] La contraseña se manda como SHA1 sin sal — ese hash es la credencial real ("pass the hash")

**Dónde:** pantallas de login y cambio de contraseña (`LoginPage`,
`PasswordChangeModal`), usando la misma función `Cryptography.SHA1()` del
hallazgo #1.

```csharp
// Login
Content = new CustomerLogin
{
    Password = Cryptography.SHA1(txtPassword.Text),
    PackageName = BrandConfig.AppDisplayName
}

// Cambio de contraseña
NewPassword = Cryptography.SHA1(txtPassword1.Text)
```

El cliente **nunca manda la contraseña en texto plano** — manda
`SHA1(contraseña)`, sin sal y sin ninguna iteración (no es PBKDF2/bcrypt/
Argon2, es un SHA1 de una sola pasada). Esto importa por dos razones:

1. **El hash en sí se vuelve la credencial real.** Si alguna vez ese valor
   se filtra —por una brecha en la base de datos del servidor (si ahí se
   guarda tal cual, sin volver a salar/iterar), por un log, o por cualquier
   otro de los vectores de fuga que ya vimos en otras apps de este
   análisis— quien lo obtenga puede iniciar sesión directamente
   reenviando ese mismo hash, **sin necesidad de conocer ni de crackear la
   contraseña real** ("pass the hash").
2. **SHA1 sin sal es trivial de atacar por tablas precalculadas** si el
   hash llega a filtrarse desde una base de datos: contraseñas comunes se
   revierten en segundos con rainbow tables, y GPUs modernas calculan SHA1
   a miles de millones por segundo (al no tener sal ni iteraciones, no hay
   ningún "costo" que frene un ataque de fuerza bruta).

**Recomendación:** mandar la contraseña en texto plano (protegida solo por
TLS, como es el estándar) y que sea el **servidor** quien la hashee con un
algoritmo lento y salado (bcrypt, scrypt o Argon2) al guardarla — nunca que
el cliente pre-hashee con un algoritmo rápido y sin sal, porque eso
convierte el hash transmitido en el secreto real.

---

## 4. [Medio] Pantalla de desarrollador accesible desde el menú normal, sin ningún candado

**Dónde:** `MainMenuFlyout.Developer_Clicked()` → `DeveloperPage`.

```csharp
AnalyticsService.TrackSidebarNavigation("DeveloperPage");
DeveloperPage mainPage = new DeveloperPage();
App.SetMainPage((Page)(object)mainPage);
```

Busqué en todo el código cualquier condición que oculte esta opción del
menú (build de debug, flag de configuración, gesto secreto como tocar 7
veces la versión) — **no encontré ninguna**. A diferencia de otro botón del
mismo menú (`btnPublifon`, que sí tiene su propia lógica de
visibilidad), el botón de Desarrollador parece estar siempre visible en el
build de producción.

Esta pantalla (`DeveloperPage`) expone varias herramientas de diagnóstico
directamente a cualquier usuario:
- `GetFireBaseToken_Clicked` — reenvía/muestra el token push de Firebase.
- `TestQRCode_Clicked` — llama a `/card/cardkeyqr` y muestra el QR/código de
  barra crudo de la tarjeta.
- `ShareCrashLog_Clicked` / `ViewCrashLog_Clicked` / `ClearCrashLog_Clicked`
  — ver, compartir o borrar el log de errores local (`crash_log.txt`,
  hasta 500 líneas, con tipo de excepción, mensaje y stack trace completo).
- `TestLocationService_Clicked`, `TestDigitalCard_Clicked`, `LaunchApp_Clicked`,
  manejo de portapapeles (`CopyPasteboard`/`SetPasteBoard`/`ReadPasteBoard`).

**Riesgo:** aunque la mayoría de estas acciones operan sobre los datos del
propio usuario (su token, su tarjeta, su log), es una superficie de
diagnóstico que no debería estar expuesta en producción — un stack trace
compartido por `ShareCrashLog` podría incluir detalles internos (nombres de
clases, rutas de API, mensajes de excepción con datos de la petición) que
ayudan a mapear el funcionamiento interno del backend a quien decida
investigar la app.

**Recomendación:** ocultar o eliminar `DeveloperPage` del build de
producción (compilarla condicionalmente con `#if DEBUG`, o detrás de un
flag remoto que solo el equipo de QA pueda activar).

---

## Nota positiva

`SecureStorage.Default` (API de .NET MAUI respaldada por el Keystore de
Android / `EncryptedSharedPreferences`) se usa para guardar el `ApiKey` del
cliente (`yena_secure_session_api_key`) — es la forma correcta de guardar
un secreto de sesión en Android, a diferencia de las apps de Pakar/Bellisima
que usaban almacenamiento local sin cifrar. Vale la pena señalarlo como lo
que sí está bien hecho.

También, a diferencia de la app de Pakar (hallazgo #3b de ese informe), la
`MainActivity` de Yena! **sí valida correctamente** el `action` que llega
por notificación/Intent externo: solo acepta el valor literal `"coupon"` y
navega a una pantalla fija usando `promoId` como clave de búsqueda —
**no abre ninguna URL arbitraria ni WebView con contenido externo**, así
que no hereda ese problema aunque `MainActivity` también esté exportada.

---

## Resumen priorizado

| # | Severidad | Hallazgo | Esfuerzo de arreglo |
|---|---|---|---|
| 1 | Crítico | Clave hardcodeada (`cwi0206132q1`) usada para "firmar" login/registro/recuperación de contraseña/validación de app → forjable por cualquiera | Medio (HMAC server-side, nonce de servidor) |
| 2 | Medio | Esquema de firma post-login sin HMAC real, solo SHA1 de campos conocidos | Medio (mismo arreglo que el 1) |
| 3 | Alto | Contraseña enviada como SHA1 sin sal (el hash es la credencial real, "pass the hash") | Medio (mandar la contraseña en claro por TLS, hashear con bcrypt/Argon2 en el servidor) |
| 4 | Medio | Pantalla de desarrollador sin ningún candado, accesible desde el menú normal en producción | Bajo (ocultarla con `#if DEBUG` o un flag remoto) |

Queda pendiente mapear el resto de los endpoints de `api.yena.com.mx/mobile/v5.0`
(`/card/cardkeyqr`, `/customer/password`, `/customer/CardLevelUpdate`,
`/customer/LocationInsert`, etc.) y revisar si alguno de ellos repite el
patrón de IDOR visto en las otras apps (ID de cliente controlado por el
cliente, sin atarlo a la sesión autenticada).
