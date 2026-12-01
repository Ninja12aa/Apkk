# Hallazgos de seguridad — Pakar Zapaterías v1.2.20

Basado en ingeniería inversa de `base.apk` (jadx). Todo lo aquí descrito se obtuvo
leyendo el código decompilado; no se hicieron peticiones contra el servidor de
producción.

---

## 1. [Crítico] Autorización rota — el servidor no puede distinguir usuarios por el JWT

**Dónde:** todos los `*Service.java` (`AccessService`, `UserService`, `BagService`,
`ProductService`, `ListProductsService`, `CollectionService`,
`PurchaseRegistrationService`, `NotificationService`, `StoresService`).

Cada uno define:
```java
private final String authHeader() {
    return "Bearer " + Util.INSTANCE.createJwt(Strings.user_logo);
}
```
`Strings.user_logo` es una **constante fija**, igual en todas las instalaciones de
la app, no el id del usuario que inició sesión. Es decir: el `Authorization: Bearer`
que manda la app **no identifica a la persona**, solo demuestra "soy una copia de
la app" (y ni eso, porque la clave para firmarlo está expuesta, ver #2).

**Consecuencia:** si el backend usa el `idCliente` / `idOrden` que manda el propio
cliente en la query string para decidir de quién son los datos (patrón típico en
web services con este estilo de URLs), entonces el control de acceso real es
"¿conoces el ID?", no "¿eres tú ese usuario?". Con el mismo JWT fijo cualquiera
podría, cambiando solo el parámetro:

| Endpoint | Lo que permitiría a otra persona |
|---|---|
| `cliente/eliminaCliente?idCliente=X` (**DELETE**) | Borrar la cuenta de cualquier `idCliente` |
| `cliente/obtieneDirecciones` / `cliente/obtieneFavoritos` | Leer direcciones/favoritos de otro cliente |
| `pedido/historial` / `pedido/historialDetalle` | Ver el historial de compras de otro cliente |
| `registroVenta/detalleVentaApp` / `actualizaValoracion` | Ver o modificar el detalle/valoración de pedidos ajenos |
| `cliente/generales` | Leer datos personales de otro cliente |
| `loyalty/clientesGenerales`, `historialPuntos` | Ver puntos de lealtad de otro cliente |
| `socioToken/guardar`, `notificacion/getAll` | Secuestrar o leer las notificaciones de otro usuario — ver detalle en el hallazgo #1c |

**Hay que confirmar en el backend** si realmente no valida que el `idCliente`/`idOrden`
de la URL corresponda al usuario autenticado. Si es así, esto es un **IDOR /
Broken Object Level Authorization** de alcance total sobre datos de clientes y
pedidos. Es la causa raíz que hace explotable el hallazgo #2.

**Recomendación:** el JWT debe emitirlo el servidor tras un login real, con el
`sub` = id real del usuario autenticado, y **cada endpoint debe verificar en el
backend** que el recurso solicitado (`idCliente`, `idOrden`, etc.) pertenece al
`sub` del token — nunca confiar en el id que manda el cliente.

---

## 1c. [Alto — parte de la familia IDOR del #1] Secuestro y lectura de notificaciones de otro usuario

Dos endpoints de notificaciones heredan el mismo problema de fondo del
hallazgo #1 (nada ata el `idCliente`/`idSocio` de la petición al usuario
real detrás del JWT), con consecuencias concretas y fáciles de explicar:

**a) Secuestrar las notificaciones push de otra persona.**
`AccessService.setTokenNotification()` manda este body, **con todos los
campos controlados por el cliente**, incluido a quién pertenecen
(`idSocio`):
```java
// dto/NotificationTokenDTO.java
NotificationTokenDTO(fecha, idAplicativo, idOrigen, idSocio, token)
```
```http
POST ZapateriasPakarWS/socioToken/guardar
{"idSocio": "<id de la víctima>", "token": "<el token FCM del dispositivo del atacante>",
 "fecha": "...", "idAplicativo": 1, "idOrigen": 1}
```
Si el backend guarda un solo token activo por `idSocio` (patrón habitual),
el resultado es que **la víctima deja de recibir sus notificaciones push
y el atacante empieza a recibirlas en su lugar** (estatus de pedidos,
promociones, lo que sea que la app notifique) — secuestro y negación de
servicio al mismo tiempo. Si el backend permite varios tokens por
`idSocio`, el atacante simplemente empieza a recibir copia de todo,
sin que la víctima note nada.

