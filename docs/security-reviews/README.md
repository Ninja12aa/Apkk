# Revisiones de seguridad — análisis estático de APKs

Esta carpeta documenta el análisis de seguridad estático (offline, sin tráfico
contra los backends reales) de las apps descompiladas en este repositorio.

**Metodología común a ambos reportes:**
- Se descompiló el `base.apk` (y, cuando aplicó, el split nativo con el código
  real) de cada app.
- Todo lo documentado sale de **lectura de código/recursos extraídos del
  APK**. No se hizo ninguna petición HTTP a los backends de producción, no se
  probó login, no se manipuló ningún parámetro contra un servidor real.
- Los hallazgos de tipo IDOR son **candidatos** identificados por la forma en
  que el cliente arma las peticiones (qué identificador manda y de dónde lo
  saca). Confirmarlos como vulnerabilidad real requiere pruebas autorizadas
  contra el backend con dos cuentas de prueba, que no se ejecutaron aquí.
- **Los valores reales de secretos encontrados (claves AES, client secrets,
  contraseñas de cuentas de servicio, tokens) se omiten o se redactan en estos
  documentos a propósito.** Se dejó constancia de su existencia, ubicación en
  el código y tipo, pero no el valor en texto plano, para no dejar
  credenciales de producción en el historial de git.

**Reportes:**
- [`onecard-4.2.1.md`](./onecard-4.2.1.md) — One Card (`com.oc.onecard`), Flutter.
- [`tengo-broxel-1.3.023.md`](./tengo-broxel-1.3.023.md) — Tengo by Broxel, .NET MAUI.
