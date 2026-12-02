# Revisión de seguridad — Chedraui Tienda en línea 3.0.5 (`com.planetmedia.paymentsloyalty.chedraui`)

App React Native (Hermes está presente como librería nativa, pero el bundle que trae
este APK **no** está compilado a bytecode Hermes: `assets/index.android.bundle` es
JavaScript minificado en texto plano, `__DEV__=false`, build de producción). Eso permite
leer directamente la lógica de negocio sin ningún descompilador adicional.

Revisión estática únicamente: manifest, recursos, y grep/lectura del bundle JS. No se
hizo ninguna petición de red contra la infraestructura real de Chedraui (ni siquiera de
solo lectura) — eso lo bloqueó la política de la plataforma independientemente de la
autorización, y es lo correcto: todo lo de abajo hay que verificarlo desde dentro de la
organización, no desde aquí.

---

## 0. [Crítico — el más grave de todos] Endpoint de "eliminar cuenta" sin verificar quién la pide: cualquiera puede borrar la cuenta de cualquier usuario

Código real de la pantalla de "Eliminar cuenta" (confirmado leyendo el bundle):

```js
onPress: function () {
  return axios.get('https://www.chedraui.com.mx/').then(function (t) {
    if (t.VtexIdclientAutCookie_chedrauimx) {
      var l = decodeJWT(t.VtexIdclientAutCookie_chedrauimx.value); // NO se verifica la firma, solo se decodifica
      fetch('https://chedapimng-prod.azure-api.net/v1/vtex/bajaCliente', {
        method: 'POST',
        headers: {
          Accept: 'application/json',
          'Content-Type': 'application/json',
          'Ocp-Apim-Trace': 'true',
          vtexLogin: '[REDACTADO — clave estática de 16 caracteres, igual para todas las instalaciones]'
        },
        body: JSON.stringify({ email: l.sub })  // el email a borrar sale del propio cliente
      })
    }
  })
}
```

Dos problemas graves juntos:

1. **El endpoint se autentica con una clave estática (`vtexLogin`) igual para todas las
   instalaciones de la app**, visible en texto plano en el bundle (igual que el `AppKey`
   de VTEX del punto 1) — no es un token de sesión, no cambia por usuario ni caduca.
2. **El usuario a eliminar se identifica por el campo `email` del propio cuerpo de la
   petición, que pone el cliente**, tomado de un JWT que la app solo decodifica (lee el
   `sub`) sin verificar su firma contra nada. No se manda ningún token de sesión del
   usuario que demuestre que quien pide el borrado es dueño de esa cuenta.

Si el backend (`chedapimng-prod.azure-api.net`, Azure API Management) no hace ninguna
otra verificación por su cuenta más allá de comprobar el header `vtexLogin`, esto
significa que **cualquiera que tenga esta clave (extraíble del APK público, como aquí)
puede pedir el borrado de la cuenta de cualquier usuario sabiendo solo su correo**,
sin necesidad de su contraseña ni de ninguna sesión suya. Es una falla de autorización
a nivel de objeto (IDOR) sobre una acción destructiva e irreversible, con impacto
potencial de borrado masivo de cuentas de clientes reales.

**Arreglo (el más urgente de todo este informe):**
- El backend debe exigir el token de sesión del propio usuario autenticado (no solo el
  header `vtexLogin` compartido) para resolver **a quién borrar** — nunca confiar en un
  `email` que manda el cliente en el cuerpo de la petición.
- Revocar/rotar inmediatamente la clave `vtexLogin` usada aquí.
- Añadir confirmación adicional del lado servidor (p. ej. reenviar un correo de
  confirmación antes de ejecutar el borrado) dado lo irreversible de la acción.
- Auditar los logs de este endpoint en Azure APIM por solicitudes de baja que no
  correspondan a un patrón normal de uso (muchas peticiones seguidas, correos que no
  coinciden con sesiones activas, etc.), por si ya se ha abusado de esto.

---

## 1. [Crítico] Credenciales de administrador de VTEX (`AppKey` + `AppToken`) hardcodeadas en el bundle de JS