**b) Leer el historial de notificaciones de cualquier cliente.**
```java
// services/NotificationService.java
endPoint(httpRequestBuilder, EndpointsURL.NOTIFICACIONES_GETALL);
UtilsKt.parameter(httpRequestBuilder, "idCliente", str);   // cualquier id
```
```http
GET ZapateriasPakarWS/notificacion/getAll?idCliente=<cualquiera>&p=1&n=50
```

**Recomendación:** igual que el hallazgo #1 — el backend debe derivar el
`idCliente`/`idSocio` del usuario autenticado (una vez arreglada la
identidad real en el JWT), nunca confiar en el que manda el cliente en
estos dos endpoints.

---

## 1b. [Crítico — requiere confirmación en backend] Posible bypass total de login con la bandera `apiLogin`

**Dónde:** `viewmodel/LoginViewModel$registerUser$1.java` + `dto/UserRegistrationDTO.java`
+ `AccessService.login()`.

Justo después de que un usuario se registra, la app **no reutiliza la
contraseña real que el usuario acaba de escribir** para iniciar sesión.
En vez de eso, hace una llamada aparte a `acceso/login` con esto:

```java
// justo después de un registro exitoso:
LoginViewModel.login(new UserRegistrationDTO(
    /* nombre   */ "",
    /* apellido */ "",
    /* password */ "apiLogin",          // <- literal, siempre el mismo string
    /* correo   */ userDTO.getCorreo(), // el correo del usuario recién registrado
    /* telefono */ null,
    /* codigoPostal */ null,
    /* fechaNacimiento */ null,
    /* apiLogin */ true                 // <- bandera que, aparentemente, le dice
                                         //    al backend "no hay contraseña real,
                                         //    confía en el correo"
));
```

Esto se manda como body JSON a `POST ZapateriasPakarWS/acceso/login`
—el **mismo endpoint** del login normal— y el cliente **no manda ningún
token de Google ni ninguna prueba de identidad real**, solo el correo en
texto plano y esta bandera.

**Lo que esto implica, si se confirma en el backend:** que
`acceso/login` tiene una ruta especial donde, si `apiLogin == true`
(y/o `password == "apiLogin"`), **el servidor omite la verificación de
contraseña** y autentica directamente por correo. Si no hay nada más que
ate esa llamada a la sesión de registro que acaba de ocurrir (por ejemplo,
un token de un solo uso emitido por el propio backend al registrar, en vez
de una bandera fija conocida por cualquiera que descompile la app), entonces
**cualquiera podría iniciar sesión como cualquier usuario YA EXISTENTE
solo sabiendo su correo**, sin contraseña, sin pasar por Google, llamando
directamente:

```http
POST /ZapateriasPakarWS/acceso/login
Authorization: Bearer <JWT del hallazgo #2>
Content-Type: application/json

{"nombre":"","apellido":"","password":"apiLogin","correo":"victima@correo.com",
 "telefono":null,"codigoPostal":null,"fechaNacimiento":null,"apiLogin":true}
```

**Esto no se puede confirmar leyendo solo el cliente** — depende por
completo de qué validación (si alguna) hace el backend cuando ve
`apiLogin:true`. Es la pregunta más urgente de todo este informe para el
equipo de backend: *"¿qué verifica `acceso/login` cuando `apiLogin` es
`true`, además de la bandera y el correo?"* Si la respuesta es "nada más",
es un bypass de autenticación total y debe corregirse de inmediato.

**Recomendación:** nunca aceptar un login sin verificación de contraseña
basado en una bandera que el cliente controla. Si el objetivo es
auto-login tras registro, el backend debe emitir un token de un solo uso,
de corta duración, atado a esa sesión de registro específica (no un
booleano fijo + el correo), o simplemente devolver la sesión ya autenticada
en la propia respuesta de `acceso/registro`, sin necesitar una segunda
llamada a `login`.

---

## 2. [Crítico] Clave de firma del JWT embebida en el cliente

Ya reportado antes (ver `docs/API_ENDPOINTS.md` y el PoC enviado por archivo).
`Util.createJwt()` firma con una clave HMAC-SHA256 hardcodeada en el APK. Combinado
con el hallazgo #1, cualquiera puede generar un token "válido" sin pasar por
`acceso/login`, porque ese token nunca prueba identidad real de todas formas.

---

## 2b. [Crítico — requiere confirmación en backend] El precio de cada producto se manda en `addBag`, no se vuelve a calcular en el servidor

**Dónde:** `screens/ProductScreenKt.java` + `dto/BagDTO.java` + `services/BagService.java`.

