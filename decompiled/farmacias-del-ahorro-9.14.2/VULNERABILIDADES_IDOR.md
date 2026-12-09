# Vulnerabilidades IDOR / BOLA (candidatas) — Farmacias del Ahorro 9.14.2

**App:** Farmacias del Ahorro (`mx.com.fahorro2`)
**Tipo de app:** híbrida — host nativo Android/Kotlin + motor **Flutter** (lógica de negocio en Dart, compilada AOT en `lib/arm64-v8a/libapp.so`).
**Fuente:** cadenas de texto (literales GraphQL) extraídas directamente del binario `libapp.so` mediante escaneo de regiones imprimibles — no se decompiló el bytecode Dart AOT a código fuente (eso requeriría herramientas adicionales tipo Blutter/Ghidra con el plugin de Dart).
**API:** GraphQL — `https://fdafastapiprod.omni.pro/graphql` (prod) / `https://fdafastapi.omni.pro/graphql` (staging), y un segundo endpoint GraphQL de Magento/Adobe Commerce en `https://mcprod.fahorro.com.mx/graphql`.
**CWE:** CWE-639 (Authorization Bypass Through User-Controlled Key) / CWE-862 (Missing Authorization) — familia IDOR/BOLA.

## Metodología y limitación general — MÁS LIMITADA que en análisis previos

A diferencia de Spin by OXXO (donde se decompiló JavaScript legible con la lógica completa de armado de cada petición) o Chapur (Java/Kotlin decompilado por jadx), aquí **solo se recuperaron las plantillas de texto de las queries/mutations GraphQL tal como quedaron en la tabla de constantes del binario Dart compilado**. Esto significa:

- **Sí sabemos** qué nombre de operación GraphQL existe, qué parámetros declara (`cardId`, `id`, `userId`, `folio`, etc.) y que ese parámetro se interpola directamente en el cuerpo de la query (no es un campo fijo).
- **No sabemos**, desde esta evidencia, **de dónde saca el cliente el valor** de ese parámetro en cada caso (podría, en algunos casos, ser siempre el ID del usuario autenticado, calculado del lado del cliente de forma segura) ni si el backend valida la propiedad del recurso.
- Por lo tanto, cada hallazgo de este documento es un **candidato a IDOR basado en la forma de la API**, con un nivel de certeza menor al de los documentos de Spin/Chapur. Se requiere tráfico real (HAR) y, idealmente, pruebas autorizadas con dos cuentas distintas para confirmar cualquiera de estos puntos.

El denominador común: son operaciones **"get/update/delete by ID"** sobre un recurso (tarjeta, pedido, carrito, dirección, notificación, cita médica, método de pago guardado) donde el identificador viaja como parámetro explícito del cliente — el patrón de riesgo típico de IDOR cuando el servidor solo valida "¿hay un token de sesión válido?" en vez de "¿este recurso pertenece al dueño del token?".

---

## 1. Saldo/estado del Monedero del Ahorro por `cardId` (riesgo alto) — CONFIRMADO CON TRÁFICO REAL

> **Corrección (2026-12-09):** el campo `getBalanceCard` de más abajo (ahora §1-bis) resultó ser de una ruta distinta/obsoleta — nunca se confirmó en tráfico real y el propio backend lo rechazó al probarlo (`"Cannot query field 'getBalanceCard' on type 'Mutation'"`). **El campo que la app realmente usa es `getMonederoCardStatus`**, confirmado con un HAR capturado en vivo (HTTP Toolkit) contra la versión 9.25.0 de la app.

**Endpoint real:** `GET https://www.fahorro.com/graphql` (GraphQL de Magento/Adobe Commerce — no el host "AppServer" `omni.pro` que se había asumido antes). Es una **query**, no una mutation.

