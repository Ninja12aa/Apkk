# Revisión de seguridad — Efectivale Móvil 2.4.37 (`company.codeman.efectivale`)

App nativa de Android (Java), arquitectura MVP con Dagger, no ofuscada a nivel de
paquete/clase bajo `company.codeman.efectivale` — se pudo leer el código real. Es la app
de la marca mexicana de vales/tarjetas prepago Efectivale (vales de despensa, gasolina,
etc. — Edenred), con una parte para usuarios normales y otra para administradores de
cuentas corporativas (empresas que reparten tarjetas a su personal).

---

## 0. [Alto] Logs de depuración olvidados en producción que escriben el CVV, el NIP, la contraseña y el token de sesión de administrador en el log del sistema

Hay **21 llamadas** a `Log.e`/`Log.i` con el tag literal `"PRUEBAS"` repartidas por toda
la app — claramente logging de desarrollo que nunca se quitó antes de publicar. Varias
de ellas escriben datos que nunca deberían tocar el log, ni en depuración:

```java
// LoginAdminFragment.java — el token de sesión del administrador, completo
Log.e("PRUEBAS", "onSuccessLoginAdmin " + loginAdminResponse.getData());
// loginAdminResponse.getData() es un DataAdmin que incluye accessToken en texto plano

// VerCvvPresenter.java / CvvManagementActivity.java — el CVV y la llave de sesión
Log.i("PRUEBAS", "VerCvv presenter: " + verCvvApiResponse);
Log.i("PRUEBAS", "VerCvv Response Activity" + verCvvApiResponse);
// VerCvvResponse.BodyDataVerCvv incluye "codigo" (el CVV) y "llaveSesion"

// CardManagementPresenter.java — la petición completa de cambio/recuperación de NIP
Log.e("PRUEBAS", "request changeNip " + recoverNipRequest);
// incluye currentNip, newNip y/o password, según el flujo

// NewPasswordFragment.java — el token de activación del enlace de recuperación de contraseña
Log.e("PRUEBAS", "Data DeepLink \n idUser " + ... + " \n activationToken " + ...);
```

En un Android moderno, otra app no puede leer el log del sistema sin permisos
especiales — pero esto sigue siendo una fuga real en varios escenarios nada
exóticos: cualquiera con acceso físico/USB al dispositivo y `adb logcat` (soporte
técnico, un repair shop, un dispositivo perdido/robado con depuración USB activada,
dispositivos gestionados por una empresa con MDM), dispositivos rooteados, o cualquier
herramienta de diagnóstico/crash-reporting que capture el log del sistema. El CVV y el
NIP son exactamente el tipo de dato que ninguna app debería escribir en un log, bajo
ninguna circunstancia, ni siquiera en desarrollo.

**Arreglo:**
- Quitar las 21 líneas con tag `"PRUEBAS"` (y revisar si hay más fuera de ese tag) antes
  de cualquier build de producción — idealmente con una regla de Lint/ProGuard que
  elimine las llamadas a `Log.*` en release, o con un wrapper de logging que no haga
  nada en builds de release.
- Nunca pasar un objeto de respuesta/petición completo a un log (`"..." + response`) —
  si hace falta depurar, loguear campos específicos ya filtrados de datos sensibles.

---

## 0.2 [Alto] El esquema que "firma" el NIP y el id de tarjeta usa un secreto estático hardcodeado — se puede forjar sin la app

Al revisar a fondo cómo se manda el NIP a `verifyCod`/`verCvv` (clase `e5/b.java`),
aparece esto:

```java
public static String c(String nip) {
    return a(nip + "|" + System.currentTimeMillis() + "|" + Constants.APP_SHARED_SECRET);
}
public static String d(String valor, String timestamp) {
    return a(valor + "|" + timestamp + "|" + Constants.APP_SHARED_SECRET);
}
// a(texto) cifra "texto" con RSA-OAEP usando la llave pública del servidor (Constants.KEY_PUBLIC_RSA)
```

