# Monedero Naranja (Android nativo)

## Conectar tu backend
Edita `app/src/main/java/com/monedero/naranja/Config.java`:
`BASE_URL`, rutas y `USE_MOCK = false`.

Contrato (JSON). Cualquier 401 cierra sesión y vuelve al login. Errores: `{"mensaje":"texto"}`.

| Endpoint | Método | Body | Respuesta |
|---|---|---|---|
| `/auth/login` | POST | `{"usuario","password"}` | `{"token"}` |
| `/auth/registro` | POST | `{"correo","password"}` | `{"token"}` |
| `/monedero/consulta-monederos` | POST | `{"id_user"}` + Bearer | `{"numero_monedero"}` |
| `/monedero/consulta-saldo` | POST | `{"id_user","numero_monedero"}` + Bearer | `{"saldo":0.0,"timbres":0,"tarjeta":"9500... - Digital"}` |
| `/monedero/generar-qr` | POST | `{"id_user","numero_monedero"}` + Bearer | `{"qr":"<texto>","expira_en":25}` |

Flujo en **Mi cuenta**: el usuario escribe su ID, toca "Buscar monedero" (llama a `consulta-monederos`) y la
app guarda el número de monedero que responda el backend. Con ese ID + número de monedero guardados,
la pantalla principal llama a `consulta-saldo` y a `generar-qr`.

Lógica de red: `ApiClient.java`. Sesión: `Session.java`. Pantallas: `LoginActivity`, `RegisterActivity`, `ProfileActivity`, `MainActivity`.
Compilar: `ANDROID_HOME=/ruta/sdk ./gradlew assembleDebug`

La app dibuja el QR con el texto de `qr` (librería ZXing, incluida en `app/build.gradle`).
Si Maven Central da 429, usa un mirror de repositorio para `com.google.zxing:core`.

## Versión web (`web/`)
Página independiente, sin instalar nada, con las mismas 5 pantallas (login, registro, mi cuenta, monedero) y
el mismo contrato de backend de arriba. Ábrela con `web/index.html` (o súbela a cualquier hosting estático).

- Edita `BASE_URL` y pon `USE_MOCK = false` al inicio de `web/app.js` para conectarla a tu backend real.
- El QR se dibuja en el navegador con `qrcode.lib.js` (librería `qrcode-generator`, MIT, sin dependencias).
- La sesión y el perfil (ID + número de monedero) se guardan en `localStorage` del navegador.
- CORS: tu backend debe permitir peticiones desde el dominio donde publiques esta página.
