# PoC — Credenciales embebidas en Petco 1.43.3

Demuestra, de forma **local y sin red**, que los secretos documentados en
[`docs/08-login-tokens.md`](../docs/08-login-tokens.md) y
[`docs/09-flows-cart-payment.md`](../docs/09-flows-cart-payment.md) se pueden
extraer del APK con herramientas públicas (ya se hizo con jadx) y arma las
peticiones HTTP exactas que la app enviaría, **sin enviarlas**.

## Qué hace y qué NO hace

- **Hace**: lee `strings.xml` y el código decompilado que ya tienes en disco,
  localiza las credenciales (OAuth `consumer_key`/`consumer_secret`, API key
  de Adyen) y construye en memoria la cabecera `Authorization: Basic ...` y el
  cuerpo de la petición de Adyen que la app real usaría.
- **No hace**: ninguna llamada de red. No contacta a `petco.com.mx`, a Adyen
  ni a ningún servidor. Es intencional: estas son credenciales de terceros
  (Petco/Adyen) y hacer una llamada real contra su infraestructura de
  producción requiere su autorización explícita, que este PoC no asume.
- Los valores reales (no redactados) se escriben solo en
  `poc/output/findings.json`, que está en `.gitignore` y nunca se sube al
  repositorio. En la terminal solo se muestra un resumen redactado.

## Uso

```bash
python3 poc/extract_secrets.py \
  --strings-xml /ruta/a/res_out/resources/res/values/strings.xml \
  --sources-dir /ruta/a/out/sources/com/wallia/petco
```

Salida: un resumen redactado en pantalla + `poc/output/findings.json` con los
valores completos y las peticiones HTTP armadas (headers y body), para que
el equipo de seguridad de Petco las revise internamente.

## Por qué esto es un hallazgo real

Cualquiera puede repetir estos dos pasos con herramientas gratuitas
(jadx + este script) sin necesidad de acceso privilegiado: solo necesita el
APK público de la Play Store. Por eso estas credenciales deben tratarse como
comprometidas y rotarse, no como "secretas".
