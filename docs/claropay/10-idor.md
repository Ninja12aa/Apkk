# 10 — IDOR / Broken Object Level Authorization (BOLA)

Búsqueda dirigida de **IDOR** (Insecure Direct Object Reference — hoy catalogado como
**API1:2023 Broken Object Level Authorization** en el OWASP API Security Top 10).

## Qué se buscó y qué significa

Un IDOR ocurre cuando un endpoint recibe un identificador de "a quién pertenece esto"
(`claroId`, número de cliente, id de tarjeta...) **como parámetro del request**, y el
servidor usa ese parámetro para decidir sobre qué cuenta/recurso operar, en vez de
derivar esa identidad **exclusivamente** del token de sesión (`Authorization`) ya
autenticado. Si el servidor confía en el parámetro, cualquier usuario autenticado puede
cambiarlo por el de otro cliente y leer/modificar/eliminar sus datos.

**Esto no se puede confirmar sin hacer una petición real contra el backend de
producción** (cambiar el `claroId`/`cardId` de una sesión válida y ver si el servidor
igual responde con datos de otra cuenta) — y esa prueba **no se hizo** aquí: está fuera
del alcance de un análisis estático del APK y requeriría autorización explícita de Claro
Pay/Inbursa para probarse contra su entorno de producción o QA. Lo que sigue es la lista
de **endpoints candidatos**, basada en qué parámetros viajan en cada request tal como los
arma el cliente.

## Patrón más preocupante: identidad de cuenta viaja en el body, no solo en el token

En casi todas las operaciones bancarias sensibles del SDK de Inbursa
(`com.claropay.sdk.inbursa`), el cuerpo del request incluye **`externalId` y/o `msisdn`**
—y en varios casos también **`pin`/`pinInb` (el NIP bancario)**— como campos que arma el
cliente, además del header `Authorization`:

| Endpoint | Campos del body relevantes |
|---|---|
| `POST app/getBalance` (`GetBalanceRequest`) | `externalId`, `msisdn`, `pin`, `pinInb` |
| `POST app/getAccountInfo` (`GetAccountInfoRequest`) | `externalId`, `msisdn`, `pin`, `pinInb` |
| `POST app/transferToAccount` (`TransferToAccountRequest`) | `externalId`, `msisdn`, `pin`, `pinInb` |
| `POST app/getCash` (retiro — `GetCashRequest`) | `claroId`, `msisdn`, `msisdnInb`, `pin`, `pinInb`, `merchantId`, `transactionId` |
| `POST app/transfer` (envío de dinero — `SendMoneyRequest`) | `msisdn`, `toMsisdn`, `pin`, `otp`, cuentas destino (`bankAccount`, `clabeAccount`, `cardNumber`) |

Si el backend usa el `externalId`/`msisdn`/`claroId` del body para decidir sobre qué
cuenta consultar/operar —en vez de ignorarlo y resolver la cuenta exclusivamente a partir
del token de la cabecera `Authorization`— esto es un **IDOR crítico**: un atacante
autenticado con su propia cuenta podría, cambiando solo esos campos, consultar el saldo,
ver info de cuenta, transferir o retirar efectivo **a nombre de otro cliente**, siempre
que además conozca/adivine el `pin`. Dado que `msisdn` es un número de teléfono (espacio
de búsqueda pequeño y no secreto en México) y que varios de estos mismos campos viajan en
cada llamada, el diseño agrava el riesgo: si el PIN de 4-6 dígitos no tiene un límite de
intentos robusto del lado del servidor, es además una superficie de fuerza bruta de PIN
por `msisdn`/`externalId` objetivo.

**No se intentó ninguna llamada real** para confirmar si el servidor efectivamente ignora
estos campos (lo correcto) o los usa para resolver la cuenta (lo vulnerable). Es, con
diferencia, lo primero que debería verificar el equipo de seguridad de Claro Pay/Inbursa.

## Gestión de tarjetas (T1Pagos / `cardmanagement`) — mismo patrón