En `index.android.bundle`, en texto plano (valores reales **redactados a propósito en
este documento** — no se deben volver a publicar en ningún repositorio; están en el
bundle original dentro de este mismo APK, que es donde hay que rotarlos, no aquí):

```js
e.AppKey = 'vtexappkey-chedrauimxqa-REDACTADO';   // prefijo real: vtexappkey-chedrauimxqa-
e.tokenSally = '[REDACTADO — token de 128 caracteres en mayúsculas, visible en el bundle]';
```

y se usan directamente como headers de autenticación de la API admin de VTEX:

```js
headers: {
  'Content-Type': 'application/json',
  Accept: 'application/vnd.vtex.ds.v10+json',
  'x-vtex-api-appKey': t.AppKey,
  'x-vtex-api-appToken': t.tokenSally
}
```

contra `baseURL: 'https://www.chedraui.com.mx/'`, y el mismo `AppKey` se usa también para
llamar `https://chedraui.corebiz.ag/admin/api/v1/catalog/sku/getskubyean/<EAN>`.

`x-vtex-api-appKey` / `x-vtex-api-appToken` es el mecanismo de autenticación de
**servidor a servidor** de VTEX (no es un token de sesión de usuario ni rotativo). El
alcance real depende de los permisos del usuario/rol al que esté asociado este App Key
en el panel de VTEX, pero típicamente estas credenciales dan acceso a APIs de
administración (catálogo, y potencialmente pedidos, precios, inventario, clientes,
según el perfil) — no solo lectura pública de catálogo.

Al estar en el bundle de JS de la app pública (no en un backend), **cualquiera que
descargue el APK —como se hizo aquí— puede extraer este `AppKey`/`AppToken` y llamar
directamente a la API de VTEX con el nivel de acceso que tenga asociado ese App Key**,
sin pasar por la app ni por ningún backend propio de Chedraui.

El nombre `vtexappkey-chedrauimxqa-...` incluye "qa", lo que sugiere que podría ser una
clave de ambiente de pruebas — pero está compilada en un build de **producción**
(`__DEV__=false`, versionCode 472, 3.0.5) que está en distribución pública, así que si
esa cuenta QA tiene acceso a datos o entornos reales, el riesgo es el mismo.

**Arreglo (urgente):**
- Revocar/rotar este App Key en el panel de administración de VTEX de inmediato.
- Nunca llamar a la Admin API de VTEX directamente desde un cliente móvil/web público.
  Cualquier llamada que necesite `x-vtex-api-appKey`/`appToken` debe pasar por un
  backend propio (BFF) que guarde esas credenciales server-side y exponga a la app solo
  los endpoints mínimos necesarios, con su propia autenticación de usuario.
- Revisar en VTEX qué permisos tiene exactamente ese App Key y auditar sus logs de uso
  por actividad no explicable por el tráfico normal de la app.
- Aplicar el mismo tratamiento a cualquier otra integración que use esta clave (la
  llamada a `getskubyean` ya la usa para consultar SKUs por código de barras desde la
  app, función de "buscar producto escaneando").

---

## 0.1 [Medio / a verificar] Toda la autenticación pasa por rutas "`/admin/api/...`", incluida la recuperación de contraseña por código — verificar límite de intentos

Mapeando el resto de llamadas de red del bundle aparece la superficie completa de
autenticación de la app, todas contra `https://chedraui.corebiz.ag` (el mismo host
"admin" del hallazgo 1, aunque **se confirmó que estas rutas en particular usan una
instancia de axios sin el header `x-vtex-api-appKey`/`appToken` del hallazgo 1** — no se
afirma que compartan esa credencial, solo que viven en el mismo dominio admin):

