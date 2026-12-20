# Claro Pay 4.130.105 — documentación de ingeniería inversa

Índice:

1. [01-overview.md](01-overview.md) — identidad de la app, propósito, grupo empresarial.
2. [02-architecture.md](02-architecture.md) — las tres capas de código (app shell, SDK bancario white-label, SDK Inbursa) y obfuscación.
3. [03-backends.md](03-backends.md) — hosts de backend (prod/UAT/sandbox) y el endpoint de configuración remota.
4. [04-endpoints.md](04-endpoints.md) — catálogo de endpoints Retrofit por subsistema.
5. [05-headers-auth.md](05-headers-auth.md) — OAuth2, x-api-key, cabeceras cp-bi/cp-bv/cp-so, login Inbursa.
6. [06-permissions-sdks.md](06-permissions-sdks.md) — permisos, SDKs de terceros, librerías nativas.
7. [07-security-notes.md](07-security-notes.md) — hallazgos de seguridad (API keys en el manifest, hosts de UAT en producción, etc.).
8. [08-reproduce.md](08-reproduce.md) — cómo se reconstruyó y decompiló el paquete.
9. [09-vulnerabilities.md](09-vulnerabilities.md) — búsqueda dirigida de vulnerabilidades (pinning, WebView/OAuth, logging de PII, SQL).
10. [10-idor.md](10-idor.md) — candidatos a IDOR/BOLA: endpoints donde la identidad de cuenta viaja como parámetro del cliente.

## Alcance y método

Analizado a partir de los tres archivos split (`.z01`/`.z02`/`.zip`) subidos por el usuario,
reconstruidos y decompilados con jadx 1.5.1 (modo `--decompilation-mode simple`, necesario
porque esta app usa una protección/ofuscación mucho más agresiva que Petco o TopUp y el modo
normal de jadx se colgaba indefinidamente en varias clases). Todo el análisis es estático:
no se hizo ninguna llamada de red real contra los backends de Claro Pay, Inbursa, T1Pagos,
Vesta, Incode ni ningún otro servicio de terceros mencionado aquí.

Esta es una app financiera real en producción (billetera + cuenta respaldada por Banco
Inbursa). Los valores sensibles (API keys, secretos) se describen pero **no se reproducen
en claro** en esta documentación.