```graphql
query {
  __typename
  getMonederoCardStatus(
    cardId: "<numero_de_tarjeta>"
    store_details: { pos: "android <version_app>", employee: "<id_dispositivo>" }
  ) {
    __typename
    transaction_id
    card
    card_balance
    card_balance_detail1
    card_balance_detail2
    operation_date
    error_id
    message
  }
}
```

Headers observados en la petición real: `authorization: Bearer <JWT>`, `app-token: <64 hex, distinto en cada request>`, `cookie: PHPSESSID=...`, `store: app`, `x-appversion`. El parámetro `cardId` es, en efecto, el número completo de la tarjeta Monedero.

**Matiz importante sobre `app-token` (nuevo, no visto en el análisis estático):** su valor rota en cada petición dentro de la misma sesión, y en el binario aparece junto a un fragmento de texto `", buildSignature: "` — indicio de que es el resultado de una función de firma por petición, no una API key estática. **Esto puede o no estar atado al `cardId` consultado**, y eso es justamente lo que falta confirmar:

- Si al reusar el mismo `Authorization`/`app-token`/`cookie` de una sesión propia pero cambiando solo `cardId` a otra tarjeta de prueba el backend **sí responde con esos datos** → `app-token` NO protege contra IDOR, el hallazgo queda confirmado en su totalidad.
- Si el backend **rechaza** la petición (error de firma/autorización) → `app-token` probablemente ata la firma al `cardId`, mitigando (parcial o totalmente) este vector específico.

Ver `poc_balance_monedero.py` en esta misma carpeta para el script de prueba.

---

## 1-bis. `getBalanceCard` (campo histórico — NO confirmado, probablemente de otra ruta/obsoleto)

```graphql
mutation {
  getBalanceCard(input: {
     card: "<numero_de_tarjeta>"
  })
}
```

Esta era la hipótesis original basada solo en el string literal encontrado en el binario de la 9.14.2. Al probarla contra el backend real, el servidor respondió que el campo no existe (`Cannot query field 'getBalanceCard' on type 'Mutation'`/`'Query'` según el host). Se mantiene aquí solo como registro de que el análisis estático por sí solo puede llevar a un nombre de campo incorrecto — el hallazgo real y confirmado es el de la sección 1.

---

## 2. Historial y transacciones del Monedero por `cardId` (riesgo alto) — mismo patrón, parcialmente confirmado

```graphql
query{
  getMonederoCardRecords(
        cardId: "<cardId>",
        store_details: { pos: "...", employee: "..." }
  ) { rule rule_description article_sku quantity_missing expire unclaimed_parts }
}
```

Confirmado en el mismo HAR: existe, usa el mismo esquema de parámetros que `getMonederoCardStatus` (`cardId` + `store_details`), y el mismo `app-token` rotativo. En la sesión capturada devolvió una lista vacía (`[]`) — no indica si está o no protegido contra otro `cardId`, solo que para ese usuario no había registros. `getMonederoTransactions` (mencionado en el análisis estático original) no apareció en este HAR — su nombre real sigue sin confirmar, puede tener el mismo destino que `getBalanceCard`.

Complementa el hallazgo de `getMonederoCustomerInfo` (confirmado en el mismo HAR, vía `GET https://www.fahorro.com/graphql`) que devuelve nombre completo + fecha de nacimiento + número de tarjeta del titular — si además los registros/transacciones son accesibles por `cardId` sin atarlos a la sesión, la combinación expone perfil completo + movimientos financieros de terceros.

---

## 3. Métodos de pago guardados (Adyen) por `shopperReference` (riesgo alto)

```graphql
mutation {
  getCards(inputData: { shopperReference: "<shopperReference>" })
}
mutation {
  disableCard(inputData: { shopperReference: "<shopperReference>" })
}
```

`shopperReference` es el identificador que Adyen usa para agrupar las tarjetas guardadas de un cliente. Si este valor no es un secreto de alta entropía atado estrictamente a la sesión (p. ej. si es derivable del `customer_id` interno, que suele ser un entero secuencial), un atacante podría:
- **Listar** las tarjetas de pago guardadas (`getCards`) de otro cliente.
- **Deshabilitar** (`disableCard`) los métodos de pago guardados de otro cliente — sabotaje directo sin necesidad de ver datos sensibles.