```
POST /admin/api/v2/uservtex/login            { email, password }
POST /admin/api/v3/uservtex/login-code       { email }              → envía código por correo
POST /admin/api/v3/uservtex/validate-code    { email, code }        → valida el código (OTP)
PUT  /admin/api/v3/uservtex/new-password     { password }           (header ApplicationToken: Bearer <token de la validación>)
POST /admin/api/login/send-key-email         { email }
POST /admin/api/login/login-accesskey        { email, accesskey }
POST /admin/api/uservtex/login-social-network{ email, provider_oauth_code, provider_oauth }
GET  /admin/api/v3/uservtex/token            (header ApplicationToken: Bearer <token>)
PUT  /admin/api/user                         (header ApplicationToken: Bearer <token>)
```

Nada de esto es una falla confirmada por sí solo — el flujo de recuperación de
contraseña sí parece pedir un token obtenido tras validar el código, no un secreto
estático. Pero el patrón (`login-code` envía un código, `validate-code` lo verifica) es
exactamente el tipo de endpoint donde conviene confirmar, del lado del servidor, que:

- El código tiene longitud/entropía suficiente (no son 4-6 dígitos numéricos triviales).
- Hay límite de intentos por cuenta/IP en `validate-code` (si no lo hay, un código corto
  es forzable por fuerza bruta en poco tiempo).
- El código expira pronto y se invalida tras un solo uso o tras varios intentos
  fallidos.

No se intentó probar esto activamente (implicaría mandar tráfico real contra el backend
de producción), así que queda como recomendación de verificación, no como hallazgo
confirmado.

---

## 0.2 [Medio / a verificar] `GET /admin/api/uservtex/{id}` sin token de autorización — posible IDOR

En el mismo módulo de autenticación del punto 0.1, hay una llamada que no sigue el
patrón de las demás:

```js
e.getInfoWithId = function (id, store) {
  return axios.get('/admin/api/uservtex/' + id, { headers: { store: store } });
  // sin ApplicationToken, a diferencia de getUserInfo/updateUser que sí lo llevan:
};
e.getUserInfo = function (token, store) {
  return axios.get('/admin/api/v3/uservtex/token', { headers: { store: store, ApplicationToken: 'Bearer ' + token } });
};
```

`getInfoWithId` manda el `id` del usuario directo en la URL y **no manda ningún
`ApplicationToken`/Bearer**, a diferencia de todas sus funciones vecinas
(`getUserInfo`, `updateUser`, `updateUserV2`) que sí exigen un token de sesión.

**Qué datos devolvería:** no se puede saber con certeza desde el cliente (el código solo
recibe "lo que responda el servidor" sin tipar los campos), pero por comparación con las
funciones vecinas de perfil, los campos que se repiten en toda la app para el objeto de
usuario de VTEX son `email`, `document`/`documentType` (documento de identidad, p. ej.
RFC), `phone`, `gender` y nombre — es decir, datos personales del perfil, no datos
financieros ni de tarjetas/saldo (nada de eso aparece asociado a esta función).

**Matiz importante:** el identificador de la acción Redux que envuelve esta llamada
(`GET_INFO_WITH_ID`) aparece **una sola vez en todo el bundle** — donde se define. Eso
indica que **ninguna pantalla de la app la dispara realmente**; es una función
exportada que no está conectada a ningún flujo de la interfaz. Eso no quiere decir que
el endpoint no exista en el servidor (probablemente sí, alguien lo programó con un
propósito), sino que dentro de esta versión de la app nadie la usa — por lo que el único
camino realista para explotarla no es "usar la app", sino alguien leyendo el código del
APK (como se hizo aquí) y llamando directamente a esa ruta con el id de otra persona, sin
pasar por la app en absoluto.

Sigue sin confirmarse si el servidor de verdad devuelve los datos sin pedir ningún
token — eso solo lo puede probar alguien autorizado contra el backend real de Chedraui/VTEX.

---

## 0.3 Sobre "ver monedero" y "OTP del monedero" — no existe ese flujo en el código de la app

Se rastreó exactamente qué hace la pantalla "Mi monedero" en el código: **es un WebView
fijo** que carga `https://www.chedraui.com.mx/account#/monedero` — la página de "Mi
cuenta" del sitio web de VTEX, la misma que vería cualquiera entrando por el navegador
con su sesión. La app solo le inyecta JavaScript para ocultar el menú/footer y manejar
un par de botones (cerrar sesión, volver), nada relacionado con el saldo en sí.