Al agregar un producto al carrito, la app construye el `BagDTO` así:
```java
BagDTO bagDTO = new BagDTO(
    idUser, null, null, codigoVariante, llave, talla, titulo, url, tipo,
    cantidad,
    tallaSeleccionada.getPrecio(),         // <- precio normal, lo manda el cliente
    tallaSeleccionada.getPrecioOferta(),   // <- precio de oferta, lo manda el cliente
    Strings.accion_add, 0, 0, null, null, null, 245766, null);
```
y lo envía tal cual en el body JSON de:
```
POST ZapateriasPakarWS/pedido/agregaAlCarrito       (ADD_BOLSA)
POST ZapateriasPakarWS/pedidosTienda/agregaAlCarrito (ADD_BOLSA_TIENDA)
POST ZapateriasPakarWS/pedido/carritoTem            (COMPRAR_AHORA)
POST ZapateriasPakarWS/pedidosTienda/carritoTem     (COMPRAR_AHORA_TIENDA)
```

Es verdad que `tallaSeleccionada.getPrecio()` viene originalmente de una
respuesta del servidor (`GEN_PRODUCTO` / `PRODUCTO_TALLAS`) y el usuario no
lo edita a mano en ninguna pantalla — pero ese valor **viaja de vuelta al
servidor dentro del body de `addBag`**, y como no hay certificate pinning
(hallazgo #6), **cualquiera que intercepte esa petición puede cambiar
`precio`/`prefioOferta` antes de que llegue al servidor**, exactamente
igual que con el `importe` de Santander (hallazgo #3), pero un paso antes.

**Por qué es más grave que el hallazgo #3 si se confirma:** el hallazgo #3
solo afecta al método de pago Santander. Este, si el backend usa el
`precio` que vino en `agregaAlCarrito` para calcular el total del pedido
(en vez de volver a consultar su propio catálogo de productos por
`codigoVariante`/`llave` al momento de armar el carrito o de confirmar la
compra), **afecta a TODOS los métodos de pago, incluyendo contra entrega**
— ahí no hay ni siquiera una pasarela de por medio que pudiera detectar un
monto anómalo; el pedido simplemente se registraría y se entregaría al
precio manipulado.

**No se puede confirmar leyendo solo el cliente** — es la misma pregunta de
fondo que el hallazgo #3, pero para el carrito en general: *¿el backend
recalcula el precio de cada línea del pedido contra su catálogo al agregar
al carrito y/o al confirmar la compra, o confía en el `precio` que vino en
el body de `agregaAlCarrito`?*

**Recomendación:** que `pedido/agregaAlCarrito` (y las variantes de tienda)
ignoren `precio`/`prefioOferta` si vienen del cliente, y los recalculen
siempre consultando el catálogo real por `codigoVariante`/`llave` en el
servidor — igual que se recomienda para el hallazgo #3.

**Por qué "contra entrega" es la ruta más fácil de probar esto:** el flujo
de pago en efectivo (`registroVenta/contraEntrega`, hallazgo visto en
`BagRepository.confirmOrder`) **solo manda el `idOrden`**, sin ningún dato
de pago ni pasarela de por medio:
```java
// BagService.confirmOrder()
endPoint(httpRequestBuilder, EndpointsURL.CONFIRMA_PEDIDO);
UtilsKt.parameter(httpRequestBuilder, "idOrden", str);
httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
```
Si el precio ya quedó mal guardado desde `agregaAlCarrito`, confirmar un
pedido contra entrega con ese precio manipulado **no pasa por ningún
filtro adicional** (a diferencia de Santander, que al menos pasa por un
proveedor de pago externo que podría -o no- detectar algo raro). Es la
prueba de concepto más simple y la más urgente de descartar.

---

## 3. [Crítico] El monto a cobrar por Santander lo calcula y lo manda el cliente

**Dónde:** `screens/PaymentMethodScreenKt.java` (lambda del flujo de pago) +
`BagService.getLinkSantander()` + `dto/PaymentSantanderDTO.java`.

```java
// el total sale del DataStore local (lo que ya tenía guardado el teléfono)
double doubleValue = totalBag2.doubleValue();
if (Intrinsics.areEqual(this.$typeSend, Strings.lb_domicilio) && doubleValue < 500.0d) {
    doubleValue += 70.0d;               // envío, recalculado también en el cliente
}
this.$bagViewModel.getLinkSantander(this.$navigationViewModel,
    new PaymentSantanderDTO(this.$idOrder, doubleValue));   // <- importe lo pone el cliente
```
```java
// PaymentSantanderDTO.kt
data class PaymentSantanderDTO(val referencia: String, val importe: Double)
```
```java
// BagService.kt — se manda tal cual en el body de PaymentsWS/santander/generaZp
public final Object getLinkSantander(PaymentSantanderDTO dto, ...) { ... POST ... }
```

**Comparación con las otras 4 pasarelas (todas en `BagService.java`) — y aquí está
la prueba de que es un error, no un diseño intencional:**

| Pasarela | Qué manda el cliente | ¿Manda el monto? |
|---|---|---|
| Mercado Pago | `idOrden`, `idDireccion` | **No** — el servidor calcula el monto a partir del pedido |
| PayPal | `idOrden` | **No** |
| Aplazo | `cartId`, `nuevo`, `idDireccion` | **No** |
| Kueski | `idOrden`, `nuevo`, `idDireccion` | **No** |
| **Santander** | `referencia` (=idOrden), **`importe`** | **Sí** ⚠️ |

Las otras cuatro integraciones de pago hacen lo correcto: solo mandan el id del
pedido y es el backend quien calcula cuánto cobrar. Santander es la única que
recibe el monto directo del cliente.

**Riesgo:** si el backend reenvía ese `importe` a Santander para generar el
cargo (en vez de ignorarlo y recalcularlo desde el pedido real en base de
datos), cualquiera que intercepte o modifique esa petición —con un proxy tipo
Burp/mitmproxy, trivial además porque no hay certificate pinning (ver #6)—
puede pagar lo que quiera por un pedido, incluyendo $0.01. Es el tipo de falla
que en programas de bug bounty de e-commerce casi siempre se paga como
crítica ("payment amount tampering").

**Recomendación:** quitar `importe` del `PaymentSantanderDTO` que manda el
cliente; el backend debe calcular el monto a cobrar a partir del `idOrden`
exactamente igual que ya hace para Mercado Pago/PayPal/Aplazo/Kueski.

---

## 3b. [Crítico] `MainActivity` exportada abre cualquier URL externa en el WebView — explotable localmente sin red

**Dónde:** `AndroidManifest.xml` (`MainActivity ... android:exported="true"`) +
`MainActivity.java` + `utils/NavigationEventHandler.java` + `AppKt.java`.

```java
// MainActivity.onCreate() — lee extras de CUALQUIER Intent que abra la Activity
String string = extras.getString("actividad");
String string2 = extras.getString("url");
if (string != null) {
    NavigationEventHandler.INSTANCE.setNavigateTo(string);
    NavigationEventHandler.INSTANCE.setUrl(string2);   // sin validar dominio
}
```
```java
// AppKt$App$4$1 — navega directo al WebView con esa URL, sin whitelist
NavController.navigate(this.$navController, new WebView(url2));
```

El mismo par de extras (`actividad`, `url`) también los pone
`FirebaseNotificationService.onMessageReceived()` al abrir `MainActivity` desde
una notificación push — pero el punto importante es que **no hace falta
Firebase para disparar esto**. Como `MainActivity` está `exported="true"`,
**cualquier otra app instalada en el mismo teléfono** puede abrirla
directamente con esos extras, sin pasar por notificaciones ni por la red:

```java
Intent i = new Intent();
i.setClassName("com.grupopakar.zapateriaspakarapp",
               "com.grupopakar.zapateriaspakarapp.MainActivity");
i.putExtra("actividad", "web_view");
i.putExtra("url", "https://sitio-falso-del-atacante.com/login-pakar");
startActivity(i);
```

La app Pakar abre entonces su propio WebView mostrando esa página —el
usuario la ve como parte de la app legítima (mismo ícono, misma ventana, sin
barra de direcciones).

**Riesgo:** phishing dentro de la app (pantalla de login o de pago falsa que
imita a la real), y combinado con el hallazgo #7 (WebView con JavaScript +
acceso a archivos locales), también lectura de archivos locales vía esa
página controlada por el atacante. A diferencia de casi todos los demás
hallazgos de este informe, **este no requiere interceptar tráfico ni ningún
bug en el backend** — se dispara 100% en el dispositivo, con una app
maliciosa simple y sin permisos especiales.

**Recomendación:** validar en `MainActivity.onCreate()` que la `url` recibida
pertenezca a una lista blanca de dominios propios (`grupopakar.com.mx`,
`scpakarmx.com`, dominios de las pasarelas de pago) antes de navegar al
WebView, y no confiar en extras de un `Intent` externo sin verificar su
origen.

---

## 4. [Alto] Contraseñas y tokens de recuperación viajan en la URL (query string), no en el body

**Dónde:** `UserService.java`

```java
// cambio de contraseña: passOld y passNew van como parámetros de la URL
public final Object changeUserPassword(...) {
    endPoint(httpRequestBuilder, EndpointsURL.CAMBIO_PASS);
    UtilsKt.parameter(httpRequestBuilder, "passOld", str);
    UtilsKt.parameter(httpRequestBuilder, "passNew", str2);
    UtilsKt.parameter(httpRequestBuilder, "idSocio", str3);
    httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());   // GET
}

// recuperación: el correo va como parámetro "c"
public final Object recoverPassword(...) {
    UtilsKt.parameter(httpRequestBuilder, "c", str);
    httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
}

// validación de recuperación: token + correo + LA CONTRASEÑA NUEVA van en la URL
public final Object validateRecoveryPass(...) {
    UtilsKt.parameter(httpRequestBuilder, "token", str);
    UtilsKt.parameter(httpRequestBuilder, "correo", str2);
    UtilsKt.parameter(httpRequestBuilder, "password", str3);   // la contraseña que el usuario está fijando
    httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
}
```

Es decir: en el flujo completo de "olvidé mi contraseña", **la nueva
contraseña que el usuario escribe termina en la URL de un `GET`**, junto con
el token de recuperación y el correo — los tres datos más sensibles de ese
flujo, todos en la query string.

También `devolucion/correo` (`sendEmailDev`) manda correo, teléfono e id de
pedido como parámetros de URL.

**Riesgo:** aunque viaje por HTTPS, una URL completa (con query string) suele
quedar registrada en logs de acceso del servidor, de proxies/CDN intermedios,
en el historial de algunos clientes HTTP, y se filtra vía la cabecera `Referer`
si en algún punto esa página carga un recurso externo. Contraseñas y tokens de
recuperación de contraseña no deberían ir nunca en la URL.

**Recomendación:** mover `CAMBIO_PASS`, `RECUPERA_PASS` y `VALIDATE_RECUPERA_PASS`
a `POST` con el valor en el body JSON, y rotar cualquier token de recuperación
que haya quedado en logs.

---

## 5. [Alto] Tráfico en texto plano permitido a nivel de toda la app

**Dónde:** `AndroidManifest.xml`
```xml
<application ... android:usesCleartextTraffic="true" ...>
```
No hay `network_security_config.xml` que restrinja esto a dominios concretos.
Todos los endpoints de la app usan `https://`, pero esta bandera deja la puerta
abierta a que **cualquier** librería (SDKs de terceros, WebView, trackers) pueda
hacer peticiones HTTP sin que el sistema las bloquee, y facilita ataques de
downgrade si algo fuerza una conexión HTTP.

**Recomendación:** quitar `usesCleartextTraffic` (o ponerlo en `false`) y, si
algo específico lo necesita, permitirlo solo para ese dominio vía
`network_security_config.xml`.

---

## 6. [Medio] Sin certificate pinning

**Dónde:** `utils/KtorClient.java` — el cliente Ktor solo instala `HttpTimeout`
y `ContentNegotiation`; no hay configuración de pinning de certificado/clave
pública para `apps.grupopakar.com.mx` ni para `app.scpakarmx.com` (Santander).

**Riesgo:** en un dispositivo con una CA maliciosa instalada (perfil de MDM
corporativo comprometido, proxy intermedio, usuario que instaló un certificado
root no confiable), el tráfico —incluyendo login y datos de pago— podría ser
interceptado sin que la app lo detecte. Es también lo que hace trivial explotar
el hallazgo #3 (basta un proxy de intercepción, sin romper TLS a nivel de red).

**Recomendación:** agregar pinning (Ktor soporta certificate pinning vía el
engine OkHttp) especialmente para el endpoint de pagos Santander.

---

## 7. [Medio] WebView de pagos con JavaScript + acceso a archivos locales habilitado

**Dónde:** `ui/components/PaymentWebViewKt.java`
```java
webSettings.setJavaScriptEnabled(true);
androidWebSettings.setDomStorageEnabled(true);
androidWebSettings.setAllowFileAccess(true);   // acceso a file:// desde JS
```
Se usa para cargar las pasarelas de pago (Santander, MercadoPago, PayPal,
Aplazo, Kueski). Si por el hallazgo #5 (cleartext permitido) o cualquier otro
vector llegara a cargarse una página no confiable dentro de este WebView, la
combinación JS + `allowFileAccess` amplía el daño posible (lectura de archivos
locales vía JavaScript).

**Recomendación:** desactivar `setAllowFileAccess` si no se usa para nada
(normalmente no se necesita en un flujo de pago), y restringir la navegación
del WebView solo a los dominios esperados de cada pasarela.

---

## 7b. [Medio] La "sesión" local es solo un `idCliente` en texto plano, sin ninguna prueba

**Dónde:** `models/UserModel.java` + `utils/DataStoreManager.java`.

```java
public final class UserModel {
    private static String token = "";     // UUID de invitado (hallazgo ya documentado)
    private static String idUser = "";    // <- esto es el idCliente real una vez logueado
    ...
}
```

Una vez que el usuario inicia sesión, lo único que la app guarda y usa en
**todas** las pantallas (`HomeScreenKt`, `BagScreenKt`, `FavoritesScreenKt`,
`ProductScreenKt`, etc., vía `UserModel.INSTANCE.getToken()`/`getIdUser()`)
es ese `idCliente` en texto plano dentro del DataStore local (sin cifrar,
ver hallazgo #8). No hay ningún token de sesión criptográfico que pruebe
que esa persona inició sesión legítimamente — el "login" de la app, en la
práctica, es "¿tienes guardado un `idCliente` válido?", y cada petición al
backend solo repite ese mismo valor como parámetro (`idCliente=...`).

**Relación con el hallazgo #1:** esto no es un bug nuevo independiente,
sino la confirmación de que, del lado del cliente, **no hay ninguna capa
extra de seguridad por encima del `idCliente` plano**. Si esos IDs son
secuenciales o fáciles de adivinar (no lo pude confirmar sin una cuenta de
prueba — es una pregunta para el backend), cualquiera con acceso físico o
con herramientas de depuración al teléfono (o directamente llamando a la
API, por el hallazgo #1) podría "convertirse" en otro cliente simplemente
cambiando ese valor, sin pasar por login en ningún momento.

**Recomendación:** no depende solo de arreglar el #1 — el cliente debería
guardar un token de sesión opaco que el servidor emita y pueda revocar
(no el `idCliente` mismo), y ese token —no el id— debería ser lo que se
manda en cada petición autenticada.

---

## 8. [Bajo-Medio] `allowBackup="true"`

**Dónde:** `AndroidManifest.xml`
```xml
android:allowBackup="true"
```
Permite extraer los datos privados de la app (incluido el DataStore con
información de sesión/carrito, `DataStoreManager.java`) vía `adb backup` en
dispositivos con depuración USB habilitada, o backups en la nube del
fabricante, sin necesidad de root.

**Recomendación:** `android:allowBackup="false"`, o usar
`android:fullBackupContent` para excluir explícitamente el DataStore.

---

## 9. [Bajo] Código de pruebas (androidx.test) embebido y exportado en el build de release

**Dónde:** `AndroidManifest.xml`
```xml
<activity android:name="androidx.test.core.app.InstrumentationActivityInvoker$BootstrapActivity" android:exported="true"/>
<activity android:name="androidx.test.core.app.InstrumentationActivityInvoker$EmptyActivity" android:exported="true"/>
<activity android:name="androidx.test.core.app.InstrumentationActivityInvoker$EmptyFloatingActivity" android:exported="true"/>
```
Son clases de la librería de testing de Android, no deberían llegar al APK de
producción. No son explotables por sí solas, pero amplían la superficie de
ataque innecesariamente y revelan que el build de release incluye
dependencias de test (probablemente por una configuración de Gradle que no
separa `androidTestImplementation` correctamente).

**Recomendación:** revisar el `build.gradle` para que las dependencias de test
no terminen en el artefacto de `release`.

---

## 9c. [Medio] Sin ninguna protección contra una copia modificada de la app (repackaging, root, Frida)

**Evidencia:** se buscó en todo el código cualquiera de las defensas
estándar de "resiliencia" (categoría MASVS-RESILIENCE de OWASP) y no
aparece ninguna:
- Sin Play Integrity API / SafetyNet Attestation.
- Sin detección de root (RootBeer u otra).
- Sin detección de depurador o de Frida conectado.
- Sin verificación de la propia firma/huella del APK en tiempo de
  ejecución.
- Prácticamente sin ofuscación (#9b).

**Qué permite esto, en concreto:**
1. **Repackaging:** cualquiera puede tomar el APK, modificarlo (quitar
   validaciones, inyectar código, cambiar el ícono/nombre) y volver a
   firmarlo con su propia clave para redistribuirlo fuera de Google Play
   (tiendas alternativas, un link directo), y la app nunca se da cuenta de
   que ya no es la original — sigue hablando con el backend real, así que
   a simple vista parece legítima.
2. **Dispositivos rooteados / Frida:** sin detección de root ni de
   instrumentación en tiempo de ejecución, cualquiera con esas
   herramientas puede interceptar o alterar la lógica de la app mientras
   corre (hookear funciones, cambiar valores en memoria), sin que la app
   oponga ninguna resistencia.
3. **No requiere root ni modificar el APK:** el hallazgo #3b
   (`MainActivity` exportada) ya demuestra que otra app instalada en el
   mismo teléfono puede alterar su comportamiento desde afuera sin tocar
   el binario.

**Lo que NO permite:** nadie puede modificar la app ya publicada en Google
Play ni forzar una actualización falsa bajo el mismo paquete
(`com.grupopakar.zapateriaspakarapp`) sin comprometer la cuenta de
desarrollador — eso es un problema de gestión de cuenta, no del código. En
un dispositivo sin root, el sandboxing de Android también impide que otra
app toque directamente los archivos de esta.

**Recomendación:** agregar Play Integrity API (reemplazo oficial de
SafetyNet) para que el backend pueda rechazar peticiones que no vengan de
una copia genuina y no alterada de la app corriendo en un dispositivo no
comprometido, y activar R8/ProGuard (#9b) para subir el costo de analizar
y modificar el binario.

---

## 9b. [Bajo] Sin ofuscación/minificación del código (R8/ProGuard desactivado o inefectivo)

**Evidencia:** todo este análisis fue posible porque, al descompilar
`base.apk` con jadx, las clases, métodos y variables de la app
(`EndpointsURL`, `Util.createJwt`, `UserService.changeUserPassword`,
`PaymentSantanderDTO`, etc.) **se recuperan con sus nombres originales**, sin
ningún renombrado tipo `a.b.c()`. Esto no es, por sí solo, una
vulnerabilidad, pero es la razón por la que fue tan sencillo encontrar los
hallazgos 1-3b: con el código minificado/ofuscado, la clave HMAC, los nombres
de parámetros sensibles y la lógica de autorización habrían sido mucho más
difíciles de localizar.

**Recomendación:** activar `minifyEnabled true` / R8 en modo release (ya
viene con Android Gradle Plugin) para el build de Google Play. No sustituye
arreglar los hallazgos de fondo, pero sube el costo de hacer lo mismo que
hicimos aquí.

**Revisión de librerías nativas (`.so`):** se revisaron los 4 binarios
nativos del split `arm64_v8a` (`libbarhopper_v3.so` de ML Kit, más utilidades
de CameraX/DataStore/Compose) — son librerías propietarias de Google sin
código propio de la app, y no se encontraron secretos propios embebidos ahí.

---

## 10. [Informativo] Clave de Google API embebida en el APK

Encontrada en `resources.arsc` (recurso `google_api_key` / Firebase):
una clave tipo `AIzaSy...`. Es **normal** que esté en el APK (todo proyecto
Firebase/Google la embebe así), pero solo es segura si en Google Cloud
Console está **restringida** por nombre de paquete + huella SHA-1 de firma, y
limitada a las APIs que realmente usa la app (Maps/Firebase). No se intentó
usar la clave contra ninguna API de Google desde aquí.

**Recomendación:** confirmar en Google Cloud Console que esa clave tiene
restricciones de aplicación (Android) y de API habilitadas; si está sin
restricciones, cualquiera que la extraiga del APK podría usarla para consumir
cuota/facturación de otras APIs de Google a nombre del proyecto.

---

## 11c. [Bajo — riesgo latente] `UserRegistrationDTO.toString()` incluye la contraseña en texto plano

**Dónde:** `dto/UserRegistrationDTO.java`.

```java
public String toString() {
    return "UserRegistrationDTO(nombre=" + this.nombre + ", apellido=" + this.apellido
        + ", password=" + this.password + ", correo=" + this.correo + ...;
}
```

Es el `toString()` que Kotlin genera automáticamente para una `data class`
cuando no se sobreescribe a mano: imprime **todos** los campos, incluida
la contraseña en texto plano. Hoy no encontré ningún punto del código que
llame a este `toString()` y lo mande a un log, a Crashlytics ni a ningún
reporte de errores (la app no usa Crashlytics), así que no es una fuga
activa confirmada — pero es un riesgo latente: basta con que en el futuro
alguien agregue un `Log.d(...)`, una excepción que incluya el objeto, o un
SDK de monitoreo de crashes que capture el estado de la pantalla, para que
la contraseña del usuario quede en logs del dispositivo o en un servicio
de terceros sin que nadie lo note.

**Recomendación:** sobreescribir `toString()` para excluir `password` (o
anotar el campo para que el serializador/generador no lo incluya), igual
en cualquier otro DTO que cargue credenciales o datos sensibles.

**Sobre la UI:** verifiqué también cómo se oculta la contraseña en
pantalla (`ui/components/ComponentsKt.InputTxOutline`) — usa
`PasswordVisualTransformation()` y un ícono de mostrar/ocultar normal.
Esa parte está bien implementada, no hay nada visible ahí.

---

## 11b. [Informativo] `sanitizeInputText` no es un filtro de seguridad, solo normaliza texto

**Dónde:** `utils/Util.java`, método `sanitizeInputText()`.

El nombre sugiere que limpia entradas de usuario por seguridad, pero solo
convierte caracteres Unicode "estilizados" (negrita/cursiva matemática
usada para esquivar filtros de palabras, ej. 𝐇𝐨𝐥𝐚 → Hola) a su
equivalente ASCII normal — no es una defensa contra inyección, XSS ni
nada similar. No es grave por sí solo, solo una aclaración para que nadie
en el equipo asuma que ese método protege contra inyecciones: la
validación real de lo que el usuario escribe (campo `input` de
`questions/ask`, textos de reseñas/devoluciones, etc.) tiene que vivir en
el backend.

---

## 11. [Informativo] PII en parámetros de URL

Varios endpoints mandan correo, teléfono, CP o nombre como query params en
`GET` (`getColony?cp=`, `devolucion/correo?correo=&telefono=`, etc.). No es tan
grave como las contraseñas (#4), pero súmalo al mismo esfuerzo de mover datos
sensibles del query string al body cuando el método lo permita.

---

## Resumen priorizado

| # | Severidad | Hallazgo | Esfuerzo de arreglo |
|---|---|---|---|
| 1 | Crítico | JWT no identifica al usuario real → posible IDOR total (requiere confirmar en backend) | Alto (rediseño de auth) |
| 1b | Crítico (requiere confirmar) | Bandera `apiLogin` podría permitir iniciar sesión como cualquier usuario solo con su correo | Medio (quitar el bypass, usar token de un solo uso) |
| 1c | Alto | Secuestro/lectura de notificaciones de otro usuario (`socioToken/guardar`, `notificacion/getAll`) | Medio (mismo arreglo que #1: validar identidad real en backend) |
| 2b | Crítico (requiere confirmar) | `precio`/`prefioOferta` del carrito los manda el cliente en `agregaAlCarrito` → tampering de precio en CUALQUIER método de pago, incluido contra entrega (la ruta más fácil de probar, sin pasarela de por medio) | Bajo (que el servidor recalcule el precio por producto en vez de confiar en el del body) |
| 7b | Medio | La sesión local es solo un `idCliente` en texto plano, sin token de sesión real | Alto (requiere que el backend emita y valide tokens de sesión reales) |
| 2 | Crítico | Clave HMAC del JWT hardcodeada en el cliente | Medio (mover emisión al backend + rotar clave) |
| 3 | Crítico | Monto a cobrar por Santander lo pone el cliente (`importe`) | Bajo (que el backend lo calcule, como ya hace con las otras 4 pasarelas) |
| 3b | Crítico | `MainActivity` exportada abre URL externa en el WebView — explotable sin red | Bajo (whitelist de dominios al navegar) |
| 4 | Alto | Password/tokens de recuperación (incluida la contraseña nueva) en query string | Bajo (cambiar GET→POST) |
| 5 | Alto | Cleartext traffic permitido globalmente | Bajo (quitar flag / NSC) |
| 6 | Medio | Sin certificate pinning | Medio |
| 7 | Medio | WebView de pago con JS + file access | Bajo |
| 8 | Bajo-Medio | `allowBackup=true` | Trivial |
| 9c | Medio | Sin Play Integrity/root-detection/anti-Frida → la app no detecta si corre modificada, rooteada o instrumentada | Medio (agregar Play Integrity API) |
| 9 | Bajo | Clases de test en release | Bajo |
| 10 | Info | Clave de Google API — verificar restricciones | Bajo (solo verificar) |
| 11 | Info | PII en query strings | Bajo |

Los hallazgos 1, 2 y 3 son los más urgentes:
- **1 y 2** juntos sugieren que el control de acceso de la API depende de
  información que el propio cliente controla, no de una autenticación real
  verificada en servidor.
- **3** es independiente de los anteriores y afecta directamente el dinero:
  si el backend confía en el `importe` que manda la app para la pasarela
  Santander, es una vía directa de fraude de pago. Se corrige solo en el
  backend, sin tocar la app (las otras 4 pasarelas ya muestran el patrón
  correcto a copiar).
