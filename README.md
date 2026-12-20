# Monedero Naranja (Android nativo)

## Conectar tu backend
Edita `app/src/main/java/com/monedero/naranja/Config.java`:
`BASE_URL`, rutas y `USE_MOCK = false`.

Contrato (JSON). Cualquier 401 cierra sesión y vuelve al login. Errores: `{"mensaje":"texto"}`.

| Endpoint | Método | Body / Header | Respuesta |
|---|---|---|---|
| `/auth/login` | POST | `{"usuario","password"}` | `{"token"}` |
| `/auth/registro` | POST | `{"correo","password"}` | `{"token"}` |
| `/balance` | GET | `Authorization: Bearer <token>` | `{"saldo":0.0,"timbres":0,"tarjeta":"9500... - Digital"}` |
| `/qr/generar` | POST | `Authorization: Bearer <token>` | `{"qr_base64":"<PNG base64>","expira_en":25}` |

Lógica de red: `ApiClient.java`. Sesión: `Session.java`. Pantallas: `LoginActivity`, `MainActivity`.
Compilar: `ANDROID_HOME=/ruta/sdk ./gradlew assembleDebug`