No hay ningún endpoint propio de la app, ni ningún flujo de OTP, para ver o cambiar el
monedero/saldo — toda esa lógica (mostrar el saldo, permitir o no cambios, y cualquier
verificación como un código de un solo uso) vive **enteramente del lado del sitio web de
VTEX** (`chedraui.com.mx`), no en el APK. Buscar si se puede "ver el monedero de otro
usuario" o "forzar el OTP del monedero" significaría probar activamente el sitio web de
producción de VTEX/Chedraui, no analizar este APK — eso está fuera de lo que se puede
hacer desde aquí (ya se bloqueó antes un intento de solo-lectura contra otra
infraestructura de terceros) y, aunque se autorizó la revisión de esta app, esa
autorización no cubre el sitio web completo de un tercero (VTEX). Si quieren esa parte
revisada, hace falta que alguien con acceso autorizado a `chedraui.com.mx`/VTEX lo
pruebe directamente, idealmente en un ambiente de pruebas, no en producción.

---

## 0.4 [Medio-Alto / a verificar] `POST /admin/api/uservtex/verify` con solo el email, y su respuesta llena el estado de "usuario logueado"

```js
e.verifyUserEmail = function (email, store) {
  return axios.post('/admin/api/uservtex/verify', { email: email }, { headers: { store: store } });
};
```

Sin contraseña, sin código, sin token — solo un `email`. Lo relevante es qué hace la app
con la respuesta: en **dos reducers distintos** de Redux, el resultado de esta llamada se
guarda exactamente igual que el de un login real:

```js
case SET_USER:
case VERIFY_USER_EMAIL:
  return { ...state, user: action.payload.data };   // mismo caso que SET_USER (login)
```

Es decir, la app trata la respuesta de "verify" como si fuera la respuesta de un login
exitoso, rellenando el mismo campo `user` del estado global de la app. No se pudo
confirmar desde el cliente (no se encontró con certeza la pantalla exacta que la dispara
ni qué campos manda el servidor en la respuesta) qué tan completos son esos datos, pero
el nombre de la ruta (`/uservtex/verify`) y que comparta el mismo caso del reducer que el
login sugieren que la respuesta puede incluir datos reales del perfil de esa cuenta — no
solo un `true`/`false` de "este correo existe".

**Lo que hay que confirmar contra el backend real (no se intentó desde aquí):**
si mandar únicamente el `email` de **otra persona** a esta ruta devuelve datos de su
perfil, sin pedir ninguna prueba de que quien pregunta es dueño de ese correo, es una
fuga de datos personales sin autenticación — más grave que el punto 0.2 porque aquí sí
hay evidencia de que la respuesta se usa como si fuera información real de cuenta, no
una función sin usar.

---

## 0.5 [Bajo-Medio / a verificar] Login social: el backend debe validar el token del proveedor, no confiar en el email que manda el cliente

```js
e.loginSocial = function (email, provider_oauth_code, provider_oauth, store) {
  return axios.post('/admin/api/uservtex/login-social-network',
    { email, provider_oauth_code, provider_oauth }, { headers: { store } });
};
```

Al iniciar sesión con Google/Facebook, la app manda el código/token que le dio el
proveedor **junto con un `email` por separado**, elegido por el propio cliente. Esto es
seguro **solo si** el backend verifica ese `provider_oauth_code` directamente contra
Google/Facebook y comprueba que el correo verificado por el proveedor coincide con el
`email` del cuerpo — si el backend confía en el campo `email` tal como lo manda la app
en vez de sacarlo de la respuesta verificada del proveedor, alguien podría iniciar sesión
como cualquier correo con un código de OAuth válido de su **propia** cuenta de
Google/Facebook. No se pudo confirmar el comportamiento del servidor desde el cliente;
queda como punto a revisar por el equipo de backend.

---

## 0.6 [Medio / a verificar] Insertar/quitar artículos de una lista de compra por su id, sin token