Este es el hallazgo de mayor impacto potencial del documento: no es solo lectura, es una **acción destructiva** sobre un recurso de pago de un tercero.

---

## 4. PDF de pedido por `order_number` (riesgo medio-alto)

```graphql
mutation {
 generateOrderPdf(order_number: "<order_number>")
}
```

Si `order_number` es secuencial o tiene un formato predecible (común en plataformas e-commerce tipo Magento/Adobe Commerce, que ya sabemos que usa esta app), un atacante podría generar/descargar el **PDF del pedido de otro cliente** — expone nombre, dirección de envío, productos comprados, forma de pago usada y totales.

---

## 5. Acceso y clonación de carrito por `cart_id` (riesgo medio)

```graphql
query {
  cart(cart_id: "<cart_id>") ...
}
mutation {
  cloneCart(input: { old_cart_id: "<cart_id>" })
}
```

La mayoría de las mutaciones de carrito (`addProductsToCart`, `applyCouponToCart`, `setPaymentMethodOnCart`, `removeItemFromCart`, `placeOrder`, etc. — ver lista completa abajo) reciben `cart_id` como parámetro plano. Si ese ID no está atado server-side a la sesión del cliente que lo creó, un atacante podría leer, modificar ítems, aplicar su propio cupón, cambiar el método de envío/pago, o incluso **completar la compra (`placeOrder`) de un carrito ajeno**. `cloneCart` agrava esto al permitir clonar el carrito de otro usuario hacia uno propio con `old_cart_id`.

---

## 6. Citas médicas/laboratorio por `folio` (riesgo medio-alto — datos de salud)

```graphql
query{
  getLaboratoryAppointment(folio: "<folio>")
}
mutation {
  confirmAppointment(input: { folio: "<folio>" })
}
mutation {
  rescheduleLabAppointment(input: { folio: "<folio>" })
}
mutation {
  confirmConsultingRoomAppointment(input: { folio: "<folio>" })
}
```

Estas operaciones gestionan citas de laboratorio/consultorio (servicios de salud que Farmacias del Ahorro ofrece en tienda) usando un `folio` como único identificador. Si el folio es corto/secuencial (como suelen ser los folios de citas en sistemas de este tipo), un atacante podría **ver, confirmar o reprogramar la cita médica de otra persona** — es un dato de categoría especial (salud) bajo la LFPDPPP, por lo que el impacto regulatorio es mayor que el de un dato puramente comercial.

---

## 7. Notificaciones push por `idUser`/`userId` (riesgo medio)

```graphql
query {
  getPushNotificationByUser(idUser: "<idUser>")
}
mutation {
  deleteNotificationByUserV2(userId: "<userId>")
}
mutation {
  deleteNotificationV2(id: "<notificationId>")
}
```

Permitiría leer el historial de notificaciones push de otro usuario (`idUser`) — que suele incluir resúmenes de pedidos, promos, recordatorios de citas — o borrar las notificaciones de otro usuario (`deleteNotificationByUserV2`) o una notificación específica por su propio ID sin verificar al dueño (`deleteNotificationV2`).

---

## 8. Direcciones guardadas por `id` (riesgo medio)

```graphql
mutation {
  deleteCustomerAddress(id: <id>)
}
```

Eliminar una dirección guardada por ID plano — sabotaje potencial (borrar la dirección de envío de otro cliente) si el ID no está validado contra el dueño.

---

## 9. Gestión de cuenta genérica por `id` de usuario (riesgo alto — a confirmar con prioridad)

```graphql
mutation {
  userAppManager(
    user: { id: "<userId>" ... }
  )
}
```

