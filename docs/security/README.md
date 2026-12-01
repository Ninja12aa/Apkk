# PoCs — Pakar Zapaterías v1.2.20

PoCs de los hallazgos de `VULNERABILIDADES.md`. Ninguno contiene secretos ni
hace peticiones automáticas contra producción.

## `poc_forge_jwt.py` — Hallazgo #2 (clave JWT hardcodeada)
Reconstruye localmente el JWT que firma `Util.createJwt()` usando la clave
HMAC embebida en el APK. No hace peticiones de red; solo imprime el token
para que backend confirme si el servidor lo acepta en staging.
```bash
python3 poc_forge_jwt.py --sub "ID_CLIENTE_ARBITRARIO" --exp-hours 1
```

## `poc_tamper_santander_amount.py` — Hallazgo #3 (monto de Santander controlado por el cliente)
Addon de mitmproxy. Intercepta una petición REAL y legítima (sesión de
prueba real, sin usar la clave filtrada) a `PaymentsWS/santander/generaZp`
y le baja el campo `importe` a un valor simbólico antes de que llegue al
servidor. Solo para staging, con cuenta y pedido de prueba.
```bash
pip install mitmproxy
mitmproxy -s poc_tamper_santander_amount.py
# apuntar el dispositivo de prueba al proxy y confiar en su certificado
```

## `poc_tamper_cart_price.py` — Hallazgo #2b (precio del carrito controlado por el cliente)
Addon de mitmproxy. Intercepta `pedido/agregaAlCarrito` (y las 3 variantes:
tienda, compra inmediata) y baja `precio`/`prefioOferta` a un valor
simbólico antes de que lleguen al servidor. Es la raíz del problema que
también afecta a Santander (#3) — y aquí ni siquiera hace falta una
pasarela de pago: confirmando "contra entrega" no hay ningún filtro extra.
```bash
pip install mitmproxy
mitmproxy -s poc_tamper_cart_price.py
# agrega un producto al carrito desde la app de prueba y revisa qué precio
# quedó en GET_BOLSA / TOTAL_BOLSA o en el pedido confirmado en staging
```

## `poc_mainactivity_webview_intent.sh` — Hallazgo #3b (WebView phishing vía MainActivity exportada)
Lanza, vía `adb`, el mismo Intent que podría mandar cualquier otra app
instalada en el teléfono. No requiere red ni servidor: solo un
dispositivo/emulador de prueba con la app instalada.
```bash
./poc_mainactivity_webview_intent.sh "https://example.com/pakar-poc-phishing-test"
```

## Remediación — ver `VULNERABILIDADES.md`
Resumen rápido:
- Mover la emisión del JWT al backend (#1, #2) y rotar la clave HMAC.
- Que el backend calcule el monto de Santander desde el pedido, igual que
  ya hace con las otras 4 pasarelas (#3).
- Validar en `MainActivity` que la `url` recibida pertenezca a una lista
  blanca de dominios propios antes de navegar al WebView (#3b).