```js
e.insertShoppingListItem = (list_id, sku_id, name, store) =>
  axios.post('/admin/api/v1/shoppinglist/item/insert',
    { shopping_list_id: list_id, sku_id, name }, { headers: { store } });

e.removeShoppingListItem = (list_id, sku_id, store) =>
  axios.post('/admin/api/v1/shoppinglist/item/remove',
    { shopping_list_id: list_id, sku_id, headers: { store } });  // (sic)
```

Igual que en los puntos 0.2/0.4: no se manda ningún `ApplicationToken`, solo el
`shopping_list_id` que decide el cliente. Si esos ids son consecutivos o adivinables, en
teoría cualquiera podría agregar o **quitar** artículos de la lista de compras/deseos de
otra persona sin ser dueño de ella — y a diferencia de 0.2/0.4 (que son de lectura), esto
es una operación que **modifica** datos de otro usuario.

Nota aparte, de calidad de código más que de seguridad: en `removeShoppingListItem` el
`headers:{store}}` quedó escrito **dentro** del objeto que se manda como cuerpo de la
petición, no como configuración real de axios — es decir, esa llamada en particular ni
siquiera manda el header `store` que sí llevan las demás. Puede ser inofensivo o puede
hacer que la operación actúe sobre la tienda por defecto equivocada; de cualquier forma
es un indicio más de que esta zona del código no se probó con el mismo cuidado que el
resto.

---

## 0.7 [Medio-Alto] "Mis pedidos": existe una versión vieja (v1) sin token junto a la versión nueva (v2) que sí lo exige — y las dos escriben en el mismo lugar

```js
// v2 — la versión correcta, con token:
e.getMyOrdersV2 = (userId, pageNumber, pageSize, token) =>
  axios.get('/oms/v2/api/user/orders/' + userId,
    { headers: { ApplicationToken: 'Bearer ' + token, pageNumber, pageSize } });

// v1 — sigue ahí, SIN token:
e.getMyOrders = (userId, store, pageNumber, pageSize) =>
  axios.get('/oms/v1/api/user/orders/' + userId + '/' + store,
    { headers: { pageNumber, pageSize } });   // sin ApplicationToken
```

Esto es el ejemplo más claro de todo el informe de un patrón que se repite: en algún
momento alguien corrigió este endpoint agregándole la exigencia de un token (`v2`), pero
**la versión vieja sin protección se quedó en el código y, presumiblemente, el servidor
todavía la atiende** (si no, no tendría sentido que la app la siga llevando). Ambas
versiones, al responder, alimentan exactamente el mismo dato en la app
(`type: MY_ORDERS`, el mismo que usa la pantalla real de "Mis pedidos") — es decir, no es
una función decorativa sin efecto: si alguien la llama, obtiene el **historial de
compras real** de ese usuario (productos comprados, probablemente domicilio de envío),
solo con el id de usuario y la tienda, sin ninguna prueba de sesión.

No se pudo determinar con certeza, solo leyendo el bundle, si la pantalla de "Mis
pedidos" en esta versión de la app todavía llama a la `v1` o ya solo usa la `v2` — pero
eso no cambia el riesgo real: **la función (y presumiblemente el endpoint en el
servidor) existe y es llamable directamente**, aunque la app ya no la use desde su
interfaz, por cualquiera que lea este mismo bundle como se hizo aquí.

**Arreglo:** si el servidor todavía acepta `GET /oms/v1/api/user/orders/{id}/{store}`
sin `ApplicationToken`, debe desactivarse (o exigir el mismo token que `v2`) de
inmediato — es historial de compras de clientes reales expuesto sin ninguna
autenticación.

Mapeando el resto del flujo de pedidos aparecen dos rutas más con el mismo problema,
para ver el **detalle de un pedido ya hecho** por su número:

```js
e.getOrder    = (orderNumber, store) => axios.get('/oms/v1/api/order/'      + orderNumber + '/' + store);
e.getOneOrder = (orderNumber)        => axios.get('/api/oms/user/orders/'  + orderNumber);
```