Esta mutation aparece dos veces en el binario con la misma forma (`user: { id: "..." }`), lo que sugiere que es una operación "genérica" de actualización de datos de cuenta. Es la que más urge confirmar con tráfico real: si permite modificar campos del perfil (nombre, correo, teléfono) de **cualquier `id` de usuario** en vez de forzar siempre el ID de la sesión, sería una vulnerabilidad de account takeover, no solo de exposición de datos.

---

## 10. Suscripciones recurrentes (AWS SARP2) por `profile_id` (riesgo medio)

```graphql
mutation {
  awSarp2ProfileChangeStatus(profile_id: <profile_id>)
}
mutation {
  awSarp2ProfileChangeNextPaymentDate(profile_id: <profile_id>)
}
```

Gestiona "pedidos programados"/suscripciones recurrentes. Permitiría activar/desactivar o cambiar la fecha de cobro de la suscripción recurrente de otro cliente por `profile_id` plano — impacto: manipular cuándo/si se le cobra a un tercero.

---

## 11. Búsqueda de pedidos con `scope: GLOBAL` (riesgo medio — requiere verificación específica)

```graphql
query {
  customer {
    orders(
      scope: GLOBAL
      filter: { number: { eq: "<order_number>" } }
    ) ...
  }
}
```

Esta es la más intrigante: la query está anidada bajo `customer { ... }` (lo normal en Magento/Adobe Commerce es que `customer.orders` solo devuelva pedidos del cliente autenticado), **pero** el `scope: GLOBAL` es inusual — en el esquema estándar de Adobe Commerce, `scope` normalmente se refiere a ámbito de tienda/sitio (multi-sitio), no a "buscar en todos los clientes". Aun así, vale la pena confirmar con tráfico real si, pasando el `order_number` de otro cliente, el campo `customer.orders` efectivamente lo devuelve (lo que indicaría que el filtro por número de orden no se cruza con el ID del cliente autenticado del lado del servidor).

---

## Lista completa de operaciones GraphQL con parámetro de identificador plano (para referencia/priorización futura)

Encontradas en el binario pero no analizadas en detalle arriba — podrían ser candidatas adicionales si se confirma que el identificador no está atado a la sesión:

- `addWishlistItemsToCart(wishlistId: ...)` / `removeProductsFromWishlist(wishlistId: ...)` / `deleteWishlist(wishlistId: ...)`
- `bookAppointment(input: { cartId: "..." })` / `bookConsultingRoomAppointment(...)`
- `paypalAddAdditionalInfo(id: "...")`
- `getCards`/`disableCard` (Adyen, ver §3)
- `setCartPreCheckoutData(input: { cart_id: "..." })`, `setShippingMethodsOnCart`, `removeStoreCreditFromCart`, `removeAllItemsFromCart`, `removeCouponFromCart`, `getCouponsToCart`, `updateCartItems`, `getCartProductRewards`, `confirmOrderPayment` — todas por `cart_id` plano, mismo patrón que §5.

---

---

## 6. Flujo OTP (`createOTP`/`validateOTP`) — débil atadura a sesión + posible fuerza bruta (riesgo medio-alto, NO confirmado)

**Hallazgo del 2026-12-09**, a raíz de que el usuario reportó que el login de una versión más reciente (9.26.1) ahora pide OTP. El flujo `createOTP`/`validateOTP` confirmado en los strings de 9.14.2 está diseñado para aplicar saldo del Monedero/crédito de tienda **en el carrito** ("MDA" = Monedero de Ahorro, ver `OTPDialogMDAState`, `errorApplyStoreCredits`), no para el login en sí — pero el patrón de la API es idéntico al típico de un OTP de login, y las mismas debilidades de diseño aplicarían si el backend reutiliza este mecanismo para el nuevo login OTP (no confirmado, requiere HAR de la versión 9.26.1).

