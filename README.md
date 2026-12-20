# Monedero Naranja (Android nativo)

## Conectar tu backend
Edita `app/src/main/java/com/monedero/naranja/Config.java`:
`BASE_URL`, rutas y `USE_MOCK = false`.

Contrato (JSON). Cualquier 401 cierra sesión y vuelve al login. Errores: `{"mensaje":"texto"}`.

| Endpoint | Método | Body / Header | Respuesta |
|---|---|---|---|
| `/auth/login` | POST | `{"usuario","password"}` | `{"token"}` |
| `/auth/registro` | POST | `{"correo","password"}` | `{"token"}` |
| `/balance?id_user=..&numero_tarjeta=..` | GET | `Authorization: Bearer <token>` | `{"saldo":0.0,"timbres":0,"tarjeta":"9500... - Digital"}` |
| `/qr/generar` | POST | `{"id_user","numero_tarjeta"}` + Bearer | `{"qr":"<texto>","expira_en":25}` |

Lógica de red: `ApiClient.java`. Sesión: `Session.java`. Pantallas: `LoginActivity`, `MainActivity`.
Compilar: `ANDROID_HOME=/ruta/sdk ./gradlew assembleDebug`

El ID de usuario y el número de tarjeta se capturan en **Mi cuenta** (guardados en el teléfono). La app dibuja el QR con el texto de `qr` (ZXing).
Si Maven Central da 429, usa un mirror de repositorio para `com.google.zxing:core`.