Ninguna manda `ApplicationToken`. A diferencia del `orderFormId` del carrito (que VTEX
genera como un identificador largo y aleatorio, difícil de adivinar), el **número de
pedido** suele ser secuencial o al menos no diseñado para ser secreto — por lo que, si el
servidor no exige sesión aquí tampoco, ver el pedido de otra persona podría ser tan
simple como probar números de pedido cercanos al propio.

---

## 0.8 [Bajo] La respuesta de crear el pago se manda al log de la app en producción

```js
e.createPayment = (t, u, s) => ... console.log(v) ...   // v = la respuesta del servidor al crear el pago
e.createPaymentV4 = (t, u, s) => ... console.log(v) ...
```

No es grave por sí solo (en un Android moderno, leer el `logcat` de otra app requiere
permisos que ya no se otorgan a apps normales), pero es una mala práctica: la respuesta
completa de crear un pago queda en el registro del sistema en una build de producción.
Si esa respuesta incluye algo sensible (id de transacción, datos parciales del método de
pago), queda expuesta a quien sí tenga acceso al dispositivo con depuración USB, o a
herramientas de diagnóstico/crash-reporting que capturen logs.

**Arreglo:** quitar los `console.log` de datos de respuesta en el código de
producción (o asegurarse de que el bundler los elimine en el build de release).

---

## 1.1 [Alto] WebView genérico sin validar origen, con `allowUniversalAccessFromFileURLs=true`, cargando URLs que vienen del catálogo/backend

Hay una pantalla reutilizable (navegada como `WebViewProduct` y también usada para
`Cart`) que recibe la URL a cargar por parámetro de navegación y la mete directo en un
`WebView` sin validar nada:

```js
var p = useRoute().params;
var [b] = useState(p?.uri);
...
<WebView
  allowUniversalAccessFromFileURLs={true}
  javaScriptEnabled={true}
  domStorageEnabled={true}
  injectedJavaScript="...manipula el DOM de la página cargada..."
  onMessage={t => console.log(t.nativeEvent.data)}
  source={{uri: b}}
  ... />
```

Quien navega a esta pantalla construye la URL así:

```js
navigate('WebViewProduct', { uri: "https://www.chedraui.com.mx/" + t.data.DetailUrl })
navigate('Cart',           { uri: "https://www.chedraui.com.mx/checkout/?orderFormId=" + H.oms.cookies + "#/cart" })
```

Es decir: la URL que se carga en este WebView con JavaScript activo depende de
`DetailUrl`, un campo que viene de la respuesta de la API del catálogo (VTEX). No hay
`originWhitelist` ni `onShouldStartLoadWithRequest` que restrinja a qué dominios puede
navegar esta pantalla (la librería `RNCWebView` sí soporta ambos, pero la app no los usa
aquí).

Combinado con el hallazgo 1 (credenciales de VTEX expuestas, que probablemente permiten
modificar datos de catálogo como `DetailUrl`), esto forma una cadena de ataque:
alguien con esas credenciales — o con acceso directo a VTEX por cualquier otra vía —
podría poner una URL propia como `DetailUrl` de un producto, y cualquier usuario que
abra ese producto cargaría esa página en un WebView con JavaScript, almacenamiento DOM,
y `allowUniversalAccessFromFileURLs=true` (que permite que contenido `file://` lea
contenido de cualquier origen, rompiendo el aislamiento habitual del navegador).
`onMessage` además reenvía lo que la página envíe por `postMessage` hacia código nativo
de la app.

**Arreglo:**
- Poner `allowUniversalAccessFromFileURLs={false}` (y `allowFileAccessFromFileURLs={false}`)
  salvo que haya una razón concreta y documentada para necesitarlo — casi nunca la hay.
- Añadir `originWhitelist` con los dominios exactos esperados (p. ej. solo
  `https://www.chedraui.com.mx/*`) y/o `onShouldStartLoadWithRequest` que rechace
  cualquier navegación fuera de esos dominios, incluidas las redirecciones dentro de la
  propia página cargada.
