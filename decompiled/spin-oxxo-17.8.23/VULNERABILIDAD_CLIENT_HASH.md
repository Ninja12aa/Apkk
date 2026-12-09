# Vulnerabilidad: Secreto estático hardcodeado usado como autenticación de API

**App:** Spin by OXXO 17.8.23 (`com.pagopopmobile`)
**Componente:** `assets/index.android.bundle` (bundle Hermes de React Native, decompilado a JS)
**CWE:** CWE-798 (Use of Hard-coded Credentials), CWE-320 (Key Management Errors)

## 1. Hallazgo

El bundle JS contiene un valor fijo de 64 caracteres hex (con forma de hash SHA-256) embebido como literal de código:

```js
r9 = '008744a99bdeb71038f2ab4370d0d7d6c16cb30329ddf7f02cc2df382038cd43';
r4['SECURE_HASH'] = r9;
```
*(`index.decompiled.js`, línea 767385, dentro del módulo de configuración de red que también define `SPIN_CLIENT_ID = 'spin-app'` y `SPIN_CLIENT_VERSION = 'v4'`)*

Esta única cadena existe **una sola vez** en todo el bundle (no se recalcula ni se deriva por request) y se reutiliza igual en dos puntos distintos de la app:

### a) Interceptor global de Axios (todas las peticiones mutantes)
```js
// generalDataInterceptor, aplica a POST/PUT/PATCH/DELETE
r11 = r9.CLIENT_HASH;        // 'x-client-hash'
r9  = r8.SECURE_HASH;        // el literal estático de arriba
r12[r11] = r9;                // header['x-client-hash'] = SECURE_HASH
```
*(línea ~764248-764250)*

### b) WebView embebido ("Spin Crédito")
```js
r15 = {'x-client-hash': null};
r16 = _closure0_slot1.SECURE_HASH;
r15[0] = r16;   // headers['x-client-hash'] = SECURE_HASH (mismo valor)
```
*(línea ~2414796-2414799)*

Junto a esto, el header `x-client-id: spin-app` también es estático (mismo valor para toda instalación de la app, todos los usuarios, todas las versiones del build analizado).

## 2. Por qué es una vulnerabilidad

- El valor de `x-client-hash` **no se calcula en tiempo de ejecución** (no es un HMAC sobre el cuerpo de la petición, un nonce, un timestamp firmado, ni nada que dependa de la sesión/usuario/dispositivo). Es una constante compilada dentro del bundle.
- Cualquiera que descompile el APK —como se hizo aquí— obtiene el secreto completo y puede reproducirlo en peticiones hechas fuera de la app (scripts, Postman, bots), presentándose ante el backend como si fuera la app oficial.
- El propio código define errores específicos para bloqueos de **Imperva** (WAF/anti-bot: `APP_API_IMPERVA_BLOCKING_ERROR`, `'The request was blocked by imperva'`) y Cloudfront. Esto sugiere que el backend usa esta cabecera (junto con `x-client-id`) como parte de la lógica de identificación de "cliente legítimo" frente a bots/automatización — exactamente el control que un secreto hardcodeado y estático no puede sostener, porque no es secreto una vez que el APK es público.
- Al ser estático, **no hay forma de revocarlo sin publicar una nueva versión de la app** ni de detectar su uso indebido por instalación/dispositivo (no identifica a un usuario ni un device, es el mismo para todos).

## 3. Impacto concreto

- Permite a un atacante automatizar peticiones a la API de Spin/OXXO simulando tráfico legítimo de la app (scraping, abuso de endpoints, bypass de controles anti-bot basados en esta cabecera, fuerza bruta facilitada si algún endpoint sensible solo valida esta cabecera y no limita por IP/usuario).
- No por sí sola compromete cuentas (no sustituye tokens de sesión: `x-password-session-token`, `x-otp-session-token`, `x-digital-token`, `x-selfie-session-token` son dinámicos y separados), pero reduce una capa de defensa (identificación de cliente/anti-bot) a un valor público y permanente.

## 4. Alcance y limitaciones

- No se intentó replicar peticiones reales contra el backend de producción (fuera del alcance de un análisis estático).
- No se determinó con certeza si el backend usa `x-client-hash` únicamente como señal de telemetría/analítica o como parte activa de una decisión de autorización — el nombre del header, su presencia en *todas* las peticiones mutantes, y los códigos de error dedicados a Imperva sugieren que sí participa en algún control anti-automatización, pero esto no se confirmó observando tráfico real.

## 5. Remediación sugerida

- Eliminar el secreto estático del cliente; si se requiere una firma de petición, calcularla server-side o mediante HMAC con una clave por-dispositivo/por-sesión obtenida en runtime (nunca compilada en el bundle).
- Si el objetivo es solo telemetría de versión de cliente, usar un valor no secreto (ya existe `x-client-version`/`x-os-type` para eso) y no darle apariencia de "hash de seguridad".
- Reforzar cualquier control anti-bot en el backend para no depender de un valor extraíble por ingeniería inversa del APK.
