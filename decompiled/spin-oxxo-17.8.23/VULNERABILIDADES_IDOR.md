# Vulnerabilidades IDOR / BOLA — Spin by OXXO 17.8.23

**App:** Spin by OXXO (`com.pagopopmobile`)
**Fuente:** `assets/index.android.bundle` (Hermes), decompilado a `index.decompiled.js`
**CWE:** CWE-639 (Authorization Bypass Through User-Controlled Key) / CWE-862 (Missing Authorization) — familia IDOR/BOLA

## Metodología y limitación general

Todo lo descrito aquí se obtuvo de **análisis estático del cliente** (la lógica de armado de peticiones). El código cliente muestra qué identificador se envía y qué cabecera de autenticación acompaña la petición, pero **no puede probar si el backend valida la propiedad del recurso** (si valida que el `userId`/`contactId`/`requestId` recibido realmente pertenece al usuario autenticado). Cada hallazgo se marca como "patrón de diseño de riesgo" y no como explotación confirmada, salvo que se indique lo contrario. Confirmarlo requeriría pruebas dinámicas autorizadas contra el backend real.

El denominador común de riesgo: en los 5 casos, el único control visible en el cliente es **`requiresAuthorizationToken: true`** (o `requiresSecureToken`) — es decir "estar logueado como *algún* usuario válido", no "ser el dueño de este objeto específico".

---

## 1. Vinculación de tarjeta física por número de tarjeta (alto riesgo)

**Endpoint:** `POST /v1/cards/phisycs/{cardNumber}` — función `registerPhysicalCard`

```js
r24 = {'cardNumber': <input_usuario_sin_espacios>, 'requiresSecureToken': !!secureToken};
// POST /v1/cards/phisycs/{cardNumber}
```

Solo se envía el número de tarjeta tecleado por el usuario (identificador con estructura predecible: BIN fijo + rango) y tokens de la *sesión propia* del atacante. No se exige ningún secreto impreso en la tarjeta física (PIN de activación, código de rascar, CVV).

**Impacto:** si el backend solo verifica "¿existe este número y no está vinculado?", permite enumerar/adivinar números de tarjeta y apropiarse del saldo de tarjetas físicas de terceros vinculándolas a la cuenta propia.

---

## 2. Consulta de tarjeta virtual de otro usuario por `userId` (riesgo medio-alto)

**Endpoint:** `GET /v1/cards/virtuals/{userId}/checks` — función `validateExistVirtualCard` (línea ~944462, invocada en ~1842253)

```js
r13 = r5.userId;                                   // parámetro recibido por la función, NO derivado de la sesión
r17 = '/v1/cards/virtuals/' + userId + '/checks';
spinFetch('get', r17, {requiresAuthorizationToken: true});
// respuesta: {cardExists, isCardLocked, cardFourDigits}
```

El `userId` se pasa explícitamente como argumento (si fuera siempre "el usuario autenticado", no habría necesidad de parametrizarlo). La respuesta expone si esa persona tiene tarjeta, si está bloqueada y los **últimos 4 dígitos**.

**Contexto probable:** función familiar "Spin Junior" (padre consultando la tarjeta de un hijo — existen claves de storage `SPIN_JUNIOR_TEENID_ARRAY`). El riesgo depende de si el servidor valida el vínculo padre-hijo para ese `userId` específico.

---

## 3. Acciones sobre solicitudes de dinero de terceros por `requestId` (riesgo medio)

**Endpoint:** `POST /mobile/money-requests-service/requests/{requestId}/decline` — función `_declineRequestMoney` (línea ~939916)

```js
r13 = r5.requestId;
r17 = '/mobile/money-requests-service/requests/' + requestId + '/decline';
spinFetch('post', r17, {requiresAuthorizationToken: true});
```

El mismo patrón (`requestId` como parámetro directo, solo `requiresAuthorizationToken`) se repite para **todas** las acciones del módulo de solicitudes de dinero encontradas en el bundle:
- `.../requests/{requestId}` (detalle) — línea ~938043
- `.../requests/{requestId}/remind` — línea ~939527
- `.../requests/{requestId}/payments` — línea ~940184
- `.../requests/{requestId}/decline` — línea ~939966