- Tratar `DetailUrl` (y cualquier otro campo que acabe en un `source.uri` de un WebView)
  como entrada no confiable: validar que es una URL absoluta `https://` de un dominio en
  la lista blanca antes de navegar, no solo concatenarla.
- Revisar qué hace el handler real de `onMessage` en producción (aquí solo se ve un
  `console.log`, pero puede haber más lógica en otras variantes/pantallas) y asegurarse
  de que no ejecuta acciones sensibles basándose en datos que vienen de la página cargada.

---

## 1.2 [Medio] El estado de sesión se persiste sin cifrar en el dispositivo (redux-persist)

La configuración raíz de `redux-persist` es:

```js
{ key: 'root', storage: AsyncStorage, blacklist: ['admin', 'catalog'] }
```

No hay `whitelist`: por defecto **se persiste todo excepto** los reducers `admin` y
`catalog`. Eso casi con certeza incluye el estado de sesión/usuario (token, perfil,
posiblemente datos de carrito o del programa de lealtad), guardado por `AsyncStorage` en
almacenamiento plano de la app (SQLite/archivos en el sandbox privado de la app), **sin
cifrar** con Keystore/Keychain.

En un dispositivo no rooteado, el sandbox de Android ya protege ese archivo de otras
apps, y `allowBackup="false"` evita que salga por `adb backup`. El riesgo real es en
dispositivos rooteados, con malware con privilegios, o con acceso físico/forense al
equipo: ahí el token de sesión queda disponible en texto plano sin que haga falta romper
ningún cifrado.

**Arreglo:** mover al menos el token de sesión/autenticación (y cualquier dato de pago o
del programa de lealtad) a almacenamiento cifrado respaldado por el Keystore de Android
— `react-native-keychain`, `expo-secure-store`, o el propio gestor de credenciales de
Auth0 (`Auth0.webAuth` + `CredentialsManager`, que ya usa este mecanismo si se usa el SDK
nativo) — en vez de dejarlo pasar por el `blacklist` de redux-persist, que por defecto
termina guardándolo en `AsyncStorage` sin cifrar.

---

## 2. [Medio] Redirect de login (Auth0) por esquema personalizado, no por App Link verificado

```xml
<activity android:name="com.auth0.react.RedirectActivity" android:exported="true">
    <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW"/>
        <category android:name="android.intent.category.DEFAULT"/>
        <category android:name="android.intent.category.BROWSABLE"/>
        <data android:scheme="com.chedraui.apps"
              android:host="chedraui-prod.us.auth0.com"
              android:pathPrefix="/android/com.planetmedia.paymentsloyalty.chedraui/callback"/>
    </intent-filter>
</activity>
```

El callback de login de Auth0 usa un **esquema personalizado** (`com.chedraui.apps://`),
no `https://`. `android:autoVerify="true"` no tiene efecto real aquí: la verificación de
Digital Asset Links de Android solo aplica a esquemas `http`/`https` (App Links); un
esquema personalizado puede ser declarado por cualquier otra app instalada, y Android
puede mostrarle al usuario un selector de apps para abrir ese enlace — o, en ciertas
configuraciones, dejar que otra app lo intercepte silenciosamente.

Si el flujo de login de Auth0 usa PKCE (lo normal en el SDK nativo `react-native-auth0`
en su modo por defecto), un `code` interceptado por otra app no es intercambiable por un
token sin el `code_verifier`, que no sale nunca del proceso de la app — eso mitigaría la
mayor parte del riesgo. No se pudo confirmar desde el bundle si está forzado PKCE o si
hay algún camino que use el flujo implícito (que sí sería explotable directamente).

**Arreglo:**
- Confirmar en la configuración de Auth0 / `react-native-auth0` que el flujo usado es
  Authorization Code + PKCE (no implícito).
- Migrar el callback a un **Android App Link real** (`https://chedraui-prod.us.auth0.com/android/.../callback`
  con el dominio verificado por Digital Asset Links), que es lo que recomienda Auth0
  para Android, en vez de depender del esquema personalizado.

---

## 3. [Bajo / a verificar] Reglas de la base de datos de Firebase Realtime Database

