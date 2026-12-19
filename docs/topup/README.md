# Documentación de ingeniería inversa — TopUp / KeepCalling 3.2.16

Documentación generada a partir de la decompilación (jadx 1.5.1) de `TopUp_3.2.16.apks`. Describe qué contiene la app según su código; **no se ejecutó la app ni se probó ningún servidor**. El código está ofuscado con R8 (incluidas, en este caso, las propias clases de anotación de Retrofit — ver 04), así que los nombres de clases cortos no tienen significado por sí mismos.

| Doc | Contenido |
|---|---|
| [01-overview.md](01-overview.md) | Identidad de la app, bundle, versión, marcas, qué hace |
| [02-architecture.md](02-architecture.md) | Arquitectura, módulos, patrón de API genérica |
| [03-backends.md](03-backends.md) | Entornos (producción / sandbox) y cómo se eligen |
| [04-endpoints.md](04-endpoints.md) | Catálogo de métodos de `mobile_app_api.php` |
| [05-headers-auth.md](05-headers-auth.md) | El interceptor de cabeceras, Basic Auth embebida y `X-Session-Token` |
| [06-permissions-sdks.md](06-permissions-sdks.md) | Permisos y SDK de terceros |
| [07-security-notes.md](07-security-notes.md) | Hallazgos y observaciones de seguridad |
| [08-reproduce.md](08-reproduce.md) | Cómo se decompiló |