**Impacto:** si `requestId` es predecible/enumerable (no un UUID aleatorio de alta entropía) o se filtra por otros medios (deep link, notificación push, enlace compartido), un atacante autenticado podría ver, recordar (`remind`) o **rechazar** solicitudes de dinero que no le pertenecen — manipulación de un flujo financiero de un tercero sin su consentimiento.

---

## 4. Adjuntos de solicitudes de dinero por `mediaId` (riesgo bajo-medio)

**Endpoint:** `GET /mobile/money-requests-service/media/{mediaId}` — función `requestMoneyGetMediaById` (línea ~938992)

```js
r13 = r5.mediaId;
r17 = apiRoot + '/media/' + mediaId;
spinFetch('get', r17, {requiresAuthorizationToken: true, requireWholeResponse: true});
```

Mismo patrón: `mediaId` directo, sin comprobación visible de que el adjunto pertenezca a una solicitud en la que el usuario autenticado participa. Expondría imágenes/comprobantes adjuntos a solicitudes de dinero de terceros si el identificador se obtiene o adivina.

---

## 5. Eliminación de contacto/beneficiario por `contactId` (riesgo bajo, mitigado parcialmente)

**Endpoint:** `DELETE /mobile/third-customer-service/beneficiaries/{contactId}` (línea ~869690)

```js
r12 = r5.contactId;
r16 = apiRoot + '/' + contactId;
spinFetch('delete', r16, {requiresAuthorizationToken: true, requiresSecureToken: true});
```

A diferencia de los anteriores, este exige `requiresSecureToken: true` (reautenticación reciente con password/biometría) — una mitigación real frente a ataques automatizados masivos, pero que **sigue sin verificar que el `contactId` pertenezca a la lista de beneficiarios del usuario que hace la petición**. Impacto si no hay validación server-side: borrar beneficiarios ajenos (molestia/sabotaje, no robo directo de fondos).

---

## 6. (Relacionado, no es IDOR clásico) Enumeración de perfiles por teléfono/username

Ya reportado en el flujo de análisis: `findPublicProfileSpinUser` → `POST /mobile/profile-service/other-profiles/public-info` con body `{username}` o `{phone}` arbitrario. No es acceso directo por ID interno, pero es la misma familia de "lookup de objeto ajeno sin relación de propiedad verificable desde el cliente": permite mapear números de teléfono/usuarios a identidad real de Spin. Se incluye aquí como referencia cruzada.

---

## Resumen de severidad relativa

| # | Endpoint | Identificador | Qué expone/permite | Severidad estimada |
|---|----------|---------------|---------------------|---------------------|
| 1 | `POST /v1/cards/phisycs/{cardNumber}` | número de tarjeta (predecible) | Apropiación de tarjeta/saldo ajeno | **Alta** |
| 2 | `GET /v1/cards/virtuals/{userId}/checks` | userId | Estado y últimos 4 dígitos de tarjeta ajena | **Media-Alta** |
| 3 | `.../money-requests-service/requests/{requestId}/*` | requestId | Ver/recordar/rechazar solicitud ajena | **Media** |
| 4 | `.../money-requests-service/media/{mediaId}` | mediaId | Adjuntos ajenos | **Baja-Media** |
| 5 | `.../beneficiaries/{contactId}` (DELETE) | contactId | Borrar beneficiario ajeno | **Baja** (mitigada por secureToken) |

## Remediación general

- Validar en el backend, para **cada** endpoint anterior, que el recurso referenciado por el ID pertenece (o está autorizado) al usuario del token de sesión — no basta con "¿el token es válido?".
- Usar identificadores no enumerables (UUIDv4) donde no se use ya, y aun así no depender solo de la "seguridad por oscuridad" del ID.
- Para el caso de tarjetas físicas, exigir un segundo factor propio de la tarjeta física (código de activación impreso, no derivable del número) antes de vincularla a una cuenta.
- Rate-limiting y monitoreo de patrones de enumeración (muchos intentos de `cardNumber`/`userId`/`mediaId` consecutivos desde una misma cuenta/IP).
