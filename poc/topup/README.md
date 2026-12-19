# PoC: login y consulta de informacion de pago/facturacion — TopUp / KeepCalling

Complementa `docs/topup/*.md`. Reconstruye en Python el unico par de
llamadas al backend relacionadas con "login" y "pago" que existen en
esta app, a partir del codigo decompilado.

## Por que no hay un "flujo de pago" como el de Petco

Petco tiene endpoints dedicados a metodos de pago guardados
(`availablePayments`, `paymentdetails`). TopUp/KeepCalling **no
tiene equivalente**: el unico dato server-side relacionado con pago
es informacion de facturacion/perfil (`getCustomer`, DTO
`BillingInfoDto`: direccion, ciudad, pais, moneda, email, nombre,
telefono, etc. — nunca una tarjeta ni un metodo de pago). El pago
real de esta app ocurre enteramente dentro de Google Play Billing
(SDK nativo de Android) y el backend solo lo confirma a posteriori
con `createGoogleOrder` (recibe `packageName` + `paymentToken` que
entrega Google, no datos de tarjeta). Por eso el PoC implementa:

1. `authenticate` — login.
2. `getCustomer` — lo mas cercano a "consultar informacion de pago".

Y no implementa `createGoogleOrder` ni ningun "paso 3 de pagar": no
existe una forma de iniciar un pago real sin pasar por el SDK de
Google Play Billing (fuera del alcance de un PoC de HTTP puro, y
fuera de lo que querriamos automatizar de todas formas, ya que
gastaria dinero real).

## Seguridad / que NO hace este script

- **Dry-run por defecto.** Solo imprime las requests (URL, headers
  con Authorization/X-Session-Token redactados, body con password
  redactada). Para enviarlas de verdad: `--live`.
- **No trae embebido el Authorization Basic de la app.** Ese valor
  (compartido entre las 11 marcas del white-label, ver
  `docs/topup/05-headers-auth.md`) nunca se hardcodea aqui ni se
  publica en este repo. Debe pasarse por `--basic-auth "Basic ..."`
  o la variable de entorno `TOPUP_BASIC_AUTH`, obtenido por quien
  corra el script desde su propia copia decompilada o su propio
  trafico capturado.
- **No pide ni acepta contrasenas reales por chat.** Con `--live` y
  sin `--password`/`TOPUP_PASSWORD`, se pide con `getpass` (oculta
  en terminal).
- **No hay ningun endpoint que gaste dinero real** en este flujo:
  no se implementa `createGoogleOrder`.

## Incertidumbres documentadas (no asumidas como ciertas)

- El nombre exacto de las claves dentro de `params` para
  `authenticate` (`email`/`password` aqui) no se pudo confirmar al
  100%: los metodos que las arman (`LoginViewModel.i`/`.j`,
  `AuthenticationRepositoryImpl$authenticate$2`) son bytecode que
  jadx no pudo decompilar ("Method dump skipped" / coroutine
  state-machine). Se eligieron los nombres mas probables segun los
  DTOs de perfil observados. Ajustar con `--param` si el backend
  real responde error de parametros faltantes/invalidos.
- El segmento `{path}` de produccion de la URL
  (`{BASE_URL}/{path}/mobile_app_api.php`) se resuelve en runtime
  via `Useful.getBaseApiPath(context)` y no se encontro como literal
  fijo en el codigo estatico; por eso es un argumento obligatorio
  (`--path`) en produccion. Para sandbox si hay un literal
  confirmado: `SANDBOX_API_PATH = "mobile_api_sandbox"` (default de
  `--sandbox`).
- El nombre del campo con el token de sesion dentro de la respuesta
  de `authenticate` tampoco se confirmo con certeza; el script
  intenta varios nombres comunes (`sessionToken`, `session_token`,
  `token`).

## Uso

```bash
# Dry-run (no envia nada), usando la ruta conocida de sandbox
python3 poc/topup/topup_login_payment_info.py --sandbox --username tu_usuario

# Envio real contra sandbox (requiere tu propio Basic Auth)
TOPUP_BASIC_AUTH="Basic xxxx" python3 poc/topup/topup_login_payment_info.py \
  --sandbox --live --username tu_usuario
```