| Endpoint | Identificador en el request | Candidato IDOR |
|---|---|---|
| `POST cardmanagement/v1/deleteCard` (`DeleteCardRequest`) | `cardId`, `claroId`, `externalId` en el **body** | Eliminar la tarjeta de otro cliente cambiando `cardId`/`claroId` |
| `POST cardmanagement/v1/updateCard` (`UpdateCardRequest`) | `cardId`, `claroId`, `externalId` en el **body** | Modificar (nombre, color, default) la tarjeta de otro cliente |
| `GET {T1_URL}cliente/{cliente_id}/tarjeta` (`T1CardsApi.getAllCards`) | `cliente_id` en el **path** | Listar las tarjetas de otro `cliente_id` |
| `DELETE {T1_URL}tarjeta/{token_card}` (`T1CardsApi.deleteCard`) | `token_card` en el **path** | Eliminar una tarjeta por su token si es adivinable/enumerable |
| `PUT {T1_URL}tarjeta/{token_card}` (`T1CardsApi.updateCard`) | `token_card` en el **path** | Igual, para actualizar |
| `GET {T1_URL}cliente/id_externo/{id_externo}` (`T1ClientsApi.searchClient`) | `id_externo` en el **path** | Leer los datos de otro cliente por su id externo |
| `PUT {T1_URL}cliente/{cliente_id}` (`T1ClientsApi.updateClient`) | `cliente_id` en el **path** | Modificar los datos de otro cliente |

Estos endpoints van contra `{T1_URL}` = `https://api-claropay.t1pagos.com` (el procesador
de tarjetas, ver 03-backends.md), autenticados con un header `Authorization` propio del
canal T1Pagos — no necesariamente el mismo token de sesión del usuario final, lo que hace
aún más importante que `cliente_id`/`token_card`/`id_externo` estén atados server-side al
`claroId` del canal autenticado.

## Otros endpoints que reciben el identificador del cliente como parámetro

| Endpoint | Parámetro | Nota |
|---|---|---|
| `GET card/validateCards` (`VerifyCardsApi`) | `@Query("claroId")` | Saber si otro cliente tiene tarjetas |
| `GET findOpmActivation` (`ActivationOpmApi`) | `@Query("claroID")` | Estado de activación de otro cliente |
| `GET credit/creditContract` / `credit/creditConditions` (`CreditConditionsApi`) | `@Query("claroid")` | Ver condiciones/contrato de crédito de otro cliente |
| `GET notification-credit/getPaymentNotificacionBar` (`CreditConditionsApi`) | `@Query("claroid")`, `@Query("msisdn")` | Ver estado de pago de crédito de otro cliente |
| `GET credit/creditConditions` / `creditContract` (Inbursa, `AdvancementApi`) | `@Query("claroid")` | Mismo caso, en el SDK de Inbursa |
| `GET invitations/check` (`AccountInfoApi`) | `@Query("claroId")` | Ver invitaciones/crédito por referido de otro cliente |
| `GET contacts/getContacts` (`ContactApi`) | `@Query("claroId")` | Leer la lista de contactos de otro cliente |
| `GET telcel/showAlert` (`LowBalanceApi`) | `@Query("msisdnFrom")`, `@Query("msisdnTo")`, `@Query("claroId")` | — |

## Lo que esto NO prueba

Ninguno de estos hallazgos confirma una vulnerabilidad explotable: es perfectamente
posible (y sería lo correcto) que el backend de Claro Pay/Inbursa **ignore por completo**
estos campos y resuelva siempre la identidad desde el token de `Authorization`, usando
`claroId`/`externalId`/`msisdn` del body solo para validación cruzada (por ejemplo,
rechazando la petición si no coincide con el token). Verificar cuál de las dos cosas pasa
requiere pruebas autorizadas contra el backend real (con dos cuentas de prueba propias,
nunca con datos de terceros) — algo que corresponde al equipo de seguridad de Claro Pay,
no a este análisis estático del cliente.

## Por qué se documenta de todos modos

El **patrón de diseño** —mandar la identidad del sujeto de la operación como dato del
cliente, en vez de confiar solo en el token— es exactamente la causa raíz detrás de la
mayoría de los IDOR reales en APIs financieras (OWASP API1:2023 es, año tras año, el
riesgo #1 reportado en apps de este tipo). Tiene sentido señalarlo como la prioridad #1
de un pentest autorizado sobre esta app, con la lista exacta de endpoints y campos a
probar.
