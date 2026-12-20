# Mi Telcel 15.5 — Documentación de ingeniería inversa

Análisis estático del APK `Mi Telcel_15.5.apk` (paquete `com.speedymovil.wire`,
versionCode 1602, versionName 15.5), obtenido por decompilación con jadx 1.5.1.

## Alcance y método

- Todo el análisis es **estático**: lectura de código Java decompilado desde
  bytecode DEX (`jadx -d out -j 4 mitelcel.apk`, 13.670 clases, 78 errores
  menores, sin cuelgues) y de los recursos/manifiesto (`jadx --no-src`).
- **No se hizo ninguna petición real** contra los backends de Telcel
  (`mi-telcel.smapps.mx`, `mtl.smapps.mx`, etc.) ni contra ningún servicio de
  terceros. No se intentó login, recarga, ni ninguna operación con credenciales
  reales.
- El código propio de la app usa R8 en modo *full* con nombres de paquete
  reducidos a 1–3 caracteres (`a/`, `aa/`, `a0/`... hasta `zz/`) para gran parte
  del árbol de clases internas (interfaces de dominio, implementaciones Ktor,
  etc.). El código bajo `com.speedymovil.wire.*` (features, data sources,
  modelos) conserva nombres de paquete y de clase legibles, lo que permitió
  reconstruir la mayor parte de este documento directamente desde los nombres
  y la estructura del código.
- La resolución de cada endpoint depende en tiempo de ejecución de una
  **configuración remota** (`ServerConfig`/`Apis`), análoga al
  `url_configuration.json` de Claro Pay — pero en este caso se encontró una
  **copia completa de esa configuración empaquetada como asset del propio
  APK** (`generalConfs.json`, usada como *fallback* local), lo que permitió
  recuperar el mapa real `operación → ruta` casi en su totalidad sin hacer
  ninguna petición de red. Ese mismo archivo reveló credenciales OAuth de un
  entorno de pruebas en texto plano; los valores no se reproducen en esta
  documentación (ver `05-security-notes.md`).

## Índice

1. [01-overview.md](01-overview.md) — identidad de la app, propósito, capas de código.
2. [02-architecture.md](02-architecture.md) — arquitectura, ofuscación, capas (feature/data/v2).
3. [03-backends.md](03-backends.md) — hosts, cliente HTTP (Ktor), configuración remota.
4. [04-endpoints.md](04-endpoints.md) — catálogo de operaciones/endpoints identificados.
5. [05-security-notes.md](05-security-notes.md) — hallazgos de seguridad.
