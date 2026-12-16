# Flujo de carrito y pago

Continuación de [08-login-tokens.md](08-login-tokens.md). Extraído de `ItemHome/ProductosSearch/DetalleProducto/q.java`, `ItemCarrito/FormasDePago/*`, `ItemCarrito/CheckOut/*` y las firmas de `Services/a.java`. Solo análisis estático.

Todas las llamadas de esta sección van contra la API OCC de SAP Commerce (Hybris, ver [03-backends.md](03-backends.md)), con cabecera `Authorization: Bearer {access_token}` del flujo de login.

## Agregar al carrito

Lógica en `DetalleProducto/q.java` (pantalla de detalle de producto):

1. `POST users/{userId}/carts` — crea un carrito si el usuario no tiene uno abierto.
2. `GET users/{userId}/carts?fields=FULL` — recupera los carritos del usuario (para obtener/confirmar `cartId`).
3. `POST users/{userId}/carts/{cartId}/entries` — body `code` (SKU), `qty`, `pickupStore`; agrega la línea. Responde `CartModification` (puede traer ajuste de cantidad si no hay stock suficiente).
4. Si no hay stock disponible: `GET .../stores?location=&latitude=&longitude=&pageSize=200&fields=FULL` — busca tiendas cercanas con el producto, para la pantalla de "no disponible cerca de ti".

Otros endpoints del carrito usados en pantallas posteriores (cupones, Easy Buy, direcciones): `PATCH/DELETE .../entries/{entryNumber}`, `POST/DELETE .../vouchers`, `POST/DELETE .../loyalty`, `PUT .../addresses/delivery`, `PATCH .../easybuy`.

## Checkout y pago

El flujo varía según el medio de pago elegido, pero comparte esta base:

1. `GET users/{userId}/carts/{cartId}` — carrito con totales.
2. `GET .../carts/{cartId}/deliverymodes` + `PUT .../carts/{cartId}/deliverymode` — lista y fija el método de envío/entrega.
3. `GET .../carts/{cartId}/availablePayments` — medios de pago disponibles para ese carrito.

### Asociar el pago (según medio elegido)

| Medio | Endpoints |
|---|---|
| Tarjeta (Adyen) | `POST v71/sessions` → `POST v71/paymentMethods` → `PUT/POST .../carts/{cartId}/paymentdetails` |
| PayPal | `POST .../carts/{cartId}/paypal`, `GET/POST .../paypalAgreements`, `.../paypalReference` |
| PayPal Plus | `GET .../carts/{cartId}/paypalPlus` |
| PayU | `POST .../carts/{cartId}/paymentdetails/payu`, `GET payupaymenttypes` |
| Depósito bancario | `POST .../carts/{cartId}/bankDeposit` (body `codeBank`) |
| Fintoc (transferencia) | `POST .../carts/{cartId}/select-fintoc` → `GET .../fintoc-info` → `POST .../confirm-fintoc-order` |
| Aplazo | `POST .../carts/{cartId}/select-aplazo`, `.../aplazo` |
| Wallet propio | `POST .../carts/{idCarrito}/wallet-pay` |
| Antad (efectivo en tienda) | `POST .../carts/{cartId}/paymentdetails/antad` |

### Crear la orden (según medio)

| Medio | Endpoint |
|---|---|
| Genérico (tarjeta, con `securityCode`) | `POST users/{userId}/orders` |
| PayPal | `POST .../orders/placeOrderPaypal` |
| PayPal Plus | `POST .../orders/placeOrderPaypalPlus` |
| PayU | `POST .../orders/payu` |
| Depósito bancario | `POST .../orders/placeOrderBankDeposit` |
| Fintoc | `POST .../orders/placeorder-fintoc` |
| Aplazo | `POST .../orders/placeorder-aplazo` |
| Wallet | `POST .../orders/place-order-wallet-payment` |
| Antad | `POST .../orders/placeOrderAntad` |
| PayPal Reference | `POST .../orders/paypalReference` |

### Confirmación

`GET users/{userId}/orders/{code}` — recupera la orden creada; alimenta la pantalla "Compra exitosa" y el historial de pedidos (`ItemPerfil/Pedidos`).

## Hallazgo de seguridad: credencial de Adyen embebida

En `ItemCarrito/FormasDePago/FormasDePagoActivity.java`, la llamada a `POST v71/sessions` (creación de sesión de pago con Adyen, usada en el flujo de Google Pay) incluye una cadena embebida con el formato de una **API key de Adyen** (prefijo `AQE...`), no de un *client key* público.