```java
// Constants.java
public static final String APP_SHARED_SECRET = "[REDACTADO — string corta hardcodeada]";
```

Esto no es exclusivo de la verificación del NIP para ver el CVV — es **el mecanismo que
envuelve casi toda la gestión de tarjetas**. Se usa `e5.b.c(...)` de la misma forma en
`CardManagementPresenter` para:

```java
blockCard(idCard)                                   → idCard envuelto con el secreto
changeNip(idCard, currentNip, newNip)                → los tres campos envueltos
recoverNip(idCard, password)                         → idCard Y la contraseña envueltos
requestAmount(idCard) / requestCancellation(idCard)  → idCard envuelto
setNip(idCard, ...)                                  → idCard envuelto
unasignCard(idCard)                                  → idCard envuelto
```

Es decir: bloquear una tarjeta, cambiar el NIP, recuperar el NIP con la contraseña de la
cuenta, pedir un monto, cancelar, fijar el NIP nuevo o desvincular una tarjeta — **todas
estas operaciones sensibles pasan por el mismo esquema envuelto con el secreto fijo**,
no solo la verificación de NIP para ver el CVV.

El problema: `APP_SHARED_SECRET` es **el mismo valor, igual en todas las instalaciones
de la app**, y queda a la vista en el código, como se demuestra aquí. Esto significa que
cualquiera puede reconstruir exactamente el mismo paquete cifrado que mandaría la app
real, para **cualquier NIP y cualquier id de tarjeta que quiera probar**, sin necesidad
de tener la app instalada ni de pasar por su interfaz — solo necesita la llave pública
del servidor (también en el código, eso sí es normal) y este secreto.

En otras palabras: si el propósito de meter este secreto ahí era que el servidor pudiera
confiar en que una petición de verificación de NIP viene de verdad de la app oficial (y
no de un script armado a mano), **ese propósito ya no se cumple**, porque el secreto que
lo sostenía está expuesto. Si el servidor usa esto como parte de su control contra
fuerza bruta de NIP (además del bloqueo temporal por intentos fallidos que menciona la
propia app en sus mensajes de error), un atacante con este secreto podría automatizar
intentos de NIP por fuera de la app, sin que el límite de intentos "normal" de la
interfaz lo frene — aunque el límite de intentos del lado del servidor (si existe, por
cuenta o por tarjeta) seguiría aplicando independientemente de este detalle, eso no se
puede verificar desde aquí.

**Lo que sí es un riesgo concreto, no solo teórico: el NIP es de 4 dígitos.**

```xml
<!-- res/layout/fragment_ver_cvv.xml -->
<EditText android:maxLength="4" android:inputType="numberPassword"/>
```

Un NIP de 4 dígitos numéricos tiene exactamente **10,000 combinaciones posibles**. Eso
es manejable siempre y cuando el único freno sea un límite de intentos del lado del
servidor — pero para que ese límite sirva de algo, el servidor necesita poder confiar en
que las peticiones de verificación realmente pasan por los controles normales (límite
por sesión, por IP, por dispositivo, etc.), y no que cualquiera pueda mandar miles de
intentos por su cuenta sin que nada además del límite de intentos lo detenga.

Con el secreto estático expuesto (arriba), un atacante no necesita usar la app en
absoluto: puede escribir un script que genere las 10,000 combinaciones de NIP, las
envuelva con el mismo secreto fijo y la llave pública del servidor (ambos ya conocidos),
y las mande una tras otra contra `cardManagement/v2/verifyCod`.

**Actualización — importante: hay que distinguir entre los dos endpoints, porque el
límite de intentos confirmado solo aplica a uno de los dos.**

`cardManagement/v2/verCvv` y `cardManagement/v2/verifyCod` son llamadas **distintas**,
manejadas por métodos distintos en el cliente (`p2.e()` para `verCvv`, `p2.f()` para
`verifyCod`), con modelos de respuesta distintos (`VerCvvApiResponse` vs `VerCvvResponse`):