```graphql
mutation($cart_id: String!) {
  createOTP(input: { cart_id: $cart_id }) {
    success
    otp_id
    message
    email
    cellphone
  }
}

mutation ($otp: String!, $otp_id: String!, $cart_id: String!) {
  validateOTP(input: {
    cart_id: $cart_id,
    otp: $otp,
    otp_id: $otp_id
  }) {
    success
    message
    token
  }
}
```

**Por qué es candidato a vulnerabilidad:**

- `cart_id`, `otp_id` y `otp` viajan como parámetros libres controlados por el cliente. No hay evidencia (ni en los strings, que sí capturarían UI de countdown/reintentos si existiera del lado del cliente) de un mecanismo de *cooldown* para reenvío o de bloqueo tras varios intentos fallidos — búsqueda de `throttle`, `resend`, `cooldown`, `attempt`, `lock` en el binario no encontró nada asociado a OTP. Esto no prueba que el backend no limite intentos (es lógica de servidor, invisible desde el cliente), pero sí que **la app no implementa ninguna restricción propia** — toda la defensa, si existe, depende exclusivamente del backend. CWE-307 (Improper Restriction of Excessive Authentication Attempts).
- Si el código OTP es numérico de 4-6 dígitos (patrón típico) y no hay límite de intentos por `otp_id` en el servidor, es vulnerable a fuerza bruta directa.
- `createOTP` devuelve `email` y `cellphone` en la respuesta — si estos vienen completos (no enmascarados tipo `***@***.com`) y el `cart_id` no está correctamente atado a la sesión del solicitante, cualquiera que adivine/enumere un `cart_id` ajeno podría: (a) forzar el envío de un OTP al correo/celular de otra persona (spam/CWE-799), y (b) recibir de regreso su email/celular parcial o completo como información de reconocimiento (CWE-200).
- Si el nuevo login-OTP de 9.26.1 reutiliza este mismo patrón de diseño (identificador de sesión/intento controlado por el cliente, sin atadura visible más allá del token de sesión), el riesgo se traslada directamente a la autenticación: un atacante con sesión válida pero que intercepte o adivine el `otp_id`/`otp` de otra sesión de login podría potencialmente completar el login de otra cuenta.

**Estado:** no confirmado con tráfico real — es un candidato basado en el diseño de la API de checkout, extrapolado como hipótesis de riesgo para el nuevo flujo de login OTP. Se necesita un HAR de 9.26.1 capturando el login completo para verificar: (1) si reutiliza `createOTP`/`validateOTP` o es una operación nueva, (2) longitud/formato del código, (3) si tras varios `validateOTP` fallidos el servidor responde distinto (bloqueo) o sigue aceptando intentos indefinidamente.

---

## Recomendación de verificación (en orden de prioridad)

1. **`getCards`/`disableCard` por `shopperReference`** y **`userAppManager` por `id`** — mayor impacto potencial (sabotaje de métodos de pago, account takeover). Priorizar captura de tráfico real para confirmar si el servidor ata el parámetro a la sesión.
2. **`getBalanceCard`/`getMonederoCardStatus`/`getMonederoCardRecords`/`getMonederoTransactions`** — exposición financiera directa (saldo, movimientos) del Monedero del Ahorro.
3. **Citas de laboratorio por `folio`** — dato de categoría especial (salud).
4. El resto (carritos, direcciones, notificaciones, pedidos) — impacto medio, pero volumen alto de endpoints con el mismo patrón, indicando que el equipo de backend probablemente usa un enfoque uniforme de autorización (bueno o malo) en toda la capa GraphQL — si se confirma la falla en uno, es razonable sospechar que se repite en varios.

Para cualquiera de estos puntos, el siguiente paso real es capturar un HAR de la app en uso normal (como se hizo con Chapur) para ver los headers de autenticación exactos que acompañan cada mutation/query, y — solo con autorización explícita y usando cuentas de prueba propias — verificar si cambiar el identificador por el de otra cuenta de prueba devuelve datos o permite la acción.