`res/values/strings.xml` expone (como es normal, es información pública de
configuración de Firebase):

```
firebase_database_url = https://chedraui-omnicanal.firebaseio.com
```

La URL en sí no es un secreto, pero si las **reglas de seguridad** de esa base de datos
permiten lectura o escritura sin autenticación, cualquiera con esta URL podría leer o
modificar datos. No se intentó acceder a ella desde aquí (ni siquiera con una lectura de
solo consulta) porque sería una acción contra infraestructura de terceros en producción,
y la política de esta plataforma la bloquea independientemente de la autorización dada
en este chat.

**Arreglo:** que el equipo de Chedraui revise directamente en la consola de Firebase las
reglas de `chedraui-omnicanal` (Realtime Database → Rules) y confirme que exigen
autenticación y limitan el acceso por usuario/ruta.

---

## 4. [Bajo] `minSdkVersion=21`

Igual que en la revisión anterior: Android 5.0 ya no recibe parches de seguridad desde
hace años. `targetSdkVersion=31` sí está razonablemente actualizado (aunque ya no es el
más reciente).

**Arreglo:** evaluar subir el mínimo soportado si la base de usuarios lo permite.

---

## 5. Contexto — endpoints reales confirmados en el bundle

```
https://chedapimng-prod.azure-api.net/v1/vtex/bajaCliente   (API Management de Azure, backend propio)
https://chedraui-prod.us.auth0.com/                          (Auth0 - login)
https://chedraui.corebiz.ag                                  (VTEX, dominio admin — ver punto 1)
https://chedraui.com.mx / https://www.chedraui.com.mx        (sitio / API pública VTEX)
https://chedrauimx.vtexassets.com                             (CDN de assets VTEX)
```

Todos por HTTPS. No hay `network_security_config.xml` propio en el APK; como
`targetSdkVersion=31`, Android ya bloquea tráfico en texto plano por defecto sin
necesidad de configurarlo aparte, así que no hay un hallazgo de cleartext aquí (a
diferencia de la app Puntada revisada antes).

---

## Resumen de prioridad

| # | Hallazgo | Severidad |
|---|----------|-----------|
| 0 | "Eliminar cuenta" sin verificar al solicitante (clave estática + email provisto por el cliente) — borrado de cuenta de cualquier usuario | **Crítico** |
| 1 | `AppKey`/`AppToken` de VTEX hardcodeados en el bundle JS | **Crítico** |
| 0.1 | Verificar límite de intentos en el código OTP de recuperación de contraseña | Medio (a confirmar) |
| 0.2 | `GET /admin/api/uservtex/{id}` sin token — posible IDOR, sin confirmar | Medio (a confirmar) |
| 0.3 | "Monedero" es un WebView al sitio de VTEX — no hay OTP propio de la app que probar | Informativo |
| 0.4 | `verify` con solo el email llena el estado de "usuario logueado" — posible fuga de perfil sin auth | Medio-Alto (a confirmar) |
| 0.5 | Login social: verificar que el backend valide el token del proveedor y no el email que manda el cliente | Bajo-Medio (a confirmar) |
| 0.6 | Insertar/quitar artículos de la lista de compra de otro usuario por id, sin token | Medio (a confirmar) |
| 0.7 | "Mis pedidos"/detalle de pedido (v1, `getOrder`, `getOneOrder`) sin token, junto a la v2 que sí lo exige | **Medio-Alto** |
| 0.8 | Respuesta de crear el pago mandada al log en producción (`console.log`) | Bajo |
| 1.1 | WebView sin validar origen + `allowUniversalAccessFromFileURLs=true`, URL desde el catálogo | Alto |
| 1.2 | Sesión/usuario persistido sin cifrar vía redux-persist/AsyncStorage | Medio |
| 2 | Callback de Auth0 por esquema personalizado, no App Link | Medio |
| 3 | Reglas de Firebase Realtime Database sin verificar | Bajo (a confirmar) |
| 4 | `minSdkVersion` antiguo | Bajo |