- **`VerCvv`** (`VerCvvFragment.onVerCvvSuccess`): el servidor manda códigos de
  respuesta específicos (`codeResponse` 3, 4 y 5) con el mensaje "NIP incorrecto, favor
  de validar para evitar un bloqueo temporal...", y un campo de los datos de respuesta
  actúa como contador (`i6 >= 3 && i6 <= 5` dispara el mismo aviso). Aquí sí hay
  evidencia clara, en el código del cliente, de que el servidor lleva un conteo de
  intentos — y, según confirma el equipo, el límite real es de **3 intentos** antes del
  bloqueo temporal.

- **`verifyCod`** (`VerCvvFragment.onVerifyCodSuccess`): la lógica es mucho más simple —
  ```java
  if (Integer.parseInt(verCvvResponse.getData().getCodigo()) != 2) {
      onVerifyCodError(codigo + "");  // solo "código incorrecto, intente nuevamente"
  }
  ```
  **No hay ningún aviso de intentos ni mención de bloqueo en este flujo.** Eso no
  prueba que el servidor no tenga un límite ahí también — solo que, si lo tiene, no se
  ve reflejado en el cliente para este endpoint en particular, a diferencia de `VerCvv`.

Para `VerCvv`, con el límite de 3 confirmado, la probabilidad de adivinar un NIP de 4
dígitos antes del bloqueo es de 3/10,000 (0.03%) por tarjeta — riesgo bajo. Para
`verifyCod`, al no haber evidencia del lado del cliente de ningún límite, **sigue sin
poder descartarse el riesgo de fuerza bruta** tal como se describió originalmente — hay
que confirmar explícitamente con el equipo de backend si `verifyCod` tiene su propio
límite de intentos, independiente del de `VerCvv`.

**Lo que sigue siendo un problema real, aunque el riesgo de fuerza bruta esté
contenido:** el esquema del secreto fijo (punto 0.2 de arriba) sigue sin tener sentido
arquitectónicamente — un control de "esto viene de la app oficial" que cualquiera puede
forjar no es un control, aunque en este caso en particular el límite de intentos del
servidor cubra la espalda. Vale la pena corregirlo igual, porque:
- Protege otras operaciones además de `verifyCod` (bloquear tarjeta, recuperar NIP con
  contraseña, cancelar, desvincular — ver arriba), y no todas esas rutas
  necesariamente tienen el mismo tipo de contador de intentos.
- Un control de seguridad que no hace nada da una falsa sensación de que algo está
  protegido cuando en realidad el único freno real es el límite de intentos del
  backend — si ese límite cambia o tiene un bug en el futuro, no habría ninguna
  segunda capa de defensa detrás.

**Arreglo:**
- Lo más urgente y confirmable desde el cliente: nada que hacer aquí distinto a lo ya
  dicho (rediseñar el esquema de "firma", no depender de un secreto compartido).
- Pedirle al equipo de backend que confirme explícitamente que existe un límite de
  intentos fallidos de NIP por tarjeta/cuenta que no dependa de ninguna señal que venga
  del cliente (ni de este secreto, ni de un conteo que la propia app lleve) — el límite
  tiene que vivir enteramente del lado del servidor y aplicar sin importar qué tan
  "auténtica" se vea la petición entrante.
- Considerar subir el NIP a más dígitos si el negocio lo permite, como defensa adicional
  (no sustituye el límite de intentos del servidor, pero reduce el daño si algo más
  falla).

Lo demás de este punto:
- Rotar `APP_SHARED_SECRET` no resuelve el problema de fondo (el valor nuevo también
  quedaría expuesto en la siguiente versión del APK) — hay que rediseñar este control.
- Si la intención es verificar la integridad/frescura de la petición, usar algo que no
  dependa de un secreto compartido estático: Play Integrity API (ver punto 0.1, que
  tampoco está implementado), o un desafío-respuesta donde el servidor emita un nonce de
  un solo uso por sesión en vez de depender de un secreto fijo + timestamp.
