# 07 — Notas de seguridad

Resumen de hallazgos de este análisis estático. Ninguno fue explotado ni verificado
contra un backend real; son observaciones sobre el binario de producción tal como se
distribuye.

## 1. API keys hardcodeadas en el `AndroidManifest` (severidad: alta, facilidad de
   extracción: trivial)

Dos API keys completas viven como `<meta-data>` en el manifest de la app de
**producción**:

- `com.transfer.sdk.core.network.validate_otp_api_key`
- `com.transfer.sdk.core.network.claro_id_api_key`

A diferencia de los secretos encontrados en Petco (en `strings.xml`, visibles tras
decompilar recursos) o en TopUp (en una clase Java, visibles tras decompilar código),
**estas se extraen sin decompilar nada**: `aapt dump xmltree AndroidManifest.xml` o
cualquier parser de AXML sobre el APK descargado de Play Store basta. Son, por diseño,
accesibles a cualquiera que descargue el APK.

Los valores no se reproducen en esta documentación ni se publicaron en el repositorio.

## 2. Config remota que entrega credenciales por API (severidad: a evaluar — depende del
   control de acceso del endpoint, no verificado)

`https://apps-static.claropay.com/url_configuration.json` (ver 03-backends.md) devuelve,
según el esquema esperado por el cliente, una lista de APIs cada una con su propia `url`,
`password`, `secretKey` y `salt`. Si ese JSON es servido sin autenticación (el nombre
"static" y el host separado sugieren un bucket/CDN estático), **cualquiera con la URL
obtiene las credenciales de todas las APIs internas listadas**, sin necesidad siquiera de
tener la app instalada. No se hizo ninguna petición real para confirmar esto — queda como
hallazgo a verificar por el equipo de seguridad de Claro Pay, no por este análisis.

## 3. Hosts de UAT/QA/sandbox embebidos en el build de producción (severidad: baja-media)

El mismo patrón visto en Petco: el binario de producción trae, además de los hosts reales,
los de `uatapi.claropay.com`, `claropayqualityapi.inbursa.com`,
`api.sandbox.claropagos.com`, `vsafesandboxtoken.ecustomersupport.com`,
`demo-api.incodesmile.com`, buckets S3 "-uat-"/"-stage-", etc. Expone topología de
entornos no productivos. Riesgo principal: si alguno de esos entornos no productivos
tiene controles de acceso más débiles que producción, queda igualmente alcanzable desde
el APK público.

## 4. Login bancario basado en `claroid` + teléfono, sin contraseña explícita en esa
   llamada (observación, no necesariamente un defecto)

`inbursa/login` recibe `{claroid, telefono}` (ver 05-headers-auth.md). La seguridad de
este paso depende por completo de que `claroid` sea un identificador ya autenticado de
forma fuerte aguas arriba (ClaroID/SSO) y de que la cabecera `Authorization` de esa
llamada use un secreto de aplicación no trivial de falsificar. No se pudo verificar en
estático cómo se arma esa cabecera (quedó en código `o.*` ofuscado).

## 5. Ofuscación/protección fuerte, consistente con un protector comercial

Mucho más agresiva que Petco o TopUp: renombrado masivo a un único paquete `o.*`,
cifrado de strings en tiempo de ejecución (ver 02-architecture.md), librerías nativas con
nombres no descriptivos (`libaca2.so`, `libb34540.so`, `libd15a.so`), detección de root
con un diálogo dedicado, y uso de ThreatMetrix para fingerprinting de dispositivo. Esto es
*buena práctica defensiva* de parte de Claro Pay (dificulta la ingeniería inversa y el
tampering), y es también la razón por la que esta documentación tiene más huecos que la
de Petco/TopUp en ciertos puntos (construcción exacta de cabeceras `cp-bi/cp-bv/cp-so`,
`client_id`/`client_secret` de OAuth, lógica exacta de `Authorization` en `inbursa/login`).

## 6. Datos biométricos y de identidad (KYC)

El flujo de Incode captura y procesa datos biométricos (geometría facial) y de documento
oficial (incluye CURP, validación de Tax ID). Es sensible por naturaleza; el manejo
(retención, cifrado en tránsito/reposo, consentimiento) depende del proveedor Incode y de
cómo Claro Pay integra sus respuestas, lo cual queda fuera del alcance de un análisis
estático del APK del lado cliente.

## 7. Almacenamiento local

Se usan dos librerías de preferencias cifradas (`ironz.binaryprefs`, `netguru.kissme`),
mejor práctica que SharedPreferences en claro (el patrón visto en Petco/TopUp). No se
auditó la fortaleza de las claves de cifrado usadas por esas librerías en este análisis.

## Pendientes para un análisis más profundo

- Confirmar (con una captura de tráfico real del propio usuario, como se hizo con Petco)
  los valores reales de `cp-bi`/`cp-bv`/`cp-so` y la cabecera `Authorization` de
  `inbursa/login` y `oauth/token`.
- Verificar si `url_configuration.json` requiere autenticación.
- Identificar la librería exacta de detección de root/tampering.
