# Notas de seguridad (análisis estático)

Observaciones de la decompilación, no hallazgos verificados contra el servidor real. No se incluyen en esta documentación valores reales de secretos.

- **Basic Auth de aplicación hardcodeada y compartida entre las 11 marcas** (ver [05-headers-auth.md](05-headers-auth.md)): es el hallazgo principal de este análisis. Una sola credencial estática en el cliente, extraíble por cualquiera que decompile el APK público.
- **Selección de entorno (prod/sandbox) controlada enteramente por el cliente**: un flag local decide si las peticiones van a producción o a sandbox; no depende de ninguna validación del servidor. En teoría, cualquier build de producción puede apuntar al entorno sandbox cambiando esa preferencia local.
- **Protección Pairip**: igual que en Petco, puede verificar firma/licencia al iniciar.
- **Sesión en Jetpack DataStore** en vez de `SharedPreferences` planas — mejor práctica que lo visto en Petco, aunque no se confirmó si el DataStore usa cifrado (`EncryptedFile`/Tink) o es texto plano envuelto en protobuf sin cifrar.
- **Pendiente de revisar**: el flujo completo de `authenticate` (si la contraseña viaja en texto plano dentro del JSON, qué tan fuerte es el token de sesión, si hay expiración/renovación), certificate pinning, y si el token de Google/Apple Sign-In se valida server-side o solo se confía en el cliente.