- Asegurarse de que el límite de intentos fallidos de NIP se aplique **del lado del
  servidor**, por cuenta/tarjeta, de forma independiente a si la petición "parece" venir
  de la app oficial — ese es el control que de verdad previene la fuerza bruta, no el
  secreto compartido.

---

## 0.1 [Bajo-Medio / a verificar] El header "Integrity-Token" del login no parece generarse en ningún lado del código

```java
@POST("access/login")
Observable<LoginResponse> loginUser(@Header("api-key") String str,
                                     @Header("Integrity-Token") String str2,
                                     @Body LoginRequest loginRequest);
```

El nombre sugiere que debería llevar un token de atestación de integridad del
dispositivo/app (al estilo de la Play Integrity API de Google, para detectar apps
modificadas, emuladores o dispositivos rooteados antes de aceptar un login). Se buscó en
todo el código propio de la app cualquier uso de `IntegrityManager`,
`StandardIntegrityManager` o algo equivalente, y **no aparece en ningún lado** — el
header está declarado en la interfaz de Retrofit, pero no se encontró el código que
genere un valor real para él.

Esto puede significar que el valor que se manda es vacío/nulo, o que ese dato se obtiene
por una vía que no se pudo rastrear estáticamente (por ejemplo, desde un módulo nativo).
Si el servidor no está, en los hechos, exigiendo y validando un token de integridad real
en esta ruta, ese control de seguridad existe solo de nombre — cualquier cliente
(incluida una versión modificada de la app) podría iniciar sesión igual.

**Arreglo:** confirmar del lado del servidor si esta ruta realmente valida el
`Integrity-Token`; si no, implementarlo con la Play Integrity API y rechazar logins sin
un token válido y reciente.

---

## 1. [Medio-Alto] Tráfico en claro permitido por default hacia prácticamente cualquier dominio

```xml
<!-- res/xml/network_security_config.xml -->
<base-config cleartextTrafficPermitted="true">
    <trust-anchors><certificates src="system"/></trust-anchors>
</base-config>
<domain-config cleartextTrafficPermitted="false">
    <domain includeSubdomains="false">ws2.efectivale.com.mx</domain>
</domain-config>
```

y además, en el `AndroidManifest.xml`:

```xml
<application android:usesCleartextTraffic="true" ...>
```

Solo el dominio de la API principal (`ws2.efectivale.com.mx`, confirmado como el
`baseUrl` real de Retrofit) está explícitamente protegido contra tráfico sin cifrar.
**Todo lo demás —por diseño, no por descuido en un caso aislado— tiene permitido el
HTTP sin cifrar**: cualquier otro servicio que la app llegue a usar (CDNs de imágenes,
el sitio web de Efectivale para los enlaces de recuperación de contraseña, servicios de
terceros, etc.) viaja sin cifrar si el servidor responde por HTTP, interceptable por
cualquiera en la misma red.

**Arreglo:** invertir la lógica — `base-config cleartextTrafficPermitted="false"` por
defecto, y agregar excepciones puntuales solo donde de verdad se necesiten (si alguna).
Quitar `android:usesCleartextTraffic="true"` del manifest.

---

## 2. [Bajo] Un enlace de recuperación usa un dominio distinto y sin verificación de App Link

```xml
<!-- estos dos sí están bien: autoVerify + mismo dominio -->
<intent-filter android:autoVerify="true">
    <data android:host="www.efectivale.com.mx"/>
    <data android:pathPrefix="/viajesygastos/passwordNewUser"/>
</intent-filter>
<intent-filter android:autoVerify="true">
    <data android:host="www.efectivale.com.mx"/>
    <data android:pathPrefix="/viajesygastos/recoverPassword"/>
</intent-filter>

<!-- este no tiene autoVerify, y usa .com en vez de .com.mx -->
<intent-filter>
    <data android:host="www.efectivale.com"/>
    <data android:pathPrefix="/viajesygastos/newUserNIP"/>
</intent-filter>
```