Las API keys de Adyen están pensadas para usarse **solo desde el servidor**: con ellas se pueden autorizar y consultar pagos directamente contra la cuenta del comercio. Si el valor embebido es una API key activa (no un client key renombrado), es un hallazgo más serio que los client secrets OAuth de [08-login-tokens.md](08-login-tokens.md): cualquiera que decompile la app podría extraerla y usarla contra la cuenta de Adyen de Petco. No se reproduce el valor en este documento por tratarse de una credencial potencialmente activa.

**Recomendación**: confirmar si es una API key o un client key de Adyen; si es API key, rotarla y mover la creación de la sesión de pago al backend, exponiendo a la app solo el client key público.

## Resumen del riesgo (carrito y pago)
- Flujo de carrito/checkout estándar de Hybris, sin anomalías evidentes más allá de la cantidad de medios de pago soportados.
- Credencial de Adyen embebida en el cliente con formato de API key, no de client key (ver arriba).
- Pendiente de verificar: si el `securityCode` (CVV) de tarjeta viaja en el `POST users/{userId}/orders` en texto plano sobre TLS o si se tokeniza antes (vía Adyen) — el código muestra ambos caminos (tokenización con Adyen para Google Pay, y un campo `securityCode` directo en el endpoint genérico de orden).

## Corrección y detalle a partir de una captura real (HAR)

### Elegir sucursal (pickupStore)

No hay un endpoint dedicado a "elegir tienda": la selección pasa por el mismo endpoint que consulta existencias:

```
GET products/{productCode}/stock?location=&latitude={lat}&longitude={lon}&pageSize=200&fields=FULL
```

La respuesta trae `stores: [{name, displayName, geoPoint, formattedDistance, stockInfo, ...}]`, ordenado por cercanía. La app muestra esa lista; el campo `name` de la tienda elegida (p. ej. `"7138"`) es el valor que luego se manda como `pickupStore` en `POST .../carts/{cartId}/entries`.

### Agregar al carrito (confirmado)

```
GET  users/{email}/carts?fields=FULL                         -> obtiene cartId existente
POST users/{email}/carts/current/validate?fields=FULL         -> valida el carrito (sin cambios -> {"cartModifications":[]})
GET  users/{email}/carts/{cartId}                              -> detalle
POST users/{email}/carts/{cartId}/entries                      -> body: code, qty, pickupStore
```

### Pago (confirmado y ampliado)

```
GET  users/{email}/carts/{cartId}/availablePayments?fields=FULL&salesApp=AppAndroid_{versionCode}
     -> {"paymentMethod":[{"code":"1","name":"card"},{"code":"2","name":"paypal"},
         {"code":"14","name":"aplazo"},{"code":"15","name":"fintoc"},{"code":"6","name":"antad"},
         {"code":"8","name":"bankDepositr"},{"code":"9","name":"payu"}]}
```

En la sesión capturada el usuario probó dos caminos:

- **PayPal**: `POST users/{email}/carts/{cartId}/paypal` (body `fields=FULL`) devuelve una URL de aprobación de PayPal (`urlPaypal`) — no se completó.
- **Tarjeta guardada** (el que se usó):
  ```
  GET users/{email}/paymentdetails?saved=true&fields=FULL   -> lista de tarjetas guardadas (id, bin enmascarado, vigencia, dirección de facturación)
  PUT users/{email}/carts/{cartId}/paymentdetails?paymentDetailsId={id}  -> asocia esa tarjeta al carrito
  POST users/{email}/orders   -> body: cartId, fields=FULL, securityCode, salesApp=AppAndroid_{versionCode}
  ```

**Resultado real observado**: la creación de la orden devolvió `HTTP 400`:
```json
{"errors":[{"message":"Pago bloqueado por Decision Manager para el carrito {cartId}","type":"PaymentAuthorizationError"}]}
```
Es el motor antifraude (Decision Manager, de Adyen) rechazando la autorización del lado del servidor. Confirma que **sí existe una capa de control de fraude server-side** independiente del cliente — un intento de automatizar compras (como el PoC de esta carpeta) puede toparse con este bloqueo incluso con credenciales y tarjeta válidas.

### Flujo "¿tiene método de pago? -> paga / no paga"

Con esta captura, la condición real y útil no es si `availablePayments` trae tipos soportados (casi siempre los trae todos), sino si el usuario **tiene una tarjeta guardada lista para usar** en `GET paymentdetails?saved=true`. El PoC `poc/petco_flow_real.py` usa esa respuesta para decidir la rama.
