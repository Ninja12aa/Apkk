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

## 1. Saldo de Monedero del Ahorro por número de tarjeta (riesgo alto)

```graphql
mutation {
  getBalanceCard(input: {
     card: "<numero_de_tarjeta>"
  })
}
```

El parámetro se llama literalmente `card`, no `cardId` ni un identificador interno — sugiere que es el **número impreso/escaneado de la tarjeta Monedero**. Si el backend solo exige sesión válida (sin validar que esa tarjeta esté asociada al cliente autenticado), cualquier cuenta logueada podría consultar el saldo de **cualquier tarjeta Monedero del Ahorro** conociendo o adivinando su número — igual que el hallazgo #1 de Spin by OXXO (vinculación de tarjeta física por número).

---

## 2. Estado, historial y transacciones del Monedero por `cardId` (riesgo alto)

```graphql
query{
  getMonederoCardStatus(
        cardId: "<cardId>"
  ) ...
}
query{
  getMonederoCardRecords(
        cardId: "<cardId>"
  ) ...
}
{
  getMonederoTransactions(
        cardId: "<cardId>"
  ) ...
}
```

Las tres reciben `cardId` como parámetro directo. Si `cardId` es el mismo número de tarjeta (16 dígitos, con estructura de BIN predecible) o un ID interno secuencial/no-aleatorio, un atacante autenticado podría leer el **estado, historial de movimientos y transacciones** del Monedero de otro cliente. Complementa el hallazgo de `getMonederoCustomerInfo` (ya documentado aparte) que devuelve nombre completo + fecha de nacimiento + número de tarjeta del titular — si además las transacciones son accesibles por `cardId`, la combinación expone perfil completo + movimientos financieros de terceros.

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

## Recomendación de verificación (en orden de prioridad)

1. **`getCards`/`disableCard` por `shopperReference`** y **`userAppManager` por `id`** — mayor impacto potencial (sabotaje de métodos de pago, account takeover). Priorizar captura de tráfico real para confirmar si el servidor ata el parámetro a la sesión.
2. **`getBalanceCard`/`getMonederoCardStatus`/`getMonederoCardRecords`/`getMonederoTransactions`** — exposición financiera directa (saldo, movimientos) del Monedero del Ahorro.
3. **Citas de laboratorio por `folio`** — dato de categoría especial (salud).
4. El resto (carritos, direcciones, notificaciones, pedidos) — impacto medio, pero volumen alto de endpoints con el mismo patrón, indicando que el equipo de backend probablemente usa un enfoque uniforme de autorización (bueno o malo) en toda la capa GraphQL — si se confirma la falla en uno, es razonable sospechar que se repite en varios.

Para cualquiera de estos puntos, el siguiente paso real es capturar un HAR de la app en uso normal (como se hizo con Chapur) para ver los headers de autenticación exactos que acompañan cada mutation/query, y — solo con autorización explícita y usando cuentas de prueba propias — verificar si cambiar el identificador por el de otra cuenta de prueba devuelve datos o permite la acción.