Las dos primeras rutas de "nueva contraseña"/"recuperar contraseña" están bien hechas:
usan `https` con `android:autoVerify="true"`, lo que obliga a Android a verificar la
propiedad del dominio (Digital Asset Links) antes de abrir el enlace en esta app —
protegido contra que otra app se registre para el mismo enlace.

La tercera, para fijar el NIP de un usuario nuevo, **no tiene `autoVerify`** y además
apunta a `www.efectivale.com` (sin el `.mx`) — un dominio distinto al resto de la app. Al
no estar verificado, Android puede mostrarle al usuario un selector de apps en vez de
abrir esta directamente, y si algo más se registra para ese mismo host+ruta, compite por
el enlace. El impacto es menor que un hijack silencioso (el usuario vería un selector),
pero sigue siendo una inconsistencia que vale la pena corregir en un flujo que fija el
NIP de una cuenta nueva.

**Arreglo:** agregar `android:autoVerify="true"` también a esta ruta, confirmar que
`www.efectivale.com` es realmente un dominio controlado por Efectivale (o corregirlo a
`.com.mx` si fue un descuido), y configurar el archivo
`.well-known/assetlinks.json` correspondiente en ese dominio.

---

## 2.1 [Medio / a verificar] Toda la API usa `idUser` + `accessToken` como headers separados — en vez de un solo token que ya identifique al usuario

Se revisaron los 7 servicios de Retrofit (`AccessService`, `CardManagementService`,
`AdministrationService`, `MovementsService`, `ExpensesService`, `ReceiptsService`,
`LocationService`): prácticamente todos los endpoints piden `idUser` y `accessToken`
como **dos headers separados**, en vez de un solo token que ya identifique por sí mismo
de quién se trata (como un JWT o un `Authorization: Bearer`). Ejemplos, incluyendo
operaciones financieras:

```java
@GET("movements/balanceInfo")
balanceInfo(apiKey, idUser, accessToken, idCard)

@POST("administration/v2/assignAmount")   // asignar fondos a la tarjeta de un empleado
assignAmount(apiKey, idUser, accessToken, AssignAmountRequest)

@POST("administration/v2/refundAmount")   // reembolsar
refundAmount(apiKey, idUser, accessToken, RefundAmountRequest)

@POST("administration/v2/resetNip")       // resetear el NIP de la tarjeta de otra persona
resetNip(apiKey, idUser, accessToken, ResetNipRequest)

@POST("cardManagement/v2/unasignCard")
unasignCard(apiKey, idUser, accessToken, UnasignCardRequest)
```

Esto en sí mismo no es necesariamente inseguro — pero **solo si el servidor valida en
cada petición que el `accessToken` recibido fue emitido específicamente para ese
`idUser`**, y no simplemente "¿es un `accessToken` válido de alguien?". Si esa
verificación cruzada no se hace del lado del servidor, cualquier usuario autenticado
podría intentar mandar su propio `accessToken` válido junto con el `idUser` **de otra
persona** y ver si el servidor igual lo acepta — un patrón IDOR clásico, aquí con
impacto potencial sobre saldo, NIP y estatus de tarjetas de otras personas.

Lo mismo aplica, con más peso, a los endpoints de `AdministrationService`
(`assignAmount`, `refundAmount`, `changeCardStatus`, `resetNip`, `searchCard`,
`getCards`): ahí el servidor además necesita verificar que el `idUser` administrador
tiene autoridad sobre la `idCard`/empresa indicada, no solo que su sesión es válida en
general — de lo contrario, un administrador de una empresa podría operar sobre tarjetas
de otra empresa con la que no tiene relación.

No se intentó esta prueba contra el servidor real. Queda como recomendación de
verificación explícita para el equipo de backend, dado lo sensible de las operaciones
involucradas (dinero y NIPs).

---

## 2.2 [Positivo] Ver el CVV exige el NIP de la tarjeta y una capa extra de cifrado

