# Documentación de ingeniería inversa — Petco México 1.43.3

Documentación generada a partir de la decompilación (jadx 1.5.1) de `Petco_1.43.3.apks`. Describe qué contiene la app según su código; **no se ejecutó la app ni se probó ningún servidor**. El código está ofuscado con R8, así que los nombres de clases como `a`, `b`, `zg.d` no tienen significado y las conclusiones sobre su función son inferencias.

| Doc | Contenido |
|---|---|
| [01-overview.md](01-overview.md) | Identidad de la app, bundle, versión, qué hace |
| [02-architecture.md](02-architecture.md) | Estructura de paquetes, módulos funcionales, pantallas |
| [03-backends.md](03-backends.md) | Servidores y entornos (prod / QA / dev) |
| [04-endpoints.md](04-endpoints.md) | 200 endpoints REST extraídos de Retrofit |
| [05-permissions-sdks.md](05-permissions-sdks.md) | Permisos, SDK de terceros, librerías nativas |
| [06-security-notes.md](06-security-notes.md) | Protecciones y observaciones de seguridad |
| [08-login-tokens.md](08-login-tokens.md) | Flujo de login, tokens OAuth y persistencia |
| [09-flows-cart-payment.md](09-flows-cart-payment.md) | Flujo de carrito, checkout y pago |
| [07-reproduce.md](07-reproduce.md) | Cómo se reconstruyó el zip y se decompiló |