```java
// VerCvvRequest
private String appPublicKey;     // llave pública (probablemente la del Keystore, ver punto 5)
private String nipVerify;        // el NIP de la tarjeta, obligatorio
private int versionCifrado;      // versión del esquema de cifrado usado
```

A diferencia de lo que se temía al ver un endpoint que devuelve el CVV
(`cardManagement/v2/verCvv`), la petición exige el **NIP de la tarjeta** como prueba
adicional, y usa una capa de cifrado propia (`appPublicKey`/`versionCifrado`) encima del
HTTPS normal — un diseño más cuidadoso que simplemente "si tienes sesión, ves el CVV".
Esto no elimina la necesidad de que el servidor valide bien el `idUser`/`accessToken`
del punto 2.1 para esta ruta también, pero el NIP como segundo factor es un control
real adicional.

---

## 3. [Positivo] No se encontró ningún WebView cargando contenido controlado por el atacante

Se revisaron todos los usos de `WebView`/`CustomWebView` en la app
(`WebViewGeneralFragment`, `MyCardFragment`, `LoginFragment`). En los tres casos, la URL
cargada es **fija** (recursos locales `file:///android_asset/terminos_*.html`, o enlaces
fijos de "Acerca de"/"Aviso de privacidad") — ninguno recibe una URL por parámetro externo
o de datos del servidor. A diferencia de Chedraui, aquí no hay un vector de WebView
controlable desde afuera.

---

## 4. [Positivo] "Admin"/"DataAdmin" no es un backdoor — es el modelo de cuentas corporativas

Las clases `Admin`, `DataAdmin`, `LoginAdminFragment`, `AdministratorCardsFragment`
corresponden al producto de Efectivale para empresas: una empresa designa a alguien como
administrador de su cuenta corporativa para repartir/gestionar tarjetas de su personal
(`employeeNumber`, `jobTitle`, lista de tarjetas administradas). No es un rol oculto ni
una puerta trasera — es una funcionalidad de negocio legítima, separada del login de
usuario normal, con su propia pantalla de login (`LoginAdminFragment`).

---

## 5. [Positivo] Los datos de sesión se protegen con una llave del Android Keystore

```java
KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
keyPairGenerator.initialize(new KeyPairGeneratorSpec.Builder(this).setAlias("Efectivale")...build());
keyPairGenerator.generateKeyPair();
```

La app genera y usa un par de llaves RSA respaldado por el Keystore de Android
(no extraíble del dispositivo) para proteger lo que guarda del usuario logueado — mejor
práctica que el `SharedPreferences`/`AsyncStorage` plano que se vio en varias de las
otras apps revisadas.

---

## Resumen

| # | Hallazgo | Severidad |
|---|----------|-----------|
| 0 | Logs de depuración ("PRUEBAS") escriben CVV, NIP, contraseña y token de admin en el log | **Alto** |
| 0.1 | "Integrity-Token" del login declarado pero sin generador visible en el código | Bajo-Medio (a confirmar) |
| 0.2 | Secreto estático hardcodeado usado para "firmar" el NIP/idCard — forjable sin la app | **Alto** |
| 1 | Cleartext permitido por default en casi todos los dominios | Medio-Alto |
| 2 | Enlace `newUserNIP` sin `autoVerify`, dominio distinto (`.com` vs `.com.mx`) | Bajo |
| 2.1 | `idUser`+`accessToken` como headers separados en toda la API — verificar validación cruzada en el servidor, especialmente en endpoints de administración (dinero, NIP) | Medio (a confirmar) |
| 2.2 | Ver el CVV exige el NIP de la tarjeta + cifrado propio (control positivo) | — |
| 3 | WebViews sin URL controlable por el atacante (control positivo) | — |
| 4 | "Admin" es una función de negocio legítima, no un backdoor (aclaración) | — |
| 5 | Sesión protegida con llave del Android Keystore (control positivo) | — |
